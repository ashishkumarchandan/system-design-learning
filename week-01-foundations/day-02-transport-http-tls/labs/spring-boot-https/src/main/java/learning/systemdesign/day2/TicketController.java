package learning.systemdesign.day2;

import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    record Ticket(long id, String title, String status) {}
    private final Map<Long, Ticket> tickets = Map.of(
            101L, new Ticket(101, "Login issue", "OPEN"),
            102L, new Ticket(102, "Search issue", "CLOSED"));

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> find(@PathVariable("id") long id) {
        return ResponseEntity.of(Optional.ofNullable(tickets.get(id)));
    }
}
