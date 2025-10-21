
package cat.itacademy.s04.t01.n02.S04T01N02.service;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String generaSalutacio(String nom) {

        return "Hola, " + nom + ". Estàs executant un projecte Gradle.";
    }
}