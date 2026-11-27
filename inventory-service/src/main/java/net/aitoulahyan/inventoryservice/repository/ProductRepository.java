package net.aitoulahyan.inventoryservice.repository;

import net.aitoulahyan.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
}
