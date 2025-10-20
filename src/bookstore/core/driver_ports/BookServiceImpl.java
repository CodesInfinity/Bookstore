package bookstore.core.driver_ports;

import bookstore.core.domain.Book;
import bookstore.core.driven_ports.BookRepository;

public class BookServiceImpl implements BookService {

	private BookRepository bookRepository;

	public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
	}
	
	@Override
	public Book getBook(Long id) {
        return bookRepository.findById(id);	
    }
	
}
