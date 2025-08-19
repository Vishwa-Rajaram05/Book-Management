package com.project.books.controller;

import com.project.books.entity.Books;
import com.project.books.request.BookRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/api/books")
@RestController
public class BookController {

    private final List<Books> books = new ArrayList<>();

    public BookController(){
        initializeBooks();
    }

    private void initializeBooks(){
        books.addAll(List.of(
                new Books(1, "Java Pro", "Eric Roby", "Computer Science", 2017, 5),
                new Books(2, "Art of Computer Programming", "Donald E. Knuth", "Computer Science", 1987, 5),
                new Books(3, "Why earth is Round", "Darwin", "Geography", 1950, 4),
                new Books(4, "Health Matters", "Vishwa R.", "Biology", 2020, 5),
                new Books(5, "Mastermind of Chess", "Carlson", "Chess", 2023, 3),
                new Books(6, "Recycle Everything", "Ronald", "Science", 2010, 2)
        ));
    }


    @GetMapping
    public List<Books> getBooks(@RequestParam(required = false) String genre) {
        if (genre == null) {
            return books;
        }

        return books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    //  Another way of creating GetMapping

//  @GetMapping("/api/books")
//      public List<Books> getBooks(@RequestParam(required = false) String genre){
//          if (genre == null){
//                return books;
//            }
//          List<Books> filteredBooks = new ArrayList<>();
//
//          for (Books book : books){
//              if (book.getGenre().equalsIgnoreCase(genre)){
//                   filteredBooks.add(book);
//               }
//          }
//          return filteredBooks;
//      }

    //  Another way of creating GetMapping

//    @GetMapping("/api/books/{title}")
//    public Books getBookByTitle(@PathVariable String title){
//        for (Books book : books){
//            if (book.getTitle().equalsIgnoreCase(title)){
//                return book;
//            }
//        }
//        return null;
//    }

    @GetMapping("/{id}")
    public Books getBookById(@PathVariable long id){
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }


//  Another way of creating PostMapping

//    @PostMapping("/api/books")
//    public void createBooks(@RequestBody Books newBook){
//        for (Books book : books){
//            if (book.getTitle().equalsIgnoreCase(newBook.getTitle())){
//                return;
//            }
//        }
//        books.add(newBook);
//    }

//    @PostMapping
//    public void createBooks(@RequestBody Books newBook){
//
//        boolean isNewBook = books.stream()
//                .noneMatch(book -> book.getTitle().equalsIgnoreCase(newBook.getTitle()));
//
//        if (isNewBook){
//            books.add(newBook);
//        }
//    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createBooks(@RequestBody BookRequest bookRequest){

        long id = books.isEmpty() ? 1 : books.get(books.size() - 1).getId() + 1;

        Books book = convertToBook(id, bookRequest);

        books.add(book);

    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public void updateBooks(@PathVariable long id ,@RequestBody BookRequest bookRequest){
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id){
                Books updateBook = convertToBook(id, bookRequest);
                books.set(i, updateBook);
                return;
            }
        }
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable  long id){
        books.removeIf(book -> book.getId() == id);
    }

    public Books convertToBook(long id, BookRequest bookRequest){

        return new Books(
                id,
                bookRequest.getTitle(),
                bookRequest.getAuthor(),
                bookRequest.getGenre(),
                bookRequest.getPublishedYear(),
                bookRequest.getRating()
        );

    }
}
