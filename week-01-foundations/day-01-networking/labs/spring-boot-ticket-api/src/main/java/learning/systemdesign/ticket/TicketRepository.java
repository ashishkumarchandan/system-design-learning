package learning.systemdesign.ticket;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class TicketRepository {
    private final JdbcTemplate jdbc;
    public TicketRepository(JdbcTemplate jdbc) { this.jdbc = jdbc; }
    public Optional<Ticket> findById(long id) {
        return jdbc.query("SELECT id, title, status FROM tickets WHERE id = ?",
            (rs, row) -> new Ticket(rs.getLong("id"), rs.getString("title"), rs.getString("status")),
            id).stream().findFirst();
    }
}
