/**
 * File: CS106A_DrawTrain.java
 * ----------------------------
 * This Java program draws a train. The dimensions and 
 * code for methods drawCarFrame,drawWheel, drawBoxcar, 
 * and drawEngine were provided by Eric Roberts' 'Art
 * & Science of Java'. I am providing the drawSmoke-
 * stack, drawCab, drawCowcatcher, and drawCaboose
 * methods.
 * 
 */

import acm.program.*;
import acm.graphics.*;
import java.awt.*;

public class CS106A_DrawTrain extends GraphicsProgram
{	
	public void run()
	{ 
		double trainWidth = 3 * CAR_WIDTH + 4 * CONNECTOR;
		double x = (getWidth() - trainWidth) / 2;
		double y = getHeight();
		double dx = CAR_WIDTH + CONNECTOR;
		drawEngine(x, y);
		drawBoxcar(x + dx, y, Color.GREEN);
		drawCaboose(x + 2 * dx, y);
	}
	
	
	private void drawCarFrame(double x, double y, Color color)
	{
		double x0 = x + CONNECTOR;
		double y0 = y - CAR_BASELINE;
		double top = y0 - CAR_HEIGHT;
		add(new GLine(x, y0, x + CAR_WIDTH + 2 * CONNECTOR, y0));
		drawWheel(x0 + WHEEL_INSET, y - WHEEL_RADIUS);
		drawWheel(x0 + CAR_WIDTH - WHEEL_INSET, y - WHEEL_RADIUS);
		GRect r = new GRect(x0, top, CAR_WIDTH, CAR_HEIGHT);
		r.setFillColor(color);
		r.setFilled(true);
		add(r);
	}
	
	
	private void drawWheel(double x, double y)
	{
		double r = WHEEL_RADIUS;
		GOval wheel = new GOval(x - r, y - r, 2 * r, 2 * r);
		wheel.setFillColor(Color.GRAY);
		wheel.setFilled(true);
		add(wheel);
	}
	
	
	private void drawBoxcar(double x, double y, Color color)
	{
		drawCarFrame(x, y, color);
		double xRight = x + CONNECTOR + CAR_WIDTH / 2;
		double xLeft = xRight - DOOR_WIDTH;
		double yDoor = y - CAR_BASELINE - DOOR_HEIGHT;
		add(new GRect(xLeft, yDoor, DOOR_WIDTH, DOOR_HEIGHT));
		add(new GRect(xRight, yDoor, DOOR_WIDTH, DOOR_HEIGHT));
	}
	
	
	private void drawEngine(double x, double y)
	{
		drawCarFrame(x, y, Color.BLACK);
		drawSmokestack(x, y);
		drawCab(x + CONNECTOR + CAR_WIDTH - CAB_WIDTH, y, Color.BLACK);
		drawCowcatcher(x, y);
	}
	
	/**MINE*/
	private void drawSmokestack(double x, double y)
	{
		GRect smokeStack = new GRect(
				x + CONNECTOR + SMOKESTACK_INSET, y - WHEEL_RADIUS - CAR_HEIGHT - SMOKESTACK_HEIGHT, 
				SMOKESTACK_WIDTH, SMOKESTACK_HEIGHT		
		);
		smokeStack.setFillColor(Color.BLACK);
		smokeStack.setFilled(true);
		add(smokeStack);
	}
	
	
	private void drawCab(double x, double y, Color color)
	{
		GRect cab = new GRect(
				x, y - CAR_BASELINE - CAR_HEIGHT - CAB_HEIGHT, 
				CAB_WIDTH, CAB_HEIGHT		
		);
		cab.setFillColor(color);
		cab.setFilled(true);
		add(cab);
	}
	
	
	private void drawCowcatcher(double x, double y)
	{
		double x0 = x;
		double y0 = y - CAR_BASELINE;
		double x1 = x0 + CONNECTOR;
		double y1 = y0 - CAR_HEIGHT / 2;
		GLine catcherLine1 = new GLine(x0, y0, x1, y1);
		GLine catcherLine2 = new GLine(x0 + CONNECTOR / 2, y0, x1, y1);
		add(catcherLine1);
		add(catcherLine2);
	}
	
	
	private void drawCaboose(double x, double y)
	{
		drawCarFrame(x, y, Color.GRAY);
		drawCab(x + CONNECTOR + (CAR_WIDTH / 2) - (CAB_WIDTH / 2), y, Color.GRAY);
	}
	
	/** Dimensions of the frame of a train car */
	private static final double CAR_WIDTH = 75;
	private static final double CAR_HEIGHT = 36;
	
	/** Distance from the bottom of a train car to the track below it */
	private static final double CAR_BASELINE = 10;

	/** Width of the connector, which overlaps between successive cars */
	private static final double CONNECTOR = 6;
	
	/** Radius of the wheels on each car */
	private static final double WHEEL_RADIUS = 8;
	
	/** Distance from the edge of the frame to the center of the wheel */
	private static final double WHEEL_INSET = 16;
	
	/** Dimensions of the cab on the engine */
	private static final double CAB_WIDTH = 35;
	private static final double CAB_HEIGHT = 8;
	
	/** Dimensions of the smokestack and its distance from the front */
	private static final double SMOKESTACK_WIDTH = 8;
	private static final double SMOKESTACK_HEIGHT = 8;
	private static final double SMOKESTACK_INSET = 8;
		
	/** Dimensions of the door panels on the boxcar */
	private static final double DOOR_WIDTH = 18;
	private static final double DOOR_HEIGHT = 32;
	
	/** Dimensions of the cupola on the caboose */
	private static final double CUPOLA_WIDTH = 35;
	private static final double CUPOLA_HEIGHT = 8;
}