package client;

import Controller.CustomerController;
import Controller.ProductController;
import app.domain.Product;

import java.util.Scanner;

public class Client {
    private static ProductController productController;
    private static CustomerController customerController;
    private static Scanner scanner;


    public static void main(String[] args) {
        // Sozdaem objekti controllerov dlya vzaimodeistviya s prilozheniem

        try {
            productController= new ProductController();
            customerController = new CustomerController();
            scanner = new Scanner(System.in);

        }catch (Exception e){
            System.err.println(e.getMessage());
        }
        while (true){
            System.out.println("Viberite zhelaemuyu operaciyu");
            System.out.println("1 - operacii s produktami");
            System.out.println("2 - operacii s pokupatelyami");
            System.out.println("0 - vihod");

            String input = scanner.nextLine();

            switch (input){
                case "1":
                    productOperations();
                    break;
                case "2":
                    customerOperations();
                    break;
                case "0" :
                    return;
                default:
                    System.out.println("Nekkorektniya nomer");
            }
        }
    }
    public static void productOperations(){
        while (true){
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
                switch (input){
                    case "1"  :
                        break;
                    case "2":
                        productController.
                        break;
                    case "3":
                        break;
                    case "4":
                        break;
                    case "5":
                        break;
                    case "6":
                        break;
                    case "7":
                        break;
                    case "8":
                        break;
                    case "9":
                        break;
                    case "10":
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("eto nekkorektniy vvod");

                }

            }catch (Exception e){
                System.err.println(e.getMessage());
            }
        }
    }
    public static void CustomerOperations(){
        while (true){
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
                switch (input){
                    case "2":
                        break;
                    case "3":
                        break;
                    case "4":
                        break;
                    case "5":
                        break;
                    case "6":
                        break;
                    case "7":
                        break;
                    case "8":
                        break;
                    case "9":
                        break;
                    case "10":
                        break;
                    case "11":
                        break;
                    case "12" :
                        break;
                    case "13":
                        break;
                    case "0" :
                        return;

                    default:
                        System.out.println("eto nekkorektniy vvod");

                }

            }catch (Exception e){
                System.err.println(e.getMessage());
            }
        }
    }

}
