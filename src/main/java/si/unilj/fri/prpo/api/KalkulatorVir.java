package si.unilj.fri.prpo.api;

import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import si.unilj.fri.prpo.cdi.Racunalo;

@Path("/kalkulator")
public class KalkulatorVir {

    @Inject
    Racunalo racunalo;

    @GET
    @Path("/{operacija}")
    public double izracunaj(@PathParam("operacija") String operacija,
                            @QueryParam("a") double a,
                            @QueryParam("b") double b) {
        try {
            return racunalo.izracunaj(operacija, a, b);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException(e.getMessage());
        }
    }
}
