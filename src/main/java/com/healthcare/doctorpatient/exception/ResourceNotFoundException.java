package com.healthcare.doctorpatient.exception;

public class ResourceNotFoundException extends RuntimeException
{
	
	  public ResourceNotFoundException(String message)
	  {
	        super(message);
	    }
}
