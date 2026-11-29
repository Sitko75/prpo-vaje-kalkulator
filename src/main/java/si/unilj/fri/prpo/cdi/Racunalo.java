package si.unilj.fri.prpo.cdi;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Racunalo {

    @Inject
    Sestevalnik sestevalnik;

    @Inject
    Mnozilnik mnozilnik;

    public double izracunaj(String operacija, double a, double b) {
        System.out.println("Kalkulator zagnan!");
        return switch (operacija) {
            case "sestej" -> sestevalnik.sestej(a, b);
            case "zmnozi" -> mnozilnik.zmnozi(a, b);
            default -> throw new IllegalArgumentException("Neznana operacija: " + operacija);
        };
    }
}
