package bookstore.core.driver_ports;

import bookstore.core.domain.Book;

public interface BookService {

	Book getBook(Long id);
		
}
