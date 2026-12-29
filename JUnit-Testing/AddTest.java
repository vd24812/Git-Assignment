import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddTest {

    @Test
    public void test1forAdd() {

        Add add_var = new Add();

        assertEquals(7, add_var.addnumbers(4, 3));

        assertEquals(-7, add_var.addnumbers(-4, -3));

        assertEquals(201, add_var.addnumbers(201, 0));

        assertNotEquals(10, add_var.addnumbers(5, 4));

        assertNotEquals(5, add_var.addnumbers(0, 1));

    }
}
