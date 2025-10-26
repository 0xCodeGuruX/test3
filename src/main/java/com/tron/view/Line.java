package com.tron.view;

import java.awt.Graphics;

public class Line implements Shape {
	
	private int x;
	private int y;
	private int x2;
	private int y2;
	
	public Line(int x, int y, int x2, int y2) {
		this.x = x;
		this.y = y;
		this.x2 = x2;
		this.y2 = y2;
	}
	
	public void draw(Graphics gc) {
		gc.drawLine(x, y, x2, y2);
	}
	
	public boolean isVertical() {
		return (x == x2);
	}
	
	public int getStartX() {
		return x;
	}
	
	public int getStartY() {
		return y;
	}
	
	public int getEndX() {
		return x2;
	}
	
	public int getEndY() {
		return y2;
	}
}