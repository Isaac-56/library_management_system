package com.site.book_service.service;

import com.site.book_service.dto.BookRequest;
import com.site.book_service.model.Book;
import com.site.book_service.repository.BookRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;

    // Constructor injection
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add a new book
    @Transactional
    public Book createBook(BookRequest request) {

        String isbn = request.isbn().trim();

        if (bookRepository.existsByIsbn(isbn)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A book with this ISBN already exists"
            );
        }

        Book book = new Book();

        book.setTitle(request.title().trim());
        book.setAuthor(request.author().trim());
        book.setIsbn(isbn);
        book.setCategory(request.category().trim());
        book.setTotalCopies(request.totalCopies());
        book.setAvailableCopies(request.totalCopies());

        return bookRepository.save(book);
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get a specific book
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Book not found"
                ));
    }

    // Search by title or author
    public List<Book> searchBooks(String keyword) {

        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        keyword, keyword
                );
    }

    // Update book information
    @Transactional
    public Book updateBook(Long id, BookRequest request) {

        Book book = getBookById(id);

        String isbn = request.isbn().trim();

        if (!book.getIsbn().equalsIgnoreCase(isbn)
                && bookRepository.existsByIsbn(isbn)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A book with this ISBN already exists"
            );
        }

        int borrowedCopies =
                book.getTotalCopies() - book.getAvailableCopies();

        if (request.totalCopies() < borrowedCopies) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Total copies cannot be less than borrowed copies"
            );
        }

        book.setTitle(request.title().trim());
        book.setAuthor(request.author().trim());
        book.setIsbn(isbn);
        book.setCategory(request.category().trim());
        book.setTotalCopies(request.totalCopies());
        book.setAvailableCopies(
                request.totalCopies() - borrowedCopies
        );

        return bookRepository.save(book);
    }

    // Delete a book
    @Transactional
    public void deleteBook(Long id) {

        Book book = getBookById(id);

        if (book.getAvailableCopies() != book.getTotalCopies()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete a book while copies are borrowed"
            );
        }

        bookRepository.delete(book);
    }
}