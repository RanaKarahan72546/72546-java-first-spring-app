package pl.edu.vistula.firstspringapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void rootReturnsTheResponseBodyInsteadOfAViewName() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Vistula, in my first Spring controller."));
    }

    @Test
    void greetingUsesTheDefaultNameAndRendersTheTemplate() throws Exception {
        mockMvc.perform(get("/greeting"))
                .andExpect(status().isOk())
                .andExpect(view().name("greeting"))
                .andExpect(model().attribute("name", "World"))
                .andExpect(content().string(containsString("Hello, World!")))
                .andExpect(content().string(containsString("/images/vistula.png")));
    }

    @Test
    void greetingUsesTheRequestedName() throws Exception {
        mockMvc.perform(get("/greeting").param("name", "Rana"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Hello, Rana!")));
    }

    @Test
    void greetingEscapesHtmlFromTheQueryParameter() throws Exception {
        mockMvc.perform(get("/greeting").param("name", "<script>alert(1)</script>"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("&lt;script&gt;")))
                .andExpect(content().string(not(containsString("<script>"))));
    }

    @Test
    void imageIsServedAsAStaticPngResource() throws Exception {
        mockMvc.perform(get("/images/vistula.png"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("image/png"));
    }
}
