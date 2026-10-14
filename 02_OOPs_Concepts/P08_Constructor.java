// 8. Constructor - Object bante hi data initialize karna
public class P08_Constructor {
    public static void main(String[] args) {
        Book b1 = new Book("Java Complete Reference", 650);
        b1.show();
    }
}

class Book {
    String title;
    int price;

    // Parameterized Constructor
    Book(String t, int p) {
        title = t;
        price = p;
    }

    void show() {
        System.out.println("Book: " + title + " | Price: Rs." + price);
    }
}
