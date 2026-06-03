import java.util.ArrayList;
public class DemoArrayList27 {
    public static void main(String[] args) {

        ArrayList<Customer27> customers = new ArrayList<>();

        Customer27 customer1 = new Customer27(1, "Zakia");
        Customer27 customer2 = new Customer27(2, "Budi");

        customers.add(customer1);
        customers.add(customer2);
        customers.add(new Customer27(4, "Cica"));
        customers.add(2, new Customer27(100, "Rosa"));

        System.out.println(customers.indexOf(customer2));

        Customer27 customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        ArrayList<Customer27> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer27(201, "Della"));
        newCustomers.add(new Customer27(202, "Victor"));
        newCustomers.add(new Customer27(203, "Sarah"));

        customers.addAll(newCustomers);
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));

        for (Customer27 cust : customers) {
            System.out.println(cust.toString());
        }
    }
}
