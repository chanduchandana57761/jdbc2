package LibraryManagement;

class Book {
    int bookId;
    String bookName;
    String author;
    int availableCopies;

    Book(int id, String name, String author, int copies) {
        this.bookId = id;
        this.bookName = name;
        this.author = author;
        this.availableCopies = copies;
    }

    void display() {
        System.out.println(bookId + " " + bookName + " " + author + " " + availableCopies);
    }
}