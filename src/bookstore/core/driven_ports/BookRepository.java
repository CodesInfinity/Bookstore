package bookstore.core.driven_ports;

import bookstore.core.domain.Book;

public interface BookRepository {

	Book findById(Long id);
	
}
