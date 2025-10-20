package bookstore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import bookstore.core.driven_ports.BookRepository;
import bookstore.core.driver_ports.BookService;
import bookstore.core.driver_ports.BookServiceImpl;

@Configuration
public class SpringBeans {
        @Bean
        BookService bookService(final BookRepository bookRepository) {
            return new BookServiceImpl(bookRepository);

}

}