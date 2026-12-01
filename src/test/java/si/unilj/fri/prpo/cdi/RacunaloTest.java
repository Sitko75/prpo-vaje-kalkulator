package si.unilj.fri.prpo.cdi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class RacunaloTest {

    @Mock
    Sestevalnik sestevalnik;

    @Mock
    Mnozilnik mnozilnik;

    @InjectMocks
    Racunalo racunalo;

    @Test
    void testIzracunaj() {
        int a = 4;
        int b = 8;

        when(mnozilnik.zmnozi(a, b)).thenReturn(32.0);
        when(sestevalnik.sestej(a, b)).thenReturn(12.0);

        double c = racunalo.izracunaj("zmnozi", a, b);
        double d = racunalo.izracunaj("sestej", a, b);
        assertEquals(32, c);
        assertEquals(12, d);
    }
}
