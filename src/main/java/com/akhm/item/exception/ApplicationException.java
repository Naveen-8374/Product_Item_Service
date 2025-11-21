package com.akhm.item.exception;

public class ApplicationException extends RuntimeException {

	private static final long serialVersionUID = 2420479756781526637L;

	public ApplicationException(String message, Throwable cause) {
		super(message,cause);
	}
}
