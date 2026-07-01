package jsp.springboot.respository;

import jsp.springboot.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Integer> {

    //fetch book by Author
    List<Book> findByAuthor(String Author);

}
