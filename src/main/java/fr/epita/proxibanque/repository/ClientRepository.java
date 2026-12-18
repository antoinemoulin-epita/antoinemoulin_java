package fr.epita.proxibanque.repository;

import fr.epita.proxibanque.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByIdAndActifTrue(Long id);

    List<Client> findByActifTrue();
}
