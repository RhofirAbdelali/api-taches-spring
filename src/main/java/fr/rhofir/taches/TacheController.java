package fr.rhofir.taches;

import java.util.List;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/taches")
@CrossOrigin
public class TacheController {

    private final TacheRepository repository;

    public TacheController(TacheRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Tache> lister() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tache> lire(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tache creer(@Valid @RequestBody Tache tache) {
        tache.setId(null);
        return repository.save(tache);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tache> modifier(@PathVariable Long id, @Valid @RequestBody Tache donnees) {
        return repository.findById(id).map(tache -> {
            tache.setTitre(donnees.getTitre());
            tache.setTerminee(donnees.isTerminee());
            return ResponseEntity.ok(repository.save(tache));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
