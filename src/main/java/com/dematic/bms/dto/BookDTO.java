package com.dematic.bms.dto;

import jakarta.json.bind.annotation.JsonbSubtype;
import jakarta.json.bind.annotation.JsonbTypeInfo;
import jakarta.validation.constraints.*;
import lombok.Data;


@Data
@JsonbTypeInfo( key= "type",
                 value = { @JsonbSubtype(type = RegularBookDTO.class, alias = "REGULAR"),
                		   @JsonbSubtype(type = AntiqueBookDTO.class, alias = "ANTIQUE"),
                		   @JsonbSubtype(type = ScienceJournalDTO.class, alias = "SCIENCE") 
                		 }
		)


public abstract class BookDTO {
	
	@NotBlank(message= "Barcode is required")
	private String barcode;
	
	@NotBlank(message= "Name is required")
	private String name;
	
	@NotBlank(message= "Author is required")
	private String author;
	
	@Min(value =0, message= "Quantity cant be negative")
	private int quantity;
	
	@Min(value =0, message= "Price must be positive")
	private double pricePerUnit;
	

}
