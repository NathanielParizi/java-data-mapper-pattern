public class PatternTest extends DataMapperExample {
    public static void main(String[] args) throws Exception {
        Mapper m = new Mapper();
        java.util.Map<String,String> row = m.save(new Customer(7, "Ada"));
        assert row.get("customer_id").equals("7") && row.get("display_name").equals("Ada");
        Customer c = m.load(row);
        assert c.id == 7 && c.name.equals("Ada");
        System.out.println("Tests passed");
    }
}
