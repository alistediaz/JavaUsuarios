package com.mario.usuarios.utils;

public abstract  class RegExUtils {
	public static boolean validateEmailFormat(String emailAddress) {
		String regExPattern = "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@"
		        + "[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$";
		
		return ValidateStringWithRegEx.validateStringWithRegEx(emailAddress, regExPattern);
	}
	
	public static boolean validatePasswordRules(String password, String passwordRegEx) {
		return ValidateStringWithRegEx.validateStringWithRegEx(password, passwordRegEx);
	}
}
