package si.unilj.fri.prpo.cdi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MnozilnikTest {

    Mnozilnik mnozilnik = new Mnozilnik();

    @Test
    void testZmnozi() {
        int a = 4;
        int b = 5;

        double c = mnozilnik.zmnozi(a, b);
        assertEquals(20, c);
    }
}
