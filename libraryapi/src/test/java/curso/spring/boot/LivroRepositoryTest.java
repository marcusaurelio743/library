package curso.spring.boot;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import libraryapi.LibraryApiApplication;
import libraryapi.model.Autor;
import libraryapi.model.GeneroLivro;
import libraryapi.model.Livro;
import libraryapi.repository.AutorRepository;
import libraryapi.repository.LivroRepository;

@SpringBootTest(classes = LibraryApiApplication.class)
public class LivroRepositoryTest {
	@Autowired
	private LivroRepository livroRepository;
	@Autowired
	private AutorRepository autorRepository;
	
	Logger logger = Logger.getLogger(LivroRepositoryTest.class.getName());
	
	@Test
	public void testSalvaLivro() {
		Autor autor  = autorRepository.findById(2L).orElse(null);
		
		Livro livro = new Livro();
		livro.setAutor(autor);
		livro.setDataPublicacao(LocalDate.of(2013, 7, 17));
		livro.setIsbn("GGFDFDFDFDF");
		livro.setGenero(GeneroLivro.AVENTRURA);
		livro.setPreco(BigDecimal.valueOf(15.60));
		livro.setTitulo("As aventuras do Barbaro");
		livro = livroRepository.save(livro);
		
		logger.info("livro ISBN: "+livro.getIsbn());
		logger.info("livro TITULO: "+livro.getTitulo());
		logger.info("livro AUTOR: "+livro.getAutor().getNome());
		logger.info("livro GENERO: "+livro.getGenero());
		
		
	}
	@Test
	public void testSalvaLivroCascata() {
		Autor autor = new Autor();
		autor.setNascionalidade("Brasileirasss");
		autor.setNome("Novo Autors");
		autor.setDataNascimento(LocalDate.of(1993,05,15));
		
		autorRepository.save(autor);
		Livro livro = new Livro();
		livro.setAutor(autor);
		livro.setDataPublicacao(LocalDate.of(2013, 7, 17));
		livro.setIsbn("GGFDFDFDFDF");
		livro.setGenero(GeneroLivro.AVENTRURA);
		livro.setPreco(BigDecimal.valueOf(15.60));
		livro.setTitulo("Livro para Teste");
		livro = livroRepository.save(livro);
		
		logger.info("livro ISBN: "+livro.getIsbn());
		logger.info("livro TITULO: "+livro.getTitulo());
		logger.info("livro AUTOR: "+livro.getAutor().getNome());
		logger.info("livro GENERO: "+livro.getGenero());
		
		
	}
	
	@Test
	public void atualizarAutorLivroTest() {
		Livro livroparaAtualizar = livroRepository.findById(5L).orElse(null);
		Autor autor = autorRepository.findById(3L).orElse(null);
		livroparaAtualizar.setAutor(autor);
		livroparaAtualizar.setTitulo("Livro Novo Capa dura");
		
		livroRepository.save(livroparaAtualizar);
		logger.info("livro ISBN: "+livroparaAtualizar.getIsbn());
		logger.info("livro TITULO: "+livroparaAtualizar.getTitulo());
		logger.info("livro AUTOR: "+livroparaAtualizar.getAutor().getNome());
		logger.info("livro GENERO: "+livroparaAtualizar.getGenero());
		
	}
	@Test
	public void deletarLivoTest() {
		livroRepository.deleteById(3L);
	}
	
	@Test
	public void buscaPorTituloTest() {
		List<Livro> livros = livroRepository.findByTitulo("As aventuras do Barbaro");
		logger.info("Lista de livros encontrado");
		logger.info("=====================================================================");
		for (Livro livro : livros) {
			logger.info(""+livro);
		}
	}
	
	@Test
	public void buscaPorIsbnTest() {
		List<Livro> livros = livroRepository.findByIsbn("GGFDFDFDFDF");
		logger.info("Lista de livros encontrado");
		logger.info("=====================================================================");
		for (Livro livro : livros) {
			logger.info(""+livro);
		}
		
		logger.info("======================================================================");
	}
	@Test
	public void testListaBuscaOrdenada() {
		List<Livro> livros = livroRepository.listarTodosLivrosOrdenadoTitulo();
		logger.info("================================================================================");
		for (Livro livro : livros) {
			logger.info(""+livro);
		}
		logger.info("======================================================");
	}
	
	@Test
	public void testListarAutoresLivro() {
		List<Autor> autoresLivro = livroRepository.listarAutoresDosLivros();
		logger.info("====================Autores==============================");
			for (Autor autor : autoresLivro) {
				logger.info(""+autor);
			}
		
		logger.info("==================================================");
	}

}
