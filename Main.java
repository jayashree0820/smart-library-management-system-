import java.util.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

class Book {
    int id;
    String title, author;
    boolean available = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println(id + " | " + title + " | " + author +
                " | " + (available ? "Available" : "Issued"));
    }
}

class Member {
    int id;
    String name;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class IssueRecord {
    Book book;
    Member member;
    LocalDate date = LocalDate.now();

    IssueRecord(Book b, Member m) {
        book = b;
        member = m;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();
    ArrayList<IssueRecord> records = new ArrayList<>();

    Book findBook(int id) {
        for (Book b : books)
            if (b.id == id) return b;
        return null;
    }

    Member findMember(int id) {
        for (Member m : members)
            if (m.id == id) return m;
        return null;
    }

    void addBook(int id, String title, String author) {
        if (findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        System.out.println("\nID | TITLE | AUTHOR | STATUS");
        for (Book b : books) b.display();
    }

    void searchBook(String title) {
        boolean found = false;
        for (Book b : books)
            if (b.title.toLowerCase().contains(title.toLowerCase())) {
                b.display();
                found = true;
            }
        if (!found) System.out.println("Book not found!");
    }

    void registerMember(int id, String name) {
        if (findMember(id) != null) {
            System.out.println("Member ID already exists!");
            return;
        }
        members.add(new Member(id, name));
        System.out.println("Member registered successfully!");
    }

    void issueBook(int bid, int mid) {
        Book b = findBook(bid);
        Member m = findMember(mid);

        if (b == null || m == null) {
            System.out.println("Invalid Book ID or Member ID!");
        } else if (!b.available) {
            System.out.println("Book is already issued!");
        } else {
            b.available = false;
            records.add(new IssueRecord(b, m));
            System.out.println("Book issued successfully!");
            System.out.println("Return within 14 days.");
        }
    }

    void returnBook(int bid, int mid) {
        for (int i = 0; i < records.size(); i++) {
            IssueRecord r = records.get(i);

            if (r.book.id == bid && r.member.id == mid) {
                long days = ChronoUnit.DAYS.between(
                        r.date.plusDays(14), LocalDate.now());
                days = Math.max(0, days);

                r.book.available = true;
                records.remove(i);

                System.out.println("Book returned successfully!");
                System.out.println("Late Days: " + days);
                System.out.println("Fine Amount: Rs." + (days * 2));
                return;
            }
        }
        System.out.println("Issue record not found!");
    }

    void showIssuedBooks() {
        if (records.isEmpty()) {
            System.out.println("No issued books!");
            return;
        }
        for (IssueRecord r : records)
            System.out.println("Book: " + r.book.title +
                    " | Member: " + r.member.name);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library l = new Library();

        while (true) {
            System.out.println("\n===== SMART LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Member");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Show Issued Books");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    l.addBook(id, title, sc.nextLine());
                    break;

                case 2:
                    l.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book Title: ");
                    l.searchBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    l.registerMember(mid, sc.nextLine());
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    l.issueBook(bid, sc.nextInt());
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    l.returnBook(rid, sc.nextInt());
                    break;

                case 7:
                    l.showIssuedBooks();
                    break;

                case 8:
                    System.out.println("Thank you for using Smart Library!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
