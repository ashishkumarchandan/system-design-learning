package learning.systemdesign.ticket;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService service;
    public TicketController(TicketService service) { this.service = service; }
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> find(@PathVariable("id") long id) {
        return ResponseEntity.of(service.getTicket(id));
    }
}
