package com.dematic.bms.controller;

import com.dematic.bms.dto.BookDTO;
import com.dematic.bms.dto.TotalPriceDTO;
import com.dematic.bms.service.BookService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class BookController {
	
	@Inject
	private BookService bookService;
	
	@POST
	public Response saveBook(@Valid BookDTO bookDTO) {
		BookDTO savedBook = bookService.save(bookDTO);
		return Response.status(Response.Status.CREATED).entity(savedBook).build();
	}
	
	@PUT
	@Path("/{barcode}")
	public Response updatebook(@PathParam("barcode") String barcode, @Valid BookDTO bookDTO) {
		return Response.ok(bookService.update(barcode, bookDTO)).build();
	}
	
	@GET
	@Path("/{barcode}")
	public Response getBookByBarcode(@PathParam("barcode") String barcode) {
		BookDTO dto = bookService.getBookByBarcode(barcode);
		return Response.ok(dto).build();
	}
	
	@GET
	@Path("/inventory")
	public Response getInventory() {
		return Response.ok(bookService.getInventoryList()).build();
	}
	
	@GET
	@Path("/search")
	public Response searchBooks(
				@QueryParam("name") String name,
				@QueryParam("author") String author,
				@QueryParam("pricePerUnit") Double pricePerUnit
			) {
		return Response.ok(bookService.search(name, author, pricePerUnit)).build();
		
	}
	
	@GET
	@Path("/{barcode}/price") // http://localhost:8080/api/book/1001/price
	public Response calculateTotalPrice(@PathParam("barcode") String barcode) {
		double totalPrice = bookService.calculateTotalPrice(barcode);
		return Response.ok(new TotalPriceDTO(barcode, totalPrice)).build();
	}
	

}
