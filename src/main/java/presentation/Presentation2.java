package presentation;

import metier.IMetier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
public class Presentation2 {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext();

        // ── VARIANTE 1 : Profils ──────────────────────────────
        // Décommente UNE seule ligne, commente les autres
        // ctx.getEnvironment().setActiveProfiles("prod");  // 200
        // ctx.getEnvironment().setActiveProfiles("dev");   // 300
        // ctx.getEnvironment().setActiveProfiles("file");  // 360
        // ctx.getEnvironment().setActiveProfiles("api");   // 440

        // ── VARIANTE 2 : app.properties ──────────────────────
        // Laisse TOUT commenté ci-dessus
        // Change dao.target dans app.properties

        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        System.out.println("Résultat = " + metier.calcul());
        ctx.close();
    }
}