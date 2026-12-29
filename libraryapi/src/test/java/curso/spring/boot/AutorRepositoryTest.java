package curso.spring.boot;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import libraryapi.LibraryApiApplication;
import libraryapi.model.Autor;
import libraryapi.repository.AutorRepository;

@SpringBootTest(classes = LibraryApiApplication.class)
public class AutorRepositoryTest {
	@Autowired
	private AutorRepository repository;
	Logger logger = Logger.getLogger(AutorRepositoryTest.class.getName());
	@Test
	public void salvarAutorTest() {
		
		Autor autor = new Autor();
		autor.setNascionalidade("Brasileira");
		autor.setNome("Fulano de tal Teste");
		autor.setDataNascimento(LocalDate.of(1993,05,15));
		autor = repository.save(autor);
		 logger.info("Autor salvo: "+autor);
	}
	@Test
	public void atualizarTest() {
		Long id = 2L;
		Optional<Autor> autor = repository.findById(id);
		
		if(autor.isPresent()) {
			logger.info("autor encontrado: "+autor.get());
			Autor autorEncontrado = autor.get();
			autorEncontrado.setDataNascimento(LocalDate.of(1994, 7, 13));
			autorEncontrado.setNome("autor Modificado");
			autorEncontrado = repository.save(autorEncontrado);
			logger.info("autor atualizado: "+autorEncontrado);
		}
	}
	
	@Test
	public void testListarAutor() {
		List<Autor> autores = repository.findAll();
		
		for (Autor autor : autores) {
			logger.info("autor: "+autor);
		}
	}

}
