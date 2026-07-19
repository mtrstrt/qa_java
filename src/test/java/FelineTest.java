import com.example.Feline;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {

    private final Feline feline = new Feline();

    @Test
    public void TestEatMeat() throws Exception {
        assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    public void TestGetFamily() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void TestGetKittens() {
        assertEquals(1, feline.getKittens());
    }

    @Test
    public void TestGetKittensWithArg() {
        assertEquals(3, feline.getKittens(3));
    }

}
