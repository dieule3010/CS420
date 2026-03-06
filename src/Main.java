import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BookService bookService = new BookService();
        BorrowService borrowService = new BorrowService();
        MongoConnect.getDatabase();

        while (true) {
            System.out.println("\n===== QUAN LY THU VIEN =====");
            System.out.println("1. THEM SACH");
            System.out.println("2. XEM DANH SACH SACH");
            System.out.println("3. SUA THONG TIN SACH");
            System.out.println("4. XOA SACH");
            System.out.println("5. MUON SACH");
            System.out.println("6. TIM SACH");
            System.out.println("7. TRA SACH");
            System.out.println("0. THOAT");
            System.out.print("CHON: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 0) {
                System.out.println("THOAT CHUONG TRINH");
                break;
            }

            switch (choice) {
                case 1: {
                    System.out.print("MA SACH: ");
                    String id = sc.nextLine();
                    System.out.print("TEN SACH: ");
                    String title = sc.nextLine();
                    System.out.print("TAC GIA: ");
                    String author = sc.nextLine();
                    System.out.print("SO LUONG: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    bookService.addBook(id, title, author, qty);
                    break;
                }

                case 2: {
                    bookService.showBooks();
                    break;
                }

                case 3: {
                    System.out.print("MA SACH CAN SUA: ");
                    String id = sc.nextLine();
                    System.out.print("TEN MOI: ");
                    String title = sc.nextLine();
                    System.out.print("TAC GIA MOI: ");
                    String author = sc.nextLine();
                    System.out.print("SO LUONG MOI: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    bookService.updateBook(id, title, author, qty);
                    break;
                }

                case 4: {
                    System.out.print("MA SACH CAN XOA: ");
                    String id = sc.nextLine();
                    bookService.deleteBook(id);
                    break;
                }

                case 5: {
                    System.out.print("MA NGUOI MUON: ");
                    String userId = sc.nextLine();
                    System.out.print("TEN NGUOI MUON: ");
                    String userName = sc.nextLine();
                    System.out.print("MA SACH: ");
                    String bookId = sc.nextLine();
                    borrowService.borrowBook(userId, userName, bookId);
                    break;
                }
                case 6: {
                    System.out.print("NHAP TEN SACH: ");
                    String keyword = sc.nextLine();
                    bookService.searchBook(keyword);
                    break;
                }

                case 7: {
                    System.out.print("MA NGUOI MUON: ");
                    String userId = sc.nextLine();

                    System.out.print("MA SACH: ");
                    String bookId = sc.nextLine();

                    borrowService.returnBook(userId, bookId);
                    break;
                }

                default:
                    System.out.println("LUA CHON KHONG HOP LE");
            }
        }

        sc.close();
    }
}