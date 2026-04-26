package com.dematic.bms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.DiscriminatorValue;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@DiscriminatorColumn(name="book_type", discriminatorType=DiscriminatorType.STRING)
@DiscriminatorValue("ANTIQUE")
@EqualsAndHashCode(callSuper = true)
public class AntiqueBook extends Book {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "release_year")
	private int releaseYear;
	
    
	@Override
	public double calculateTotalPrice(int currentYear) {
		return super.getQuantity() * super.getPricePerUnit() * (currentYear - releaseYear)/ 10.0;
	}
	

}
