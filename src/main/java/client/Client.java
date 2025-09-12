package client;

import Controller.CustomerController;
import Controller.ProductController;


import java.util.Scanner;

public class Client {

    private static ProductController productController;
    private static CustomerController customerController;
    private static Scanner scanner;

    public static void main(String[] args) {
        // Создаём объекты контроллеров для взаимодействия с приложением
        try {
            productController = new ProductController();
            customerController = new CustomerController();
            scanner = new Scanner(System.in);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        while (true) {
            System.out.println("Выберите желаемую операцию");
            System.out.println("1 - операции с продуктами");
            System.out.println("2 - операции с покупателями");
            System.out.println("0 - выход");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    productOperations();
                    break;
                case "2":
                    customerOperations();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Некорректный ввод!");
                    break;
            }
        }

    }

    public static void productOperations() {
        while (true) {
            try {
                System.out.println("Выберите желаемую операцию с продуктами:");
                System.out.println("1 - сохранить продукт");
                System.out.println("2 - получить все продукты");
                System.out.println("3 - получить продукт по идентификатору");
                System.out.println("4 - изменить продукт");
                System.out.println("5 - удалить продукт по идентификатору");
                System.out.println("6 - удалить продукт по названию");
                System.out.println("7 - восстановить продукт по идентификатору");
                System.out.println("8 - получить количество продуктов");
                System.out.println("9 - получить суммарную стоимость всех продуктов");
                System.out.println("10 - получить среднюю стоимость продукта");
                System.out.println("0 - выход");

                String input = scanner.nextLine();

                switch (input) {
                    case "1":
                        System.out.println("Vvedite nazvanie producta");
                        String title = scanner.nextLine();
                        System.out.println("vvedite cenu producta");
                        double price = Double.parseDouble(scanner.nextLine());
                        System.out.println(productController.save(title,price));
                        break;
                    case "2":
                        productController.getAllActiveProducts().forEach(System.out::println);
                        break;
                    case "3":
                        System.out.println("Vvedite id produkta");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.println(productController.getActiveProductById(id));
                        break;
                    case "4":
                        System.out.println("Vvedite id produkta");
                        id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Vvedite novuyu cenu producta");
                        price= Double.parseDouble(scanner.nextLine());
                        productController.update(id,price);
                        break;
                    case "5":
                        System.out.println("Vvedite id produkta");
                        id = Integer.parseInt(scanner.nextLine());
                        productController.deleteById(id);
                        break;
                    case "6":
                        System.out.println("Vvedite nazvanie producta");
                        title = scanner.nextLine();
                        productController.deleteByTitle(title);
                        break;
                    case "7":
                        System.out.println("Vvedite id producta");
                        id = Integer.parseInt(scanner.nextLine());
                        productController.restoreById(id);
                        break;
                    case "8":
                        System.out.println("Kolichestvo productov: " + productController.getActiveProductsCount());
                        break;
                    case "9":
                        System.out.println("Summarnaya stoimost productov: " + productController.getActiveProductsTotalCost());
                        break;
                    case "10":
                        System.out.println("Srednyaya stoimost productov: " + productController.getActiveProductsAveragePrice());

                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Неккоректный ввод!");
                        break;
                }

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }

    public static void customerOperations() {
        while (true) {
            try {
                System.out.println("Выберите желаемую операцию с покупателями:");
                System.out.println("1 - сохранить покупателя");
                System.out.println("2 - получить всех покупателей");
                System.out.println("3 - получить покупателя по идентификатору");
                System.out.println("4 - изменить покупателя");
                System.out.println("5 - удалить покупателя по идентификатору");
                System.out.println("6 - удалить покупателя по имени");
                System.out.println("7 - восстановить покупателя по идентификатору");
                System.out.println("8 - получить количество покупателей");
                System.out.println("9 - получить стоимость корзины покупателя");
                System.out.println("10 - получить среднюю стоимость продукта в корзине покупателя");
                System.out.println("11 - добавить товар в корзину покупателя");
                System.out.println("12 - удалить товар из корзины покупателя");
                System.out.println("13 - очистить корзину покупателя");
                System.out.println("0 - выход");

                String input = scanner.nextLine();

                switch (input) {
                    case "1":
                        System.out.println("Vvedite imya pokupatelya");
                        String name = scanner.nextLine();
                        System.out.println(customerController.save(name));
                        break;
                    case "2":
                        customerController.getAllActiveCustomer().forEach(System.out::println);
                        break;
                    case "3":
                        System.out.println("Vveditze id ");
                        int id = Integer.parseInt(scanner.nextLine());
                        customerController.getActiveCustomerById(id);
                        break;
                    case "4":
                        System.out.println("Vveditze id ");
                         id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Vvedite novoe imya pokupatelya");
                        name = scanner.nextLine();
                        customerController.update(id,name);
                        break;
                    case "5":
                        System.out.println("Vveditze id ");
                         id = Integer.parseInt(scanner.nextLine());
                        customerController.deleteById(id);
                        break;
                    case "6":
                        System.out.println("Vvedite novoe imya pokupatelya");
                        name = scanner.nextLine();
                        customerController.deleteByName(name);
                        break;
                    case "7":
                        System.out.println("Vveditze id ");
                        id = Integer.parseInt(scanner.nextLine());
                        customerController.restoreById(id);
                        break;
                    case "8":
                        System.out.println("Kolichestvo pokupatelei: " +
                                customerController.getActiveCustomerCount());
                        break;
                    case "9":
                        System.out.println("Vveditze id ");
                         id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Stoimist korzini pokupateleya: " +
                                customerController.getCustomerCartTotoalPrice(id));
                        break;
                    case "10":
                        System.out.println("Vveditze id ");
                        id = Integer.parseInt(scanner.nextLine());
                        System.out.println("Srednyaya cena korzini pokupateleya: " +
                                customerController.getCustomerCartTotoalAveragePrice(id));
                        break;
                    case "11":
                        System.out.println("Vvedite id pokupatelya");
                        int customerid = Integer.parseInt(scanner.nextLine());
                        System.out.println("Vvedite id producta");
                        int productid = Integer.parseInt(scanner.nextLine());
                        customerController.addProductToCostomerCart(customerid,productid);
                        break;
                    case "12":
                        System.out.println("Vvedite id pokupatelya");
                         customerid = Integer.parseInt(scanner.nextLine());
                        System.out.println("Vvedite id produkta");
                        productid = Integer.parseInt(scanner.nextLine());
                        customerController.removeProductFromCustomerCart(customerid,productid);
                        break;
                    case "13":
                        System.out.println("Vveditze id ");
                        id = Integer.parseInt(scanner.nextLine());
                        customerController.ClearCustomerCart(id);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Неккоректный ввод!");
                        break;
                }

            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }
    }
}