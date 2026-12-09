package ru.oivt.rectanglegui.util;

public final class ValidationUtils {
	
	private ValidationUtils() {
		
	}
	
	public static double parsePositiveDouble(String rawText, String fieldName) {
		
		if (rawText == null || rawText.trim().isEmpty()) {
			throw new IllegalArgumentException("Поле ''" + fieldName + "'' не должно быть пустым.");
		}
		
		String normalized = rawText.trim().replace(',', '.');
		
		double value;
		try {
			value = Double.parseDouble(normalized);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Поле ''" + fieldName + "'' должно содержжать число (например, 3.5)");
		}
		
		if (Double.isNaN(value) || Double.isInfinite(value) || value <= 0) {
			throw new IllegalArgumentException("Значение ''" + fieldName + "'' должно быть больше 0.");
		}
		
		return value;
	}
	
}
