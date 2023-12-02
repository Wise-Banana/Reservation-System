import java.util.ArrayList;

/**
 * A class for the arrays needed for stores, sellers, customer
 *
 * Purdue University -- CS18000 -- Fall 2023 -- Project 04 --
 *
 * @author Monish Muralicharan, Viswanaath Jayasankar, Zehui Su,
 * Shreya Ramamurthy, Charlie Smith
 * @version Nov 13, 2023
 */

public class Application {
    
    //Initialize the needed ArrayLists
    
    private ArrayList<Store> stores;
    private ArrayList<Seller> sellers;
    private ArrayList<Customer> customers;

    public Application() {
        this.stores = new ArrayList<>();
    }

    public void addStore(Store newStore) {
        stores.add(newStore);
    }

    public ArrayList<Store> getStores() {
        return stores;
    }



    public void createSeller(String name, String username, String password) {
        Seller seller = new Seller(username, password, name);
        sellers.add(seller);
    }

    public void createCustomer(String name, String username, String password) {
        Customer customer = new Customer(username, password, name);
        customers.add(customer);
    }
}

