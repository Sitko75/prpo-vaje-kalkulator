package si.unilj.fri.prpo.cdi;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Sestevalnik {

    public double sestej(double a, double b) {
        return a + b;
    }
}
