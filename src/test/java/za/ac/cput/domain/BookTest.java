package za.ac.cput.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book("B001", "Clean Code", "Robert Martin", "9784", "Computer Science", 2008, 2);
    }

    @Test
    void newBookIsAvailable() {
        assertTrue(book.checkAvailability());
        assertEquals(2, book.getAvailableCopies());
    }

    @Test
    void decrementStopsAtZero() {
        book.decrementAvailableCopies();
        book.decrementAvailableCopies();
        book.decrementAvailableCopies();   // extra call, must not go negative
        assertEquals(0, book.getAvailableCopies());
        assertFalse(book.checkAvailability());
    }

    @Test
    void incrementStopsAtTotalCopies() {
        book.incrementAvailableCopies();   // already at total
        assertEquals(2, book.getAvailableCopies());
    }
}
