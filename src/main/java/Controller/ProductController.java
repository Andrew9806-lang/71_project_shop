package Controller;

import app.domain.Product;
import exception.ProductNotFoundException;
import exception.ProductSaveException;
import exception.ProductUpdateException;
import service.ProductService;

import java.io.IOException;
import java.util.List;

public class ProductController {


    public class productController {
        private final ProductService service;

        public productController() throws IOException {
            service = new ProductService();
        }

        public Product save(String title, double price) throws IOException, ProductSaveException {
            Product product = new Product(title, price);
            return service.save(product);

        }

        // vernut vse produkti s bazi dannih,
        // Вернуть все продукты из базы данных (активные).
        public List<Product> getAllActiveProducts() throws IOException {
            return service.getAllActiveProducts();
        }

        public Product getActiveById(int id) throws IOException, ProductNotFoundException {
            return service.getActiveById(id);

        }

        public void update(int id, double price) throws ProductUpdateException, IOException {
            Product product = new Product(id, price);
            service.update(product);
        }


        public void deletebyId(int id) throws IOException, ProductNotFoundException {
            service.deletebyId(id);

        }

        public void deleteByTitle(String title) throws IOException {
            service.deleteByTitle(title);

        }

        public void restoreByid(int id) throws IOException, ProductNotFoundException {
            service.restoreByid(id);

        }

        public int getActiveProductsCount() throws IOException {
            return service.getActiveProductsCount();

        }

        public double getActiveProductstotalCost() throws IOException {
            return service.getActiveProductstotalCost();

        }

        public double getActiveProductsAveragePrice() throws IOException {
            return service.getActiveProductsAveragePrice();
        }


    }
}
