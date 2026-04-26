package com.dematic.bms.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.dematic.bms.dto.BookDTO;
import com.dematic.bms.entity.Book;
import com.dematic.bms.exception.BookNotFoundException;
import com.dematic.bms.repository.BookRepository;
import com.dematic.bms.util.StringUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BookService {

	@Inject
	private BookRepository repo;

	@Inject
	private BookMapper bookMapper;

	public BookDTO save(BookDTO bookDTO) {
		Book entity = bookMapper.toEntity(bookDTO);
		Book savedEntity = repo.save(entity);
		return bookMapper.toDTO(savedEntity);
	}

	public BookDTO update(String barcode, BookDTO bookDTO) {
		return bookMapper.toDTO(repo.update(barcode, bookMapper.toEntity(bookDTO)));
	}

	public BookDTO getBookByBarcode(String barcode) {
		Book book = repo.findbyBarcode(barcode);
		return bookMapper.toDTO(book);
	}

	public Map<Integer, List<String>> getInventoryList() {
		int currentYear = LocalDate.now().getYear();
		return repo.findAll().stream()
				.collect(Collectors.groupingBy(Book::getQuantity,
						Collectors.collectingAndThen(Collectors.toList(),
								list -> list.stream()
										.sorted(Comparator.comparingDouble(b -> b.calculateTotalPrice(currentYear)))
										.map(Book::getBarcode).collect(Collectors.toList()))));
	}

	public List<BookDTO> search(String name, String author, Double pricePerUnit) {
		Map<String, Object> params = new HashMap<>();
		if (!StringUtil.isEmpty(name)) {
			params.put("name", name);
		}

		if (!StringUtil.isEmpty(author)) {
			params.put("author", author);
		}

		if (null != pricePerUnit) {
			params.put("pricePerUnit", pricePerUnit);
		}

		return repo.search(params).stream().map(bookMapper::toDTO).collect(Collectors.toList());
	}

	public double calculateTotalPrice(String barcode) {
		Book book = repo.findbyBarcode(barcode);
		if (book == null) {
			throw new BookNotFoundException("Book not found for barcode: " + barcode);
		}
		int currentYear = LocalDate.now().getYear();
		return book.calculateTotalPrice(currentYear);
	}

}
