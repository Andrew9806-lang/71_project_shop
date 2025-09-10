package service;

import app.domain.Product;
import exception.ProductNotFoundException;
import exception.ProductSaveException;
import exception.ProductUpdateException;
import repository_1.ProductRepasitory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/*
Servisi eto tretiy sloi prilozheniya
Servici soderzhat vsyu biznes logiku , to est
tot kod , kotoriy reshaet biznes zadachi , radi kotorih prilozhebie i sozdavalos
Servis ne dolzhen obrashatsya v bazu dannih napryamuyu , vmesto etogo on dolzhen vizvat sootvestvuyushie metodi repositoriya
 */
public class ProductService {
    private final ProductRepasitory repository;

    public ProductService() throws IOException {
        repository = new ProductRepasitory();

    }

    // sohranit produkt v bazedannih pri sohranenii aktiven
    public Product save(Product product) throws IOException, ProductSaveException {
        if (product == null) {
            throw new ProductSaveException("Produkt ne mozhet bit null"); // proveryaem chtob bil produkt
        }
        String title = product.getTitle();
        if (title == null || title.trim().isEmpty()) {
            throw new ProductSaveException("Naiminovanie producta ne mozhet bit pustim"); // proveryaem nazvanie
        }
        if (product.getPrice() <= 0) {
            throw new ProductSaveException("Cena produkta ne mozhet bit otricatelnoi");
        }
        product.setActive(true);
        return repository.save(product);
    }

    // vernut vse produkti s bazi dannih,
    // Вернуть все продукты из базы данных (активные).
    public List<Product> getAllActiveProducts() throws IOException {
        return repository.findAll()
                .stream()
                .filter(Product::isActive)
//        .filter(x -> x.isActive())
                .toList();
    }

    public Product getActiveById(int id) throws IOException, ProductNotFoundException {
        Product product = repository.findById(id);

        if (product == null || !product.isActive()) {
            throw new ProductNotFoundException(id);
        }
        return product;
    }
    // izmenit odin produkt v baze dannih po ego id
    public void update(Product product) throws ProductUpdateException, IOException {
        if (product == null){
            throw new ProductUpdateException("Product ne mozhet bit null");
        }
        if (product.getPrice()<= 0){
            throw new ProductUpdateException("cena producta dolzhna bit polozhitelnya");
        }
        repository.update(product);
    }
    // udalyat product iz bazi dannih po ego id
    // po trbovaniyu dolzhno proishodit soft udaleniya - eto ne polnoe udalenie
    // eto izmeneniya statusa aktivnosti
    public void deletebyId(int id) throws IOException, ProductNotFoundException {
        getActiveById(id).setActive(false);
    }
    // udalit product s bazi dannih po naimenavaniyu
    public void deleteByTitle(String title) throws IOException {
        getAllActiveProducts().stream()
                .filter(x->x.getTitle().equals(title))
                .forEach(x->x.setActive(false));
    }
    //vostanovit udalenniy produkt po id v baze dannih
    public void restoreByid(int id) throws IOException, ProductNotFoundException {
        Product product= repository.findById(id);
        if (product!= null){
            product.setActive(true);
        }else {
            throw new ProductNotFoundException(id);
        }

    }
    public int getActiveProductsCount() throws IOException{
        return getAllActiveProducts().size();
    }
    // vernut summarnuyu stoimost vseh produktov
    public double getActiveProductstotalCost() throws IOException {
        return getAllActiveProducts().stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
    //vernet srednuyu stoimost produktov v baze dannih  iz aktivnih
    public double getActiveProductsAveragePrice() throws IOException {
        int productCount = getActiveProductsCount();
        if (productCount==0){
            return 0.0;
        }
        return getActiveProductstotalCost()/ productCount;
    }

}


