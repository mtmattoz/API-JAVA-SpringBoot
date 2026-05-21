package org.aula;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = Main.class)
class MainTest {
    @Test
    void contextloads(){
    }

    @Test
    void devePermitirInstanciarMain(){
        assertNotNull(new Main());
    }
}