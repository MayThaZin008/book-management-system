package com.dematic.bms.entity;

 
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity 
@Data
@NoArgsConstructor
@DiscriminatorColumn(name="book_type", discriminatorType=DiscriminatorType.STRING)
@DiscriminatorValue("SCIENCE")
@EqualsAndHashCode(callSuper = true)
public class ScienceJournal extends Book{
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "science_index")
	private int scienceIndex;
	

	public double calculateTotalPrice(int currentYear) {
		return super.getQuantity() * super.getPricePerUnit() * scienceIndex;
	}

}
