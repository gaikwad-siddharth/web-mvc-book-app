package in.siddharth.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.siddharth.enity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

}
