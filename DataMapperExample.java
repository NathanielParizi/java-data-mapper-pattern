import java.util.*;

public class DataMapperExample {
    static class Customer {
        final int id;
        final String name;
        Customer(int id, String name) { this.id = id; this.name = name; }
    }
    static class Mapper {
        Customer load(Map<String,String> row) {
            return new Customer(Integer.parseInt(row.get("customer_id")),
                    Objects.requireNonNull(row.get("display_name")));
        }
        Map<String,String> save(Customer customer) {
            Map<String,String> row = new HashMap<>();
            row.put("customer_id", Integer.toString(customer.id));
            row.put("display_name", customer.name);
            return row;
        }
    }

    public static void main(String[] args) throws Exception {
        Mapper mapper = new Mapper();
        System.out.println(mapper.load(mapper.save(new Customer(7, "Ada"))).name);
    }
}
