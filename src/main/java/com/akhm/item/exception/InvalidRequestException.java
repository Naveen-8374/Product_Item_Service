package com.akhm.item.exception;

public class InvalidRequestException extends RuntimeException {

	private static final long serialVersionUID = -5165458432913074342L;

	public InvalidRequestException(String message) {
		super(message);
	}

}
