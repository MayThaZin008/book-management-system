package com.dematic.bms.exception;


import com.dematic.bms.dto.ErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BookNotFoundExceptionMapper implements ExceptionMapper<BookNotFoundException> {

	public Response toResponse(BookNotFoundException exception) {
		return Response.status(Response.Status.NOT_FOUND)
				.entity(new ErrorResponse(exception.getMessage()))
			    .type("application/json")
			    .build();
	}
	
}
