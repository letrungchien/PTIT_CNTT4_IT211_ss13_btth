package org.example.btthss13.controller;

import lombok.RequiredArgsConstructor;
import org.example.btthss13.entity.Book;
import org.example.btthss13.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    @GetMapping
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(service.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Book>> getId1(@PathVariable Long id){
        return ResponseEntity.ok(service.getId1(id));
    }
    @PostMapping
    public ResponseEntity<Book> add(@RequestBody Book book){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.add(book));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id ,@RequestBody Book book){
        return ResponseEntity.ok(service.update(id,book));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Book> delete(@PathVariable Long id){
        service.delete(id);
      return ResponseEntity.noContent().build();
    }


}
