package com.example.bai4.service;

import com.example.bai4.model.Category;
import com.example.bai4.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @PostConstruct
    public void init() {
        if (categoryRepository.count() == 0) {
            Category c1 = new Category();
            c1.setName("Điện thoại");
            categoryRepository.save(c1);

            Category c2 = new Category();
            c2.setName("Laptop");
            categoryRepository.save(c2);
        }
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category get(int id) {
        return categoryRepository.findById(id).orElse(null);
    }
}
