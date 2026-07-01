package jsp.springboot.service;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.respository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
     @Autowired
     private BookRepository bookRepository;

    public  ResponseStructure<Book> saveBook(Book book){
        ResponseStructure<Book> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Book record saved Successfully");
        res.setData(bookRepository.save(book));
        return res;
    }

    public ResponseStructure<List<Book>> saveAllBooks(List<Book> books){
        ResponseStructure<List<Book>> res=new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("All records saved in db Successfully");
        res.setData(bookRepository.saveAll(books));
        return res;
    }
    public ResponseStructure<List<Book>> getAllBooks(){
        ResponseStructure<List<Book>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Record got fetch successfully");
        res.setData(bookRepository.findAll());
        return res;
    }
    public ResponseStructure<List<Book>> updateBookPatch(String author){
        ResponseStructure<List<Book>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.CREATED.value());
        res.setMessage("Record got updated Successfully");
        res.setData(bookRepository.findByAuthor(author));
        return res;
    }
    public ResponseStructure<String> deleteBook(Integer id){
        ResponseStructure<String> res=new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Record got deleted Successfully");
        res.setData("Success");
        return res;
    }
   public ResponseStructure<List<Book>> getBookByAuthor(String author){
       ResponseStructure<List<Book>> res=new ResponseStructure<>();
       res.setStatusCode(HttpStatus.OK.value());
       res.setMessage("Book record with author got retrieved : "+author+" retrieved");
       res.setData(bookRepository.findByAuthor(author));
       return res;
   }
   public ResponseStructure<Page<Book>> getBookByPagination(int pageNumber, int pageSize) {
       Page<Book> pages = bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
       ResponseStructure<Page<Book>> res = new ResponseStructure<>();
       if (pages.isEmpty()) {
           throw new NoRecordAvailableException("Data is not available to display");
       } else {
           res.setStatusCode(HttpStatus.FOUND.value());
           res.setMessage("Data got fetch SuccessFully");
           res.setData(pages);
       }
       return res;
   }
   public ResponseStructure<List<Book>> getBookBySorting(String FieldName){
        List<Book> pages=bookRepository.findAll(Sort.by(FieldName).descending());
      ResponseStructure<List<Book>> res=new ResponseStructure<>();
      if(pages.isEmpty()){
          throw new NoRecordAvailableException("Data is not available in DB");
      }
      else{
          res.setStatusCode(HttpStatus.FOUND.value());
          res.setMessage("Sorting successFull");
          res.setData(pages);
      }
    return res;
   }
   public ResponseStructure<Page<Book>> getBookByPaginationAndSorting(int PageNumber,int PageSize,String FieldName){
        ResponseStructure<Page<Book>> res=new ResponseStructure<>();
        Page<Book> pages=bookRepository.findAll(PageRequest.of(PageNumber,PageSize,Sort.by(FieldName)));
        if(pages.isEmpty()){
            throw new NoRecordAvailableException("Data is not found in DB");
        }
        else{
            res.setStatusCode(HttpStatus.FOUND.value());
            res.setMessage("Pagination and Sorting SuccessFull");
            res.setData(pages);
        }
        return res;
   }
}
