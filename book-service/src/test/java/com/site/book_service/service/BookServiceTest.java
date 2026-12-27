package com.site.book_service.service;

import com.site.book_service.dto.BookRequest;
import com.site.book_service.model.Book;
import com.site.book_service.repository.BookRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookRepository bookRepository;
    private BookService bookService;
    private Book book;
    private BookRequest request;

    @BeforeEach
    void setUp() {

        bookRepository = mock(BookRepository.class);
        bookService = new BookService(bookRepository);

        book = new Book();
        book.setId(1L);
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setIsbn("9780132350884");
        book.setCategory("Programming");
        book.setTotalCopies(5);
        book.setAvailableCopies(5);

        request = new BookRequest(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                "Programming",
                5
        );
    }

    @Test
    void shouldCreateBook() {

        when(bookRepository.save(any(Book.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Book result = bookService.createBook(request);

        assertEquals("Clean Code", result.getTitle());
        assertEquals(5, result.getTotalCopies());
        assertEquals(5, result.getAvailableCopies());

        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void shouldRejectDuplicateIsbn() {

        when(bookRepository.existsByIsbn(request.isbn()))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> bookService.createBook(request)
        );

        assertEquals(
                HttpStatus.CONFLICT,
                exception.getStatusCode()
        );

        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    void shouldReturnAllBooks() {

        when(bookRepository.findAll())
                .thenReturn(List.of(book));

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }

    @Test
    void shouldFindBookById() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void shouldRejectMissingBook() {

        when(bookRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> bookService.getBookById(99L)
        );

        assertEquals(
                HttpStatus.NOT_FOUND,
                exception.getStatusCode()
        );
    }

    @Test
    void shouldSearchBooks() {

        when(bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        "Clean", "Clean"))
                .thenReturn(List.of(book));

        List<Book> result = bookService.searchBooks("Clean");

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }

    @Test
    void shouldPreserveBorrowedCopiesWhenUpdating() {

        // Two copies are currently borrowed.
        book.setAvailableCopies(3);

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        when(bookRepository.save(any(Book.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BookRequest updatedRequest = new BookRequest(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                "Programming",
                10
        );

        Book result = bookService.updateBook(1L, updatedRequest);

        assertEquals(10, result.getTotalCopies());
        assertEquals(8, result.getAvailableCopies());
    }

    @Test
    void shouldDeleteAvailableBook() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        bookService.deleteBook(1L);

        verify(bookRepository).delete(book);
    }

    @Test
    void shouldPreventDeletionOfBorrowedBook() {

        book.setAvailableCopies(3);

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> bookService.deleteBook(1L)
        );

        assertEquals(
                HttpStatus.CONFLICT,
                exception.getStatusCode()
        );

        verify(bookRepository, never()).delete(any(Book.class));
    }
}