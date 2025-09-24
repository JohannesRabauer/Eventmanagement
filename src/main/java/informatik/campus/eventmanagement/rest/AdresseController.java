package informatik.campus.eventmanagement.rest;

import informatik.campus.eventmanagement.db.adresse.Adresse;
import informatik.campus.eventmanagement.db.adresse.AdresseRepository;
import informatik.campus.eventmanagement.db.benutzer.Benutzer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/adressen")
public class AdresseController {
    private final AdresseRepository adresseRepository;
    @Autowired
    public AdresseController(AdresseRepository adresseRepository) {this.adresseRepository = adresseRepository;}

    @GetMapping("/all")
    public List<Adresse> findAll() {
        return adresseRepository.findAll();
    }
    @GetMapping("/{id}")
    public Adresse findById(@PathVariable long id) {
        return adresseRepository.findAdresseById(id);
    }
    @PostMapping
    public void create(@RequestBody Adresse adresse) {
        adresseRepository.save(adresse);
    }
    @DeleteMapping
    public void delete(@RequestBody Adresse adresse) {
        adresseRepository.delete(adresse);
    }
    @PutMapping("/{id}")
    public void update(@PathVariable long id, @RequestBody Adresse adresse) {
        Adresse adresseNeu = adresseRepository.findAdresseById(id);
        adresseNeu.setHausnummer(adresse.getHausnummer());
        adresseNeu.setOrt(adresse.getOrt());
        adresseNeu.setPlz(adresse.getPlz());
        adresseNeu.setStrasse(adresse.getStrasse());
        adresseRepository.save(adresseNeu);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id) {
        adresseRepository.delete(adresseRepository.findAdresseById(id));
    }
}
