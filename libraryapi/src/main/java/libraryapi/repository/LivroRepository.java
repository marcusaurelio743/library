package libraryapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import libraryapi.model.Autor;
import libraryapi.model.Livro;
@Repository
@Transactional
public interface LivroRepository extends JpaRepository<Livro, Long> {
	
	List<Livro> findByTitulo(String titulo);
	List<Livro> findByIsbn(String isbn);
	
	@Query("select l from Livro l order by l.titulo")
	List<Livro> listarTodosLivrosOrdenadoTitulo();
	
	@Query("select a from Livro l join l.autor a")
	List<Autor> listarAutoresDosLivros();

}
