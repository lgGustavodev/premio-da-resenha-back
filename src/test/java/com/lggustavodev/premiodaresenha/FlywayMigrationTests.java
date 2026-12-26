package com.lggustavodev.premiodaresenha;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FlywayMigrationTests {

    private final Flyway flyway;

    @Autowired
    FlywayMigrationTests(Flyway flyway) {
        this.flyway = flyway;
    }

    @Test
    void deveAplicarPrimeiraMigracao() {
        // Arrange e Act: as migrações rodam quando o contexto sobe
        var aplicadas = flyway.info().applied();

        // Assert
        assertTrue(Arrays.stream(aplicadas)
                .anyMatch(migracao -> "1".equals(migracao.getVersion().getVersion())));
    }
}
