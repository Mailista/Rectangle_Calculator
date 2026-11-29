package ru.oivt.rectanglegui.model;

public class Rectangle {
	
	private double a; 		//a - длина
	private double b; 		//b - ширина
	
	public Rectangle(double a, double b) {
		if (a <= 0 || b <= 0) {
			throw new IllegalArgumentException("Стороны прямоугольника должны быть больше нуля.");	
		}
		this.a = a;
		this.b = b;
	}
	
	public double getA() {
		return a;
	}
	
	public double getB() {
		return b;
	}
	// Периметр
	public double perimeter() { 
		return 2 * (a + b);
	}
	// Площадь
	public double area() {
		return a * b;
	}
	// Диагональ
	public double diagonal() {
		return Math.hypot(a, b);
	}
	// Радиус вписанной окружности
	public double inscribedCircleRadius() {
		if (Math.abs(a - b) > 1e-9) {
			throw new IllegalStateException("Вписать в окружность можно только квадрат (a = b).");
		}
		return a / 2.0;
	}
	// Является ли прямоугольник квадратом
	public boolean isSquare() {
		return Math.abs(a - b) <= 1e-9;
	}
}
