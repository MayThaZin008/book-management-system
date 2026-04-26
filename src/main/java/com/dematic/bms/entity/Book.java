package com.dematic.bms.entity;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="book_type", discriminatorType=DiscriminatorType.STRING)
@DiscriminatorValue("REGULAR")
@Data
@NoArgsConstructor
public class Book implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String barcode;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String author;
	
	@Column(nullable = false)
	private int quantity;
	
	@Column(nullable = false, name="price_per_unit")
	private double pricePerUnit;
	

	public double calculateTotalPrice(int currentYear) {
		return quantity * pricePerUnit;
	}
 
	

}
