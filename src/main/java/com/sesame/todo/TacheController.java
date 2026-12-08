package com.sesame.todo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private List<Tache> taches = new ArrayList<>();
    private Long prochainId = 3L;

    public TacheController() {
        taches.add(new Tache(1L, "Lire le chapitre 4", false));
        taches.add(new Tache(2L, "Faire les exercices", true));
    }

    @GetMapping
    public List<Tache> lister() {
        return taches;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tache> lire(@PathVariable Long id) {
        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(tache);
    }

    @PostMapping
    public ResponseEntity<Tache> creer(@RequestBody Tache tache) {
        tache.setId(prochainId++);
        taches.add(tache);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(tache);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tache> modifier(
            @PathVariable Long id,
            @RequestBody Tache nouvelleTache) {

        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        tache.setTitre(nouvelleTache.getTitre());
        tache.setTerminee(nouvelleTache.isTerminee());

        return ResponseEntity.ok(tache);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        Tache tache = chercher(id);

        if (tache == null) {
            return ResponseEntity.notFound().build();
        }

        taches.remove(tache);

        return ResponseEntity.noContent().build();
    }

    private Tache chercher(Long id) {
        for (Tache tache : taches) {
            if (tache.getId().equals(id)) {
                return tache;
            }
        }

        return null;
    }
}
