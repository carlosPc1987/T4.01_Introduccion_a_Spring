



import org.example.nivel1.Main;
import org.example.nivel1.controller.HelloWorldController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloWorldController.class)
@ContextConfiguration(classes = Main.class) 
public class HelloWorldControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void helloWorldShouldReturnCustomName() throws Exception {
        mockMvc.perform(get("/HelloWorld").param("nom", "Carlos"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hola, Carlos. Estàs executant un projecte Maven"));
    }

    @Test
    public void helloWorldShouldReturnDefaultName() throws Exception {
        mockMvc.perform(get("/HelloWorld"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hola, UNKNOWN. Estàs executant un projecte Maven"));
    }

    @Test
    public void helloWorld2ShouldReturnCustomName() throws Exception {
        mockMvc.perform(get("/HelloWorld2/Carlos"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hola, Carlos. Estàs executant un projecte Maven"));
    }

    @Test
    public void helloWorld2ShouldReturnDefaultName() throws Exception {
        mockMvc.perform(get("/HelloWorld2"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hola, UNKNOWN. Estàs executant un projecte Maven"));
    }
}