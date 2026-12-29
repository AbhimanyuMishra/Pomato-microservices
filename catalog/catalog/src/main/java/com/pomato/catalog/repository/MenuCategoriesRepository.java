package com.pomato.catalog.repository;
import com.pomato.catalog.entity.MenuCategories;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuCategoriesRepository extends JpaRepository<MenuCategories, UUID> {}
