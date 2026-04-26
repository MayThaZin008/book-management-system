package com.dematic.bms.dto;


import jakarta.validation.constraints.Max;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true) 
public class AntiqueBookDTO  extends BookDTO{
	
	@Max(value = 1900, message="Release year cant be more recent than 1900")
	private int releaseYear;

}
