public class Member {

    // Instance variables
    private String name;
    private int memberID;
    private Book[] books;
    private int numberOfBooks;
    private boolean goldMember;

    // Maximum size of a books array
    private static final int MAX_BOOKS = 5;


    // A constructor to create a new member with the provided parameters
    // and initialise the number of books and books array
    public Member(String aName, int aMemberID, boolean goldStatus) {
        this.name = aName;
        this.memberID = aMemberID;
        this.goldMember = goldStatus;
        this.numberOfBooks = 0;
        this.books = new Book[Member.MAX_BOOKS];
    }


    //Return the member name and ID as a formatted string
    public String getMember() {
        return this.name + " (" + this.memberID + ")";
    }


    // Return the list of books on loan to the member as a formatted string
    public String getBooks() {
        String outputStr = "";
        for (Book book : this.books) {
            if (book != null) {
                outputStr = outputStr + book + "\n";
            }
        }
        return outputStr;
    }


    // Return the number of books currently on loan to the member
    public int getNumberOfBooks() {
        return this.numberOfBooks;
    }


    // Return the "gold" status of the member
    public boolean getGoldStatus() {
        return this.goldMember;
    }


    // TO DO (4)
    /* Add code to this method so that a book that is currently on loan is no longer available for borrowing.
       If an attempt is made to borrow a book already on loan, the method should return false

       A method to record a book as being on loan to the member. First, check that the member has not reached their
       maximum number of books. Then find an empty slot in the member's books array and populate it with the book.
       Finally increment the number of books borrowed and flag the book as being on loan
    */
    public boolean borrowBook(Book aBook) {
        int maxBooks = 3;
        if (aBook.isBorrowed()) return false;
        if (this.getGoldStatus()) maxBooks = Member.MAX_BOOKS;
        if (this.getNumberOfBooks() == maxBooks) return false;
        for (int i = 0; i < Member.MAX_BOOKS; i++) {
            if (this.books[i] == null) {
                this.books[i] = aBook;
                this.numberOfBooks++;
                aBook.bookIsBorrowed();
                return true;
            }
        }
        return false;
    }


    /* A method to process the return of a book. Search the member's books array for a matching book.
       When a match is found, set that entry to null, decrement the number of books borrowed, and
       flag the book as being available for loan
    */
    public boolean returnBook(Book aBook) {
        for (int i = 0; i < Member.MAX_BOOKS; i++) {
            if (this.books[i] != null &&
                    this.books[i].getTitle().equals(aBook.getTitle()) &&
                    this.books[i].getAuthor().equals(aBook.getAuthor())) {
                this.books[i] =  null;
                this.numberOfBooks--;
                aBook.bookIsReturned();
                return true;
            }
        }
        return false;
    }


    // TO DO (8)
    /* Provide code for this method to return all books currently on loan to the member
    */
    public void returnAll() {
        for (int i = 0; i < 5; i++){
            if (this.books[i] != null) {
                this.returnBook(books[i]);
            }
        }
    }


    // TO DO (10)
    /* Provide code for this method that returns the number of additional books that the user can borrow
       without exceeding the limit according to their membership status.
    */
    public int borrowsAvailable() {
        if(this.getGoldStatus()) {
            return 5 - this.getNumberOfBooks();
        } else {
            return 3 - this.getNumberOfBooks();
        }
    }



    //EXTRA
    // Resets all books and counter, useful for testing clean state
    public void clearAllBooks() {
        for (int i = 0; i < Member.MAX_BOOKS; i++) {
            this.books[i] = null;
        }
        this.numberOfBooks = 0;
    }

}