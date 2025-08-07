package org.nimapp.cotroller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import java.util.Optional;
import org.nimapp.entities.Category;
import org.nimapp.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryCotroller {

	@Autowired
	private CategoryService categoryService;

	@PostMapping
	public ResponseEntity<Category> createNewCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.createCategory(category));
    }


	@GetMapping
    public ResponseEntity<Page<Category>> getAllCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Category> categories = categoryService.getAllCategories(page, size);
        return ResponseEntity.ok(categories);
    }
	
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Category>getCatById(@PathVariable int id)
	{
		Category category =categoryService.getById(id).orElseThrow(()->new RuntimeException("category not found: "+id));
		return ResponseEntity.ok(category);
		
	}
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable int id,
            @RequestBody Category updatedCategory) {
        Category updated = categoryService.updateCategory(id, updatedCategory);
        return ResponseEntity.ok(updated);
    }
    
    
    // Delete cate by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable int id) {
        Optional<Category> existingCat = categoryService.getById(id);

        if (existingCat.isPresent()) {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok(Map.of("message", "Category deleted successfully."));
        } else {
            return ResponseEntity.status(404).body("Category not found with id: " + id);
        }
    }

    
    

//	@GetMapping
//	public List<Category> allCategories() {
//		return categoryService.allCateories();
//	}
	
	
	

}
