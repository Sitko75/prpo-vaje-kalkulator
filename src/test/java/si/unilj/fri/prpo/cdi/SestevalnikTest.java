package si.unilj.fri.prpo.cdi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SestevalnikTest {

    Sestevalnik sestevalnik = new Sestevalnik();

    @Test
    void testSestej() {
        int a = 4;
        int b = 8;

        double c = sestevalnik.sestej(a, b);
        assertEquals(12, c);
    }
}
