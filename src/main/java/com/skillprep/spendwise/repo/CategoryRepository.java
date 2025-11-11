package com.skillprep.spendwise.repo;

import com.skillprep.spendwise.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Category findByName(String name);
    Category findById(long id);
}
