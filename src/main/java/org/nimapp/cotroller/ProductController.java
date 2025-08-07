package org.nimapp.cotroller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.nimapp.entities.Category;
import org.nimapp.entities.Product;
import org.nimapp.services.CategoryService;
import org.nimapp.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	@Autowired
	private CategoryService categoryService;


	@PostMapping
	public Product createNewProduct(@RequestBody Product product) {

		return productService.createNewProduct(product);
	}

	@GetMapping
	public ResponseEntity<Page<Product>> allProducts(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {

		Page<Product> prodList = productService.getallproduct(page, size);
		return ResponseEntity.ok(prodList);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable int id) {
	    productService.deleteProduct(id);
	    return ResponseEntity.ok().body(
	        Map.of("message", "Product deleted successfully.")
	    );
	

	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getProductById(@PathVariable int id) {
	    Optional<Product> prod = productService.getById(id);
	    if (prod.isPresent()) {
	        return ResponseEntity.ok().body(prod.get());
	    } else {
	        return ResponseEntity.status(404).body("Product not found with id: " + id);
	    }
	}


	
	@PutMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
	   
	    Product existProd= productService.getById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	    existProd.setProductName(updatedProduct.getProductName());
	    existProd.setPrice(updatedProduct.getPrice());
	    if (updatedProduct.getCategory() != null) {
	        int catId = updatedProduct.getCategory().getCategoryId();
	        Category category = categoryService.getById(catId)
	            .orElseThrow(() -> new RuntimeException("Category not found with id: " + catId));
	        existProd.setCategory(category);
	    }
	    Product savedProduct = productService.updateProduct(existProd);

	    return ResponseEntity.ok(savedProduct);
	}

	
	

}
