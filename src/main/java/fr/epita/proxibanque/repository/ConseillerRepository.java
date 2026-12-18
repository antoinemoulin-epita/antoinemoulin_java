package fr.epita.proxibanque.repository;

import fr.epita.proxibanque.entity.Conseiller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConseillerRepository extends JpaRepository<Conseiller, Long> {
}
