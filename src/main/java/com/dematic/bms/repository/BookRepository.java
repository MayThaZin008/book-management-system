package com.dematic.bms.repository;

import java.util.List;
import java.util.Map;

import com.dematic.bms.entity.Book;
import com.dematic.bms.exception.BookNotFoundException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class BookRepository {
	
	@PersistenceContext(unitName = "bms")
	private EntityManager em;
		
	public Book save(Book book) {
		em.persist(book);
		return book;
	}
	
	public Book update(String barcode, Book book) {
		var foundedBook = findbyBarcode(barcode);
		
		if(book == null) {
			throw new BookNotFoundException("Book not found for barcode: " + barcode);
		}
		
		foundedBook.setAuthor(book.getAuthor());
		foundedBook.setName(book.getName());
		foundedBook.setQuantity(book.getQuantity());
		foundedBook.setPricePerUnit(book.getPricePerUnit());
		
		return em.merge(foundedBook);
	}
	
	// select * from books where barcode = ?
	public Book findbyBarcode(String barcode) {
		return em.find(Book.class, barcode);
	}
	
	public List<Book> findAll() {
		return em.createQuery("select b from Book b", Book.class).getResultList();
	}
	
	public List<Book> search(Map<String, Object> criteria) {
		StringBuilder queryStr = new StringBuilder("select b from Book b where 1 = 1 ");
		
		if(criteria.containsKey("name")) {
			queryStr.append("and lower(b.name) like :nameParam ");
		}
		if(criteria.containsKey("author")) {
			queryStr.append("and lower(b.author) like :authorParam ");
		}
		if(criteria.containsKey("pricePerUnit")) {
			queryStr.append("and b.pricePerUnit >= :pricePerUnitParam ");
		}
		
		
		TypedQuery<Book> query = em.createQuery(queryStr.toString(), Book.class);
		if(criteria.containsKey("name")) {
			query.setParameter("nameParam", "%" + criteria.get("name").toString().toLowerCase() + "%");
		}
		if(criteria.containsKey("author")) {
			query.setParameter("authorParam", "%" + criteria.get("author").toString().toLowerCase() + "%");
		}
		if(criteria.containsKey("pricePerUnit")) {
			query.setParameter("pricePerUnitParam", criteria.get("pricePerUnit"));
		}
		
		return query.getResultList();
	}

}





