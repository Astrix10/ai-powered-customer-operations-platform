package com.astrix10.customerops.ticket;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
/** Exposes ticket intake and lifecycle operations. */
@RestController @RequestMapping("/api/tickets") @CrossOrigin(origins="http://localhost:5173")
public class TicketController {
 private final TicketRepository repository;
 public TicketController(TicketRepository repository){this.repository=repository;}
 public record CreateTicketRequest(@NotBlank @Size(max=180) String subject,@NotBlank String description,@NotBlank @Email String customerEmail){}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Ticket create(@Valid @RequestBody CreateTicketRequest r){return repository.save(new Ticket(r.subject(),r.description(),r.customerEmail()));}
 @GetMapping public List<Ticket> list(){return repository.findAll();}
 @GetMapping("/{id}") public Ticket get(@PathVariable UUID id){return repository.findById(id).orElseThrow(()->new TicketNotFoundException(id));}
 @PatchMapping("/{id}/status") public Ticket status(@PathVariable UUID id,@RequestParam String status){if(!List.of("OPEN","IN_PROGRESS","WAITING_FOR_CUSTOMER","RESOLVED","CLOSED").contains(status))throw new IllegalArgumentException("Unsupported status");Ticket t=get(id);t.setStatus(status);return repository.save(t);}
}
