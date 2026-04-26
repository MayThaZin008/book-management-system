package com.dematic.bms.exception;

import java.util.stream.Collectors;

import com.dematic.bms.dto.ErrorResponse;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {
	
	@Override
	public Response toResponse(ConstraintViolationException exception) {
		String error = exception.getConstraintViolations().stream()
				       .map(ConstraintViolation::getMessage)
				       .collect(Collectors.joining(","));
		
		return Response.status(Response.Status.BAD_REQUEST)
				.type(MediaType.APPLICATION_JSON)
				.entity(new ErrorResponse(error)) 
				.build();
		
	}

}
