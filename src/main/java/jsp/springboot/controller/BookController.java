package jsp.springboot.controller;

import jsp.springboot.respository.BookRepository;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookService bookService;

    //Insert a record
    //T save(T ref)
    @PostMapping
    public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.saveBook(book), HttpStatus.CREATED);
    }

    // Insert Multiple records
    // List<T> saveAll(List<T> ref)
    @PostMapping("/all")
    public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(@RequestBody List<Book> books) {
        return new ResponseEntity<>(bookService.saveAllBooks(books), HttpStatus.CREATED);
    }

    //Fetch all record
    //List<T> findAll()
    @GetMapping("/all")
    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }

    @PatchMapping("/author/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> updateBookPatch(
            @PathVariable String author,
            @RequestBody Map<String, Object> map
    ) {
        List<Book> books = bookRepository.findByAuthor(author);
        ResponseStructure<List<Book>> structure = new ResponseStructure<>();

        if (!books.isEmpty()) {
            Book book = books.get(0);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();

                switch (key) {
                    case "price":
                        book.setPrice(((Number) value).doubleValue());
                        break;
                    case "published_Year":
                        book.setPublishedYear(((Number) value).intValue());
                        break;
                }
            }
            bookRepository.save(book);

            // Build the success response payload directly here
            structure.setStatusCode(HttpStatus.OK.value());
            structure.setMessage("Book details updated successfully via author.");
            structure.setData(books);

            return new ResponseEntity<>(structure, HttpStatus.OK);

        } else {
            throw new IdNotFoundException("Author not found in DB");
        }
    }

    @DeleteMapping("/author/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
        Optional<Book> opt = bookRepository.findById(id);
        if (opt.isPresent()) {
            bookRepository.delete(opt.get());
            ResponseStructure<String> res = bookService.deleteBook(id);
            return new ResponseEntity<>(res, HttpStatus.OK);
        } else {
            throw new IdNotFoundException("Id not found in DB");
        }
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author) {
        List<Book> books = bookRepository.findByAuthor(author);
        if (!books.isEmpty()) {
            ResponseStructure<List<Book>> res = bookService.getBookByAuthor(author);
            return new ResponseEntity<>(res, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("Book record with author Not found");
        }

    }

    @GetMapping("/pages/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(@PathVariable int pageNumber, @PathVariable int pageSize) {
        return new ResponseEntity<>(bookService.getBookByPagination(pageNumber, pageSize), HttpStatus.OK);
    }

    @GetMapping("/sort/{FieldName}/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String FieldName) {
        return new ResponseEntity<>(bookService.getBookBySorting(FieldName), HttpStatus.OK);
    }
    @GetMapping("/pages/{PageNumber}/{PageSize}/sort/{FieldName}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(@PathVariable int PageNumber,@PathVariable int PageSize,@PathVariable String FieldName){
        return new ResponseEntity<>(bookService.getBookByPaginationAndSorting(PageNumber,PageSize,FieldName),HttpStatus.OK);
    }
}

