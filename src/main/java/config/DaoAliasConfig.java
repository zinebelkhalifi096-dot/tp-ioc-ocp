package config;

import dao.DaoApi;
import dao.IDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoAliasConfig {

    // Pour activer cette variante :
    // 1. Désactive les profils dans Presentation2
    // 2. Désactive PropertyDrivenConfig (commente @Configuration dessus)
    // 3. Décommente le @Bean ci-dessous

    // @Bean(name = "dao")
    // public IDao daoAlias(DaoApi target) {
    //     return target;   // change "DaoApi" en "DaoFile" etc. pour basculer
    // }
}