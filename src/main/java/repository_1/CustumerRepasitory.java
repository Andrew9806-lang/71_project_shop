package repository_1;

import app.domain.Custumer;
import app.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CustumerRepasitory {
    private final File database;

    // Маппер для чтения и записи объектов в файл
    private final ObjectMapper mapper;

    // Поле, которое хранит максимальный идентификатор, сохраннёный в БД
    private int maxId;

    // Конструктор
    // В этом конструкторе мы инициализируем все поля репозитория
    public CustumerRepasitory() throws IOException {
        database = new File("database/Customer.txt");
        mapper = new ObjectMapper(); // ukazivaem chto s mapper rabotaem

        mapper.enable(SerializationFeature.INDENT_OUTPUT); // eto dlya krasoti

        // Выясняем, какой идетификатор в БД на данный момент максимальный
        List<Custumer> customers = findAll();

        if (!customers.isEmpty()) {
            Custumer lastCustomer = customers.get(customers.size() - 1);
            maxId = lastCustomer.getId();
        }
    }

    // Сохранение нового продукта в БД
    public Custumer save(Custumer customer) throws IOException {
        customer.setId(++maxId);
        List<Custumer> custumers = findAll();
        custumers.add(customer);
        mapper.writeValue(database, custumers);
        return customer;
    }

    // Чтение всех продуктов из БД
    public List<Custumer> findAll() throws IOException {
        try {
            Custumer[] customers = mapper.readValue(database, Custumer[].class);// nado preobrazovat v massiv dlya chteniya
            return new ArrayList<>(Arrays.asList(customers));// peredelivaem massiv v spisok
        } catch (MismatchedInputException e) { // eto esli fail pustoi ili nesootvestvuet to programma vernet i ne udadet
            return new ArrayList<>(); // vernet noviy pustoi spisok
        }
    }
    // Чтение одного продукта по id
    public Custumer findById(int id) throws IOException {
        return findAll()
                .stream()
                .filter(x -> x.getId() == id)
                .findFirst()
                .orElse(null);
    }


    public void update(Custumer customer) throws IOException {
        int id = customer.getId();
        boolean activ = customer.isActive();
        String newName = customer.getName();
        List<Product>products = customer.getProducts();

        List<Custumer> customers = findAll();
        customers
                .stream()
                .filter(x -> x.getId() == id)
                .forEach(x -> {
                    x.setName(newName);
                    x.setActive(activ);
                    // proverit uslovie
                        x.setProducts(products);
                    }
                );

        mapper.writeValue(database, customers);
    }

    // Удаление продукта
    public void deleteById(int id) throws IOException {
        List<Custumer> customers = findAll();
        customers.removeIf(x -> x.getId() == id);
        mapper.writeValue(database, customers);
    }
}

