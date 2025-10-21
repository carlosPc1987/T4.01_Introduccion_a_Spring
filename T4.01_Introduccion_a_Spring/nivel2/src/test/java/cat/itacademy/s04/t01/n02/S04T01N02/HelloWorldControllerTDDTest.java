package cat.itacademy.s04.t01.n02.S04T01N02;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class HelloWorldControllerTDDTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void retornaSalutacioAmbRequestParam() throws Exception {

        String nom = "Carlos";
        String expectedResponse = "Hola, Carlos. Estàs executant un projecte Gradle.";


        mockMvc.perform(get("/HelloWorld").param("nom", nom))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedResponse));
    }

    @Test
    void retornaSalutacioAmbPathVariable() throws Exception {

        String nom = "Carlos";
        String expectedResponse = "Hola, Carlos. Estàs executant un projecte Gradle.";


        mockMvc.perform(get("/HelloWorld2/" + nom))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedResponse));
    }

    @Test
    void retornaSalutacioAmbPathVariableAbsent() throws Exception {

        String expectedResponse = "Hola, UNKNOWN. Estàs executant un projecte Gradle.";


        mockMvc.perform(get("/HelloWorld2"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedResponse));
    }
}