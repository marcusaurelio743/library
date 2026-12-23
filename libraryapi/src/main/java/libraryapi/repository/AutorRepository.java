package libraryapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import libraryapi.model.Autor;
@Repository
@Transactional
public interface AutorRepository extends JpaRepository<Autor, Long> {

}
