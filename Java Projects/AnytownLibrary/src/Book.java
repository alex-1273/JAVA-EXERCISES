public class Book {
    // Instance Variables
    private String title;
    private String author;
    private boolean borrowed;

    // A constructor to create a new book and
    // populate the instance variables
    public Book(String aTitle, String anAuthor) {
        this.title = aTitle;
        this.author = anAuthor;
        this.borrowed = false;
    }

    // Return the title of the book
    public String getTitle() {
        return this.title;
    }

    // Return the author of the book
    public String getAuthor() {
        return this.author;
    }

    // Set the borrowed status of a book to true
    public void bookIsBorrowed() {
        this.borrowed = true;
    }

    // Set the borrowed status of a book to false
    public void bookIsReturned() {
        this.borrowed = false;
    }

    // Return the borrowed status of a book
    public boolean isBorrowed() {
        return this.borrowed;
    }

    // Return a formatted string containing the book title and author
    public String toString() {
        return this.title + " by " + this.author;
    }




    //EXTRA
    // Optional helper for better equality comparison in tests
    public boolean equals(Book other) {
        if (other == null) return false;
        return this.title.equals(other.title) && this.author.equals(other.author);
    }

}