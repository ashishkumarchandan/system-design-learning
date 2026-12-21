package learning.systemdesign.ticket;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class TicketApiTest {
    @Autowired MockMvc mvc;
    @Test void returnsSeededTicket() throws Exception {
        mvc.perform(get("/tickets/101"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(101))
            .andExpect(jsonPath("$.title").value("Login issue"))
            .andExpect(jsonPath("$.status").value("OPEN"));
    }
    @Test void missingTicketReturns404() throws Exception {
        mvc.perform(get("/tickets/999")).andExpect(status().isNotFound());
    }
}
