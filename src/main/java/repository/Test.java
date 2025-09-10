package repository;

import app.domain.Custumer;
import app.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import repository_1.CustumerRepasitory;
//import repository_1.ProductRepository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
// tut nado dobavit
public class Test {
    //  public static <ProductRepository> void main(String[] args) throws IOException {
    //    public static void main(String[] args) {
//        Product product = new Product(7, "Банан", 120, true);
//        System.out.println(product);
//
//        /*
//        mapper - это специальный объект фреймворка Jackson, который
//        умеет преобразовывать Java-объекты в специальный текстовый формат JSON
//        и наоборот - текст формата JSON обратнов Java-объект
//         */
//        ObjectMapper mapper = new ObjectMapper();
//
//        // Настройка маппера для более наглядного формата текста
//        mapper.enable(SerializationFeature.INDENT_OUTPUT);
//
//        // Создаём объект, указывающий на файл, в котором мы хотим записать объект в виде JSON
//        File file = new File("database/product.txt");
//
//        try {
//            mapper.writeValue(file, product);
//
//            // Читаем JSON из файла и преобразовываем обратно в Java-объект
//            Product productFromFile = mapper.readValue(file, Product.class);
//            System.out.println("Прочитанный из файла продукт:");
//            System.out.println(productFromFile);
//
//            // Сохраняем в файл список продуктов
//            List<Product> products = List.of(
//                    new Product(1, "Яблоко", 75, true),
//                    new Product(2, "Виноград", 175, true),
//                    new Product(3, "Апельсин", 105, true)
//                    );
//
//            mapper.writeValue(file, products);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
    // ProductRepository repository = new ProductRepository();
    // Product product = new Product(3,"Persik",190,true);
    //repository.saveProduct(product);
    // repository.findAll().forEach(System.out::println);

    // Product productByid = repository.findByID(1);
    // System.out.println("naidenniy product");
    // System.out.println(productByid);
    // Product productUpdate = new Product(1,"Yabloko",80,true);
    // repository.update(productUpdate);
    // repository.deletebyId(2);


    public static void main(String[] args) throws IOException {
        CustumerRepasitory repasitory = new CustumerRepasitory();

        Custumer custumer1 = new Custumer();
        custumer1.setName("Masha");
        custumer1.setActive(true);

        Custumer custumer2 = new Custumer();
        custumer1.setName("Petya");
        custumer1.setActive(true);

        Custumer custumer3 = new Custumer();
        custumer1.setName("Vova");
        custumer1.setActive(true);

        repasitory.save(custumer1);
        repasitory.save(custumer2);
        repasitory.save(custumer3);
    }
}




