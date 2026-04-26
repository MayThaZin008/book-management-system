package com.dematic.bms.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.EqualsAndHashCode;


@Data
@EqualsAndHashCode(callSuper = true) 
public class ScienceJournalDTO extends BookDTO{

	@Min(value=1, message="Science index must be at least 1")
	@Max(value=10, message="Science index cannt exceed 10")
	private int scienceIndex;
}
