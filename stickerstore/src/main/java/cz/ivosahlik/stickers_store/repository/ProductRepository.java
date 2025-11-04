package cz.ivosahlik.stickers_store.repository;

import cz.ivosahlik.stickers_store.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
  }
