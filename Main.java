import java.util.Scanner;

// Smart Library Management System
// DSA topics: Singly Linked List, Recursion, Doubly Linked List, Stack, Queue

class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

// Node for Singly Linked List
class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List
class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// Task 1 and Task 2: Singly Linked List + Recursion
class BookCatalog {
    private BookNode head;

    // Insert in sorted order by bookId so duplicate removal works correctly.
    public void addBook(Book book) {
        BookNode newNode = new BookNode(book);

        if (head == null || book.bookId < head.data.bookId) {
            newNode.next = head;
            head = newNode;
            return;
        }

        BookNode current = head;
        while (current.next != null && current.next.data.bookId <= book.bookId) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    // Remove duplicate IDs in-place; no extra data structure is used.
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // Recursion only: no loops in this search method.
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int count = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    public void removeDuplicates() {
        head = removeDuplicates(head);
        System.out.println("Duplicate book records removed.");
    }

    public void search(String query) {
        System.out.println("Recursive Search Results for '" + query + "':");
        int matches = searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + matches);
    }

    public void displayCatalog() {
        if (head == null) {
            System.out.println("Catalog is empty.");
            return;
        }

        System.out.println("Book Catalog:");
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println(" -> null");
    }

    public Book findBook(int id) {
        BookNode current = head;
        while (current != null) {
            if (current.data.bookId == id) return current.data;
            current = current.next;
        }
        return null;
    }

    public boolean isEmpty() {
        return head == null;
    }
}

// Task 3: Doubly Linked List
class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    // O(1) insertion at the end.
    public void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("Added to browsing history: " + book);
    }

    public boolean removeHistory(int bookId) {
        HistoryNode current = head;

        while (current != null && current.data.bookId != bookId) {
            current = current.next;
        }

        if (current == null) return false;

        if (current.prev != null) current.prev.next = current.next;
        else head = current.next;

        if (current.next != null) current.next.prev = current.prev;
        else tail = current.prev;

        return true;
    }

    public void displayForward() {
        if (head == null) {
            System.out.println("Browsing history is empty.");
            return;
        }

        System.out.print("History (Forward): ");
        HistoryNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        if (tail == null) {
            System.out.println("Browsing history is empty.");
            return;
        }

        System.out.print("History (Backward): ");
        HistoryNode current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) System.out.print(" <-> ");
            current = current.prev;
        }
        System.out.println();
    }
}

// Task 4: Stack implemented using a linked list (not java.util.Stack)
class ReturnStack {
    private static class StackNode {
        Book data;
        StackNode next;

        StackNode(Book data) {
            this.data = data;
        }
    }

    private StackNode top;

    // Push: O(1)
    public void returnBook(Book book) {
        StackNode newNode = new StackNode(book);
        newNode.next = top;
        top = newNode;
        System.out.println("Book added to return drop-box: " + book);
    }

    // Pop: O(1)
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book returnedBook = top.data;
        top = top.next;
        return returnedBook;
    }

    // Peek: O(1)
    public Book peekTopReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        return top.data;
    }
}

// Task 5: Queue implemented using a linked list (not java.util.Queue)
class ReservationQueue {
    private static class QueueNode {
        String studentName;
        QueueNode next;

        QueueNode(String studentName) {
            this.studentName = studentName;
        }
    }

    private QueueNode front;
    private QueueNode rear;

    // Enqueue: O(1)
    public void joinWaitlist(String studentName) {
        QueueNode newNode = new QueueNode(studentName);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(studentName + " joined the waitlist.");
    }

    // Dequeue: O(1)
    public String allocateBook() {
        if (front == null) return null;

        String student = front.studentName;
        front = front.next;

        if (front == null) rear = null;
        return student;
    }

    public void displayWaitlist() {
        if (front == null) {
            System.out.println("Waitlist is empty.");
            return;
        }

        System.out.print("Current Waitlist: ");
        QueueNode current = front;
        while (current != null) {
            System.out.print(current.studentName);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}

// Main class: menu-driven application
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final BookCatalog catalog = new BookCatalog();
    private static final ReadingHistory history = new ReadingHistory();
    private static final ReturnStack returnStack = new ReturnStack();
    private static final ReservationQueue waitlist = new ReservationQueue();

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }

    private static Book inputBook() {
        int id = readInt("Enter book ID: ");
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();
        double price = readDouble("Enter price: ");
        return new Book(id, title, author, price);
    }

    private static void loadSampleData() {
        catalog.addBook(new Book(101, "Data Structures", "Mark", 400.0));
        catalog.addBook(new Book(101, "Data Structures", "Mark", 400.0));
        catalog.addBook(new Book(102, "Java Basics", "James", 300.0));
        catalog.addBook(new Book(103, "Python Guide", "Guido", 600.0));
        catalog.addBook(new Book(104, "Database Systems", "Raghu", 500.0));
        catalog.addBook(new Book(105, "Computer Networks", "Andrew", 700.0));
        System.out.println("Sample books loaded. There are 6 records, including one duplicate.");
    }

    private static void showMenu() {
        System.out.println("\n========== SMART LIBRARY MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add a book to catalog");
        System.out.println("2. Display book catalog");
        System.out.println("3. Remove duplicate books (Singly Linked List)");
        System.out.println("4. Search book by partial title (Recursion)");
        System.out.println("5. Add book to browsing history (Doubly Linked List)");
        System.out.println("6. Remove book from browsing history by ID");
        System.out.println("7. Display browsing history forward");
        System.out.println("8. Display browsing history backward");
        System.out.println("9. Return a book (Stack Push)");
        System.out.println("10. Peek top returned book (Stack Peek)");
        System.out.println("11. Process return (Stack Pop)");
        System.out.println("12. Join reservation waitlist (Queue Enqueue)");
        System.out.println("13. Allocate book to next student (Queue Dequeue)");
        System.out.println("14. Display reservation waitlist");
        System.out.println("15. Load assignment sample data");
        System.out.println("0. Exit");
        System.out.println("======================================================");
    }

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    catalog.addBook(inputBook());
                    System.out.println("Book added to catalog in sorted order.");
                    break;

                case 2:
                    catalog.displayCatalog();
                    break;

                case 3:
                    catalog.removeDuplicates();
                    catalog.displayCatalog();
                    break;

                case 4:
                    System.out.print("Enter title keyword: ");
                    String query = sc.nextLine().trim();
                    if (query.isEmpty()) {
                        System.out.println("Search keyword cannot be empty.");
                    } else {
                        catalog.search(query);
                    }
                    break;

                case 5: {
                    int id = readInt("Enter the ID of the viewed book: ");
                    Book book = catalog.findBook(id);
                    if (book == null) System.out.println("Book not found in catalog.");
                    else history.addHistory(book);
                    break;
                }

                case 6:
                    int historyId = readInt("Enter book ID to remove from history: ");
                    if (history.removeHistory(historyId))
                        System.out.println("History entry removed.");
                    else
                        System.out.println("Book ID not found in history.");
                    break;

                case 7:
                    history.displayForward();
                    break;

                case 8:
                    history.displayBackward();
                    break;

                case 9:
                    returnStack.returnBook(inputBook());
                    break;

                case 10: {
                    Book topBook = returnStack.peekTopReturn();
                    if (topBook != null) System.out.println("Top of Drop-Box: " + topBook);
                    break;
                }

                case 11: {
                    Book processed = returnStack.processReturn();
                    if (processed != null) System.out.println("Processed Return: " + processed);
                    break;
                }

                case 12:
                    System.out.print("Enter student name: ");
                    String student = sc.nextLine().trim();
                    if (student.isEmpty()) System.out.println("Student name cannot be empty.");
                    else waitlist.joinWaitlist(student);
                    break;

                case 13: {
                    String allocated = waitlist.allocateBook();
                    if (allocated == null) System.out.println("Waitlist is empty.");
                    else System.out.println("Allocated book to: " + allocated);
                    break;
                }

                case 14:
                    waitlist.displayWaitlist();
                    break;

                case 15:
                    loadSampleData();
                    break;

                case 0:
                    System.out.println("Thank you for using Smart Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select from 0 to 15.");
            }
        } while (choice != 0);

        sc.close();
    }
}
