import org.junit.Test;
import praktikum.Bun;
import static org.junit.Assert.assertEquals;

public class BunTest {

    @Test
    public void getNameSuccessful() {
        Bun bun = new Bun("Булочка", 1.5F);
        assertEquals("Булочка", bun.getName());
    }

    @Test
    public void getPriceSuccessful() {
        Bun bun = new Bun("Булочка", 1.5F);
        assertEquals(1.5F, bun.getPrice(),0.000001);
    }
}