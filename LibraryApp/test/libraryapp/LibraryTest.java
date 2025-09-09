package libraryapp;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    private Library library;
    
    
    
    @BeforeClass
    public static void setUpClass(){}
    
    
    @Before
    public void setUp() {
        library = new Library();
    }

    @Test
   public void testAddBook() {
        Book book = new Book("White Man", "Victor Humfery", 2008);
        library.addBook(book);
        assertEquals(1, library.getBooks().size());
        assertEquals("White Man", library.getBooks().get(0).getTitle());
    }

    @Test
   public void testSearchByTitleFound() {
        Book book = new Book("Arrow Of God", "Chinua Achebe", 1963);
        library.addBook(book);

        boolean found = library.getBooks().stream()
                .anyMatch(b -> b.getTitle().equalsIgnoreCase("Arrow Of God"));
        assertTrue(found);
    }

    @Test
   public void testSearchByTitleNotFound() {
        library.addBook(new Book("Dune", "Frank Herbert", 1965));
        boolean found = library.getBooks().stream()
                .anyMatch(b -> b.getTitle().equalsIgnoreCase("Unknown"));
        assertFalse(found);
    }

    @Test
   public void testSearchByAuthorFound() {
        library.addBook(new Book("Purple Hubiscis", "Chimuamanda Ngozi", 1999));
        boolean found = library.getBooks().stream()
                .anyMatch(b -> b.getAuthor().equalsIgnoreCase("Chimuamanda Ngozi"));
        assertTrue(found);
    }

    @Test
    public void testGenerateReportCountsBooks() {
        library.addBook(new Book("Book A", "Author A", 2000));
        library.addBook(new Book("Book B", "Author B", 2010));
        assertEquals(2, library.getBooks().size());
    }
}