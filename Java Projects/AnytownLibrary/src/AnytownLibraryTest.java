import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnytownLibraryTest {


    // A test to check that the Member constructor creates a new member with the given parameters
    @Test
    public void memberIsCreated() {
        Member m1 = new Member("Person", 123, false);
        assertEquals("Person (123)", m1.getMember());
    }


    // TO DO (1)
    /* Add a new test method differentMemberIsCreated() that passes if a new member with
       parameter values "Someone Else", "456" and "false" is successfully created.
    */
    @Test
    public void differentMemberIsCreated() {
        Member m1 = new Member("Someone Else", 456, false);
        assertEquals("Someone Else (456)", m1.getMember());
    }

    // TO DO (2)
   /* Add a new test method bookIsBorrowed() that creates a new book which is then borrowed by a
      new user. The test will pass if the borrow() method returns true.
   */
    @Test
    public void bookIsBorrowed() {
        Member m1 = new Member("Person", 123, false);
        Book b1 = new Book("A Title", "An Author");
        assertTrue(m1.borrowBook(b1));
    }


    // TO DO (3)
    /* Add a new JUnit test method called multipleBooksBorrowed() that creates two
       new books which are both borrowed by a new user with no books currently on loan.
       The test will pass if a subsequent a call to getNumberOfBooks() returns the value 2.
    */
    @Test
    public void multipleBooksBorrowed() {
        Member m1 = new Member("Person", 123, false);
        Book b1 = new Book("A Title", "An Author");
        Book b2 = new Book("Another Title", "Another Author");
        m1.borrowBook(b1);
        m1.borrowBook(b2);
        assertEquals(2, m1.getNumberOfBooks());
    }

    // NOTE: TO DO (4) is in the file Member.java


    // TO DO (5)
    /* Add a new Junit test bookIsAlreadyBorrowed() that checks that a book already on
       loan cannot be borrowed by another member. The test should create two members
       and one book, and both new members attempt to borrow the same book. The test should
       return true if the call to the first borrow() operation returns true, and the call
       to the second borrow() operation returns false.
    */
    @Test
    public void bookIsAlreadyBorrowed() {
        Member m1 = new Member("Person", 123, false);
        Member m2 = new Member("Someone Else", 456, false);
        Book b1 = new Book("A Title", "An Author");
        assertAll(
                () -> assertTrue(m1.borrowBook(b1)),
                () -> assertFalse(m2.borrowBook(b1))
        );
    }


    // TO DO (6)
    /* Add a new Junit test bookCanBeBorrowedAfterReturn() that checks that a book
       already on loan to a member can be borrowed by another member after it has
       been returned. The test should create two members and one book and should
       return true if the first member successfully borrows and then returns the book,
       and the second user successfully borrows it.
    */
    @Test
    public void bookCanBeBorrowed() {
        Member m1 = new Member("Person", 123, false);
        Member m2 = new Member("Someone Else", 456, false);
        Book b1 = new Book("A Title", "An Author");
        assertAll(
                () -> assertTrue(m1.borrowBook(b1)),
                () -> assertTrue(m1.returnBook(b1)),
                () -> assertTrue(m2.borrowBook(b1))
        );
    }

    // TO DO (7)
    /* Add a new JUnit test method called onlyGoldMembersCanBorrowFourBooks() that
       checks that only members with gold status can borrow four books at a time.
       Create eight books and two members, one with gold status false and one with
       gold status true. Each member should attempt to borrow four books, and the test
       should pass if the gold member’s 4th borrow attempt is successful, and the
       non-gold member’s 4th borrow attempt is unsuccessful.
    */
    @Test
    public void onlyGoldMembersCanBorrowFourBooks() {
        Member m1 = new Member("Person", 123, false);
        Member m2 = new Member("Someone Else", 456, true);
        Book b1 = new Book("Title 1 ", "Author 1");
        Book b2 = new Book("Title 2 ", "Author 2");
        Book b3 = new Book("Title 3 ", "Author 3");
        Book b4 = new Book("Title 4 ", "Author 4");
        Book b5 = new Book("Title 5 ", "Author 5");
        Book b6 = new Book("Title 6 ", "Author 6");
        Book b7 = new Book("Title 7 ", "Author 7");
        Book b8 = new Book("Title 8 ", "Author 8");
        m1.borrowBook(b1); m1.borrowBook(b2); m1.borrowBook(b3);
        m2.borrowBook(b5); m2.borrowBook(b6); m2.borrowBook(b7);
        assertAll(
                () -> assertFalse(m1.borrowBook(b4)),
                () -> assertTrue(m2.borrowBook(b8))
        );
    }

    // NOTE: TO DO (8) is in the file Member.java

    // TO DO (9)
    /* Add a new JUnit test method allBooksAreReturned() that creates a new member
       with no books on loan and creates new two books which are loaned to the member.
       The test should then return both books by a call to the member’s returnAll() method.
       The test will pass if a subsequent a call to getNumberOfBooks() returns the value 0.
    */
    @Test
    public void allBooksAreReturned() {
        Member m1 = new Member("Person", 123, false);
        Book b1 = new Book("Title 1 ", "Author 1");
        Book b2 = new Book("Title 2 ", "Author 2");
        m1.borrowBook(b1); m1.borrowBook(b2);
        m1.returnAll();
        assertEquals(0, m1.getNumberOfBooks());
    }

    // TO DO (10)
    // Note that this also requires a modification to the file Member.java
   /* Provide the code for the Member method borrowsAvailable() that returns as an int the number
      of additional books that the user can borrow. Test the method by adding a JUnit test method
      userCanBorrowAdditionalBooks() that creates two new members, one with gold status and one
      without gold status. The test should also create six new books, with three borrowed by the
      non-gold member and three borrowed by the gold member. The test should pass if the non-gold
      member has no additional capacity and the gold member has two additional loans available.
   */

    @Test
    public void userCanBorrowAdditionalBooks() {
        Member m1 = new Member("Person", 123, false);
        Member m2 = new Member("Someone Else", 456, true);
        Book b1 = new Book("Title 1 ", "Author 1");
        Book b2 = new Book("Title 2 ", "Author 2");
        Book b3 = new Book("Title 3 ", "Author 3");
        Book b4 = new Book("Title 4 ", "Author 4");
        Book b5 = new Book("Title 5 ", "Author 5");
        Book b6 = new Book("Title 6 ", "Author 6");
        m1.borrowBook(b1); m1.borrowBook(b2); m1.borrowBook(b3);
        m2.borrowBook(b4); m2.borrowBook(b5); m2.borrowBook(b6);
        assertAll(
                () -> assertEquals(0,m1.borrowsAvailable()),
                () -> assertEquals(2,m2.borrowsAvailable())
        );
    }
}