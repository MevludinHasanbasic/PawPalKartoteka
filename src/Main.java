import com.mongodb.client.MongoDatabase;

public class Main {
    public static void main(String[] args) {
        MongoDatabase db = MongoKonekcija.getDatabase();
        System.out.println("Uspješno povezani na bazu: " + db.getName());
    }
}
