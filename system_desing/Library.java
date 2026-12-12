package system_desing;

public class Library {
    protected String libraryName;
    private Book[] books;
    private int count;

    public Library(String libraryName, int size) {
        this.libraryName = libraryName;
        this.books = new Book[size];
        this.count = 0;
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        } else {
            System.out.println("system_desing.Library is full");
        }
    }
    void showBooks() {
        System.out.println("Books in " + libraryName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println(" " + books[i]);
        }
    }
}
