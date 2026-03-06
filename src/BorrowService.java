import com.mongodb.client.*;
import com.mongodb.client.model.UpdateOptions;

import org.bson.Document;
import java.util.Date;

public class BorrowService {
    private MongoCollection<Document> borrows;
    private MongoCollection<Document> users;

    public BorrowService() {
        borrows = MongoConnect.getDatabase().getCollection("borrow_records");
        users = MongoConnect.getDatabase().getCollection("users");
    }

    public void borrowBook(String userId, String userName, String bookId) {
        BookService bookService = new BookService();

        if (!bookService.decreaseQuantity(bookId)) {
            System.out.println("KHONG THE MUON SACH");
            return;
        }

        borrows.insertOne(new Document("user_id", userId)
                .append("user_name", userName)
                .append("book_id", bookId)
                .append("borrow_date", new Date())
                .append("status", "BORROWED"));
        users.updateOne(
                new Document("user_id", userId),
                new Document("$setOnInsert", new Document("name", userName)),
                new UpdateOptions().upsert(true) // tranhh trung dl
        );
        System.out.println("MUON THANH CONG");
    }

    public void returnBook(String userId, String bookId) {

        Document borrow = borrows.find(
                new Document("user_id", userId)
                        .append("book_id", bookId)
                        .append("status", "BORROWED"))
                .first();

        if (borrow == null) {
            System.out.println("KHONG TIM THAY BAN GHI MUON");
            return;
        }

        borrows.updateOne(
                new Document("_id", borrow.getObjectId("_id")),
                new Document("$set", new Document("status", "RETURNED")));

        MongoCollection<Document> books = MongoConnect.getDatabase().getCollection("books");

        books.updateOne(
                new Document("book_id", bookId),
                new Document("$inc", new Document("quantity", 1)));

        System.out.println("TRA SACH THANH CONG");
    }
}
