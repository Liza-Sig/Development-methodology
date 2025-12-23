import org.junit.jupiter.api.Test;
import ru.netology.PhoneBook;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PhoneBookTest {
    @Test
    public void testAdd(){
        PhoneBook book = new PhoneBook();
        int result = book.add("Anna", "89618951568");
        assertEquals(1, result);
    }
    @Test
    public void findByNumber(){
        PhoneBook phoneBook = new PhoneBook();
        int result = phoneBook.add("Anna", "89618951568");
        String name = phoneBook.findByNumber("89618951568");
        assertEquals("Anna", name);
    }
    @Test
    public void findByName(){
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Anna", "89618951568");
        String number = phoneBook.findByName("Anna");
        assertEquals("89618951568", number);
    }
}
