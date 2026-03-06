import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnect {

    private static final String URI = "mongodb://localhost:27017/?replicaSet=rs0&directConnection=true";
    private static MongoClient client;

    private MongoConnect() {
    }

    public static MongoDatabase getDatabase() {

        if (client == null) {
            client = MongoClients.create(URI);
            System.out.println("MongoDB connected");
        }

        return client.getDatabase("library_db");
    }
}