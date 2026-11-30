package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {


    private Long nextId = 1L;

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    public List<Product> findAll() {
        return repository.findAll();
    }
    public Product findById(Long id) {
        return repository.findById(id)
                    .orElseThrow(() -> new ProductNotFoundException(id));
    }
    public Product addProduct(Product product) {
        return repository.save(product);
    }
    public void deleteProduct(Long id) {
        findById(id); // throws 404 if it is not there
        repository.delete(id);
    }

    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();

        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }








}

