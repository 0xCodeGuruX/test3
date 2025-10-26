package com.tron.view;

import java.awt.Graphics;

public interface Shape {

	public void draw(Graphics gc);
	public boolean isVertical();
	public int getStartX();
	public int getStartY();
	public int getEndX();
	public int getEndY();
	
}