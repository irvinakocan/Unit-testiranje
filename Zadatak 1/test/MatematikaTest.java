import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatematikaTest {
    @Test
    public void TestPozitivanBroj()
    {
        assertEquals(Matematika.RezultatStepenovanja(7, 2), 49);
        assertEquals(Matematika.RezultatStepenovanja(-7, 2), 49);
        assertEquals(Matematika.RezultatStepenovanja(2.5, 3), 15.625, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(-2.5, 3), -15.625, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(2, 30), Math.pow(2,30), 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(0, 3), 0);
    }
    @Test
    public void TestNegativanBroj()
    {
        assertEquals(Matematika.RezultatStepenovanja(3, -2), 1 / 9.0, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(-3, -2), 1 / 9.0, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(0, -2), Double.POSITIVE_INFINITY);
        assertEquals(Matematika.RezultatStepenovanja(0, -3), Double.POSITIVE_INFINITY);
        assertEquals(Matematika.RezultatStepenovanja(-2.5, -2), 0.16, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(-2.5, -3), -0.064, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(3, -3), 1 / 27.0, 1e-9);
        assertEquals(Matematika.RezultatStepenovanja(-3, -3), -1 / 27.0, 1e-9);
    }
    @Test
    public void TestNula()
    {
        assertEquals(Matematika.RezultatStepenovanja(3,0), 1);
        assertEquals(Matematika.RezultatStepenovanja(-3,0), 1);
        assertEquals(Matematika.RezultatStepenovanja(0,0), 1);
    }
}