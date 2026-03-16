package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        Product p1 = new Product("Laptop", "Dell Laptop", 50000, 10);
        dao.saveProduct(p1);

        // RETRIEVE
        Product p = dao.getProduct(p1.getId());

        if(p != null) {

            System.out.println("Product Name: " + p.getName());
            System.out.println("Price: " + p.getPrice());

            // UPDATE
            p.setPrice(55000);
            dao.updateProduct(p);
            System.out.println("Price Updated");

            // DELETE
            dao.deleteProduct(p.getId());
            System.out.println("Product Deleted");
        }
        else {
            System.out.println("Product not found");
        }
    }
}

        