package aula6junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HelloJUnitTest {

    @Test
    @DisplayName("Deve retornar Hello, World of Tests!")
    void testSayHello() {
        HelloJUnit hello = new HelloJUnit();
        String resultado = hello.sayHello();
        assertEquals("Hello, World of Tests!", resultado);
    }
}