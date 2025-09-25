package fit.iuh.se.bai01.dao;

import fit.iuh.se.bai01.entity.Product;

import java.util.List;

public interface ProductDAO {
    public List<Product> findAll();
}