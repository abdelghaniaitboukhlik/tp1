package deplacement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonnageTest {
    @Test
    public void testtournerunefois() {
        Personnage per= new Personnage();
        String place  = per.tourner( 1);
        assertEquals("est",place, "orientation doit etre est");
    }
    @Test
    public void testtournerdeuxfois() {
        Personnage per= new Personnage();
        String place  = per.tourner( 2);
        assertEquals("sud",place, "orientation doit etre sud");
    }
    @Test
    public void testtournertroisfois() {
        Personnage per= new Personnage();
        String place  = per.tourner( 3);
        assertEquals("ouest",place, "orientation doit etre ouest");
    }
    @Test
    public void testtournerquatrefois() {
        Personnage per= new Personnage();
        String place  = per.tourner( 4);
        assertEquals("nord",place, "orientation doit etre nord");
    }
}
