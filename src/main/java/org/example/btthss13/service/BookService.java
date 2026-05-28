package org.example.btthss13.service;

import lombok.RequiredArgsConstructor;
import org.example.btthss13.entity.Book;
import org.example.btthss13.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private  final BookRepository repository;

    public List<Book> getAll(){
      return   repository.findAll();
    }
    public Optional<Book> getId1(Long id){
        return repository.findById(id);
    }
    public Book add(Book book){
        return repository.save(book);
    }
    public Book update(Long id,Book book){
      return repository.findById(id).map(b->{
          b.setTitle(book.getTitle());
          b.setAuthor(book.getAuthor());
          b.setCategory(book.getCategory());
          b.setQuantity(book.getQuantity());
          return repository.save(b);
      }).orElseThrow(()->new RuntimeException("Loi"));

    }
    public void delete(Long id){
        repository.deleteById(id);
    }

}
