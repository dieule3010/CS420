import com.mongodb.client.*;
import org.bson.Document;

public class BookService {
    private MongoCollection<Document> books;

    public BookService() {
        books = MongoConnect.getDatabase().getCollection("books");

    }

    public void addBook(String id, String title, String author, int quantity) {
        books.insertOne(new Document("book_id", id)
                .append("title", title)
                .append("author", author)
                .append("quantity", quantity));
        System.out.println("DA THEM SACH");
    }

    public boolean decreaseQuantity(String bookId) {
        Document book = books.find(new Document("book_id", bookId)).first();
        if (book == null)
            return false;

        int qty = book.getInteger("quantity");
        if (qty <= 0) {
            System.out.println("HET SACH");
            return false;
        }

        books.updateOne(
                new Document("book_id", bookId),
                new Document("$inc", new Document("quantity", -1)));
        return true;
    }

    public void deleteBook(String bookId) {
        books.deleteOne(new Document("book_id", bookId));
        System.out.println("DA XOA SACH");
    }

    public void updateBook(String bookId, String title, String author, int quantity) {
        books.updateOne(
                new Document("book_id", bookId),
                new Document("$set", new Document("title", title)
                        .append("author", author)
                        .append("quantity", quantity)));
        System.out.println("CAP NHAT XONG");
    }

    public void showBooks() {
        for (Document b : books.find()) {
            System.out.println(b.toJson());
        }
    }

    public void searchBook(String title) {
        for (Document b : books.find(new Document("title", title))) {
            System.out.println(b.toJson());
        }
    }


}