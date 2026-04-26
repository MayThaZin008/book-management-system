package com.dematic.bms.service;

import com.dematic.bms.dto.AntiqueBookDTO;
import com.dematic.bms.dto.BookDTO;
import com.dematic.bms.dto.RegularBookDTO;
import com.dematic.bms.dto.ScienceJournalDTO;
import com.dematic.bms.entity.AntiqueBook;
import com.dematic.bms.entity.Book;
import com.dematic.bms.entity.ScienceJournal;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BookMapper {
	
  public Book toEntity(BookDTO dto) {
	  if (dto == null) return null;
	  
	  Book book;
	  if (dto instanceof AntiqueBookDTO antiqueDto) {
		  AntiqueBook antiqueBook= new AntiqueBook();
		  antiqueBook.setReleaseYear(antiqueDto.getReleaseYear());
		  book = antiqueBook; 
	  }
	  else if (dto instanceof ScienceJournalDTO scienceJournalDTO) {
		  ScienceJournal scienceJournal= new ScienceJournal();
		  scienceJournal.setScienceIndex(scienceJournalDTO.getScienceIndex());
		  book = scienceJournal; 
	  }
	  else {
		  book = new Book();
	  }
	  
	  
	  book.setBarcode(dto.getBarcode());
	  book.setName(dto.getName());
	  book.setAuthor(dto.getAuthor());
	  book.setQuantity(dto.getQuantity());
	  book.setPricePerUnit(dto.getPricePerUnit()); 
	  
	  return book;
  }
  
  public BookDTO toDTO(Book entity) {
      if (entity == null) return null;
	  
	  BookDTO dto ;
	  if (entity instanceof AntiqueBook antiqueBook) {
		  AntiqueBookDTO antiqueDTO= new AntiqueBookDTO();
		  antiqueDTO.setReleaseYear(antiqueBook.getReleaseYear());
		  dto = antiqueDTO; 
	  }
	  else if (entity instanceof ScienceJournal scienceJournal) {
		  ScienceJournalDTO scienceJournalDTO= new ScienceJournalDTO();
		  scienceJournalDTO.setScienceIndex(scienceJournal.getScienceIndex());
		  dto = scienceJournalDTO; 
	  }
	  else {
		  dto =  new RegularBookDTO();
	  }
	  
	  dto.setBarcode(entity.getBarcode());
	  dto.setName(entity.getName());
	  dto.setAuthor(entity.getAuthor());
	  dto.setQuantity(entity.getQuantity());
	  dto.setPricePerUnit(entity.getPricePerUnit()); 
	  
	  return dto;
	  
  }
  
}
