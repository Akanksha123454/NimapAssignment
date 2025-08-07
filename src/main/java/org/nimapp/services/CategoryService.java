package org.nimapp.services;

import java.util.List;
import java.util.Optional;

import org.nimapp.entities.Category;
import org.nimapp.repositories.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepo repository;

	//create category
	public Category createCategory(Category category) {
		return repository.save(category);
	}

	//getall cat with pagination
	 public Page<Category> getAllCategories(int page, int size) {
	        return repository.findAll(PageRequest.of(page, size));
	    }
	
   //get cat by id	
	 public Optional<Category> getById(int id) {
	        return repository.findById(id);
	    }
	
	//  Update cat by ID
	 public Category updateCategory(int id, Category updatedCategory) {
		    Category existing = repository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
		    
		    existing.setCategoryName(updatedCategory.getCategoryName());

		    return repository.save(existing);
		}

	//  Delete cat by ID
	    public void deleteCategory(int id) {
	        if (!repository.existsById(id)) {
	            throw new RuntimeException("Category not found with id: " + id);
	        }
	        repository.deleteById(id);
	    }
	
	   
	    
	    
//		//get all cat
//		public List<Category> allCateories() {
//			// TODO Auto-generated method stub
//			return repository.findAll();
//		}
}
