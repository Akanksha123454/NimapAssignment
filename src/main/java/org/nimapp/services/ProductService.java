package org.nimapp.services;

import java.util.List;
import java.util.Optional;

import org.nimapp.entities.Product;
import org.nimapp.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	public Product createNewProduct(Product product) {
		return productRepository.save(product);
	}

	public Page<Product> getallproduct(int offset, int pageSize) {

		Page<Product> prodList = productRepository.findAll(PageRequest.of(offset, pageSize));
		return prodList;
	}

	public Optional<Product> getById(int id) {
	    return productRepository.findById(id);
	}
	public void deleteProduct(int id) {
	    productRepository.deleteById(id);
	}

	public Product updateProduct(Product product) {
	    return productRepository.save(product);
	}

}
