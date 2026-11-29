package si.unilj.fri.prpo.cdi;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Mnozilnik {

    public double zmnozi(double a, double b) {
        return a * b;
    }
}
