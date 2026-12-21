package learning.systemdesign.ticket;
import java.util.Optional;
import org.springframework.stereotype.Service;
@Service
public class TicketService {
    private final TicketRepository repository;
    public TicketService(TicketRepository repository) { this.repository = repository; }
    public Optional<Ticket> getTicket(long id) { return repository.findById(id); }
}
