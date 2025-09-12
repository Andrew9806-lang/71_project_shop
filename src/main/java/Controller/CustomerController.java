package Controller;

import app.domain.Custumer;
import exception.CustomerNotFound;
import exception.CustomerSaveException;
import exception.CustomerUpdateException;
import exception.ProductNotFoundException;
import service.CustomerService;

import java.io.IOException;
import java.util.List;

public class CustomerController {

        private final CustomerService service;

        public CustomerController() throws IOException {
            service = new CustomerService();
        }
        public Custumer save(String name) throws IOException, CustomerSaveException {
            Custumer customer = new Custumer(name);
            return service.save(customer);
        }


        public List<Custumer> getAllActiveCustomer() throws IOException {
            return service.getAllActiveCustomer();

        }

        public Custumer getActiveCustomerById(int id) throws IOException, CustomerNotFound {
            return getActiveCustomerById(id);

        }

        public void update(int id,String name)throws CustomerUpdateException, IOException {
            Custumer customer = new Custumer(id,name);
            service.update(customer);

        }

        public void deleteById(int id) throws CustomerNotFound, IOException {
            service.deleteById(id);

        }

        public void deleteByName(String name) throws IOException, CustomerNotFound {
            service.deleteByName(name);

        }

        public void restoreById(int id) throws IOException, CustomerNotFound {
            service.restoreById(id);

        }


        public int getActiveCustomerCount() throws IOException {
            return service.getActiveCustomerCount();

        }

        public double getCustomerCartTotoalPrice(int id) throws IOException, CustomerNotFound {
            return service.getCustomerCartTotoalPrice(id);

        }


        public double getCustomerCartTotoalAveragePrice(int id) throws IOException, CustomerNotFound {
            return service.getCustomerCartTotoalAveragePrice(id);

        }



        public void addProductToCostomerCart(int customerId,int productId) throws CustomerNotFound, IOException, ProductNotFoundException {
            service.addProductToCostomerCart(customerId,productId);
        }

        public void removeProductFromCustomerCart(int customerid,int productId) throws CustomerNotFound, IOException, ProductNotFoundException {
            service.removeProductFromCustomerCart(customerid,productId);

        }
        public void ClearCustomerCart(int id) throws CustomerNotFound, IOException {
            service.ClearCustomerCart(id);

        }

    }
