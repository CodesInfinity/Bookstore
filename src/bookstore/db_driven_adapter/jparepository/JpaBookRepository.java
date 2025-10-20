package bookstore.db_driven_adapter.jparepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import bookstore.core.domain.Book;
import bookstore.core.domain.BookDoesNotExistException;
import bookstore.core.driven_ports.BookRepository;
import bookstore.db_driven_adapter.domain.BookEntity;

@Component
public class JpaBookRepository implements BookRepository {

	@Autowired //enlaza repositorio y servicio
	private HAAJpaRepository haaJpaRepository;

	@Override
	public Book findById(Long id) {

	Optional<BookEntity> bookEntityOptional = haaJpaRepository.findById(id);

	BookEntity bookEntity = bookEntityOptional.orElseThrow(BookDoesNotExistException::new);

	return bookEntity.toBook();

	}

}
