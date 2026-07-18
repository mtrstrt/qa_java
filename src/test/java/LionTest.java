import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline feline;

    @Test
    public void TestMaleLionHasMane() throws Exception {
        Lion lion = new Lion("Самец", feline);

        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void TestFemaleLionHasNoMane() throws Exception {
        Lion lion = new Lion("Самка", feline);

        assertFalse(lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void TestUnknownSexThrowsException() throws Exception {
        new Lion("Неизвестно", feline);
    }

    @Test
    public void TestGetKittens() throws Exception {
        when(feline.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", feline);

        assertEquals(3, lion.getKittens());
        // Убеждаемся, что метод мока действительно был вызван ровно один раз
        verify(feline, times(1)).getKittens();
    }

    // Проверяем, что Lion.getFood() делегирует вызов в feline.getFood("Хищник")
    @Test
    public void TestGetFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion("Самка", feline);

        assertEquals(expectedFood, lion.getFood());
        verify(feline, times(1)).getFood("Хищник");
    }
}