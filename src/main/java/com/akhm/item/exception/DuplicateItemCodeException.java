package com.akhm.item.exception;

public class DuplicateItemCodeException extends RuntimeException{

	private static final long serialVersionUID = -5145107050974822387L;
	
	public DuplicateItemCodeException(String message){
		super(message);
	}
}
