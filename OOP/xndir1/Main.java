package xndir1;

public class Main {
    public static void main(String[] args) {
        Book a = new Book("aaaa", "A A", 10.25);
        Book b = new Book("bbbb", "B B", 12.50);
        Book c = new Book("cccc", "C C", 14.15);
        Book d = new Book("dddd", "D D", 50.25);
        Book e = new Book("eeee", "E E", 5.75);

        Library lib1 = new Library("Arajin xndir1.Library", 5);
        Library lib2 = new Library("Erkrord xndir1.Library", 5);

        lib1.addBook(a);
        lib1.addBook(b);
        lib1.addBook(c);

        lib2.addBook(c);
        lib2.addBook(d);
        lib2.addBook(e);

        lib1.showBooks();
        lib2.showBooks();
    }
}