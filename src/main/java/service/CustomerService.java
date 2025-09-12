package service;

import app.domain.Custumer;
import app.domain.Product;
import exception.*;
import repository_1.CustumerRepasitory;

import java.io.IOException;
import java.util.List;

public class CustomerService {
    private final CustumerRepasitory repository;
    private final ProductService productService;

    public  CustomerService() throws IOException {
        repository = new CustumerRepasitory();
        productService = new ProductService();

    }

    // sohranit produkt v bazedannih pri sohranenii aktiven
    public Custumer save(Custumer customer) throws IOException, CustomerSaveException{
        if (customer == null) {
            throw new CustomerSaveException("Produkt ne mozhet bit null"); // proveryaem chtob bil produkt
        }
        String name = customer.getName();
        if (name == null || name.trim().isEmpty()) {
            throw new CustomerSaveException("Naiminovanie producta ne mozhet bit pustim"); // proveryaem nazvanie
        }

        customer.setActive(true);
        return repository.save(customer);
    }

    // vernut vseh pokupatelei is bazi dannih,
    // Вернуть все продукты из базы данных (активные).
    public List<Custumer> getAllActiveCustomer() throws IOException {
        return repository.findAll()
                .stream()
                .filter(Custumer::isActive)
//        .filter(x -> x.isActive())
                .toList();
    }
    // vernut odnogo pokupatelya iz bazi dnnih po ego id
    public Custumer getActiveCustomerById(int id) throws IOException, CustomerNotFound {
        Custumer custumer= repository.findById(id);
        if (custumer == null || !custumer.isActive()){
            throw new CustomerNotFound(id);
        }
        return custumer;
    }
    //izmenit odnogo pokupatelya v baze dannih po ego id
    public void update(Custumer customer) throws CustomerUpdateException, IOException {
        if (customer == null) {
            throw new CustomerUpdateException("Produkt ne mozhet bit null"); // proveryaem chtob bil produkt
        }
        String name = customer.getName();
        if (name == null || name.trim().isEmpty()) {
            throw new CustomerUpdateException("Naiminovanie producta ne mozhet bit pustim"); // proveryaem nazvanie
        }
        customer.setActive(true);
        repository.update(customer);

    }
    //udalit pokupatelya po id
    public void deleteById(int id) throws CustomerNotFound, IOException {
        Custumer customer = getActiveCustomerById(id);
        customer.setActive(false);
        repository.update(customer);
    }
    // udalenie v baze dannih po imeni pokupatelya
    public void deleteByName(String name) throws IOException, CustomerNotFound {
        Custumer customer = getAllActiveCustomer()
        .stream()
                .filter(x->x.getName().equals(name))
                .peek(x->x.setActive(false))
                .findFirst()
                .orElseThrow(
                        ()->new CustomerNotFound(name)
                );
        repository.update(customer);
    }
    // vostanovit udalennogo pokupatelya  v baze dannih po ego id
    public void restoreById(int id) throws IOException, CustomerNotFound {
        Custumer customer = repository.findById(id);
        if (customer != null){
            customer.setActive(true);
            repository.update(customer);

        }else {
            throw new CustomerNotFound(id);

        }
    }
    // vernut obshee kolichestvo pokupatelei v baze dannih
    public int getActiveCustomerCount() throws IOException {
        return getAllActiveCustomer().size();
    }
    // vernut stoimost korzini pokupatelya po ego id esli aktiven
    public double getCustomerCartTotoalPrice(int id) throws IOException, CustomerNotFound {
        return getActiveCustomerById(id) // nahodim aktivnih klieentov po id
                .getProducts() // vizivaem list chto on kupil
                .stream()
                .filter(Product::isActive) // kakie produkto on kupil
                .mapToDouble(Product::getPrice)// preobrazuem cenu produkta vivodim iz spiska v double
                .sum(); // pribavlyaet
    }

    // vernut srednuyu stimost produkta v korzine pokupatelya po ego id
    public double getCustomerCartTotoalAveragePrice(int id) throws IOException, CustomerNotFound {
        return getActiveCustomerById(id) // nahodim aktivnih klieentov po id
                .getProducts() // vizivaem list chto on kupil
                .stream()
                .filter(Product::isActive) // kakie produkto on kupil
                .mapToDouble(Product::getPrice)// preobrazuem cenu produkta vivodim iz spiska v double
                .average().orElse(0.0);// pribavlyaet
    }


    //dobavit tovar v korzinu pokupatelya po id esli oba aktivni
    public void addProductToCostomerCart(int customerId,int productId) throws CustomerNotFound, IOException, ProductNotFoundException {
        Custumer customer = getActiveCustomerById(customerId);
        Product product = productService.getActiveProductById(productId);
        customer.getProducts().add(product);
        repository.update(customer);
    }
    // udalit tovar iz korzini po ego id
    public void removeProductFromCustomerCart(int customerid,int productId) throws CustomerNotFound, IOException, ProductNotFoundException {
        Custumer customer = getActiveCustomerById(customerid);
        Product product = productService.getActiveProductById(productId);
        customer.getProducts().remove(product);
    }
    // polnostyu ochitit korzinu pokupatelya po ego id
    public void ClearCustomerCart(int id) throws CustomerNotFound, IOException {
        Custumer customer = getActiveCustomerById(id);
        customer.getProducts().clear();
        repository.update(customer);
    }

}
