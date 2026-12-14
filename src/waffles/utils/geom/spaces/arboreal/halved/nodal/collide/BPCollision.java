package waffles.utils.geom.spaces.arboreal.halved.nodal.collide;

import waffles.utils.geom.Collidable;
import waffles.utils.geom.shapes.Geometry;
import waffles.utils.geom.shapes.collision.Collision;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.halved.nodal.BPSpace;
import waffles.utils.tools.primitives.Doubles;

/**
 * A {@code BPCollision} defines collision checks for a {@code BPSpace}.
 *
 * @author Waffles
 * @since Oct 9, 2026
 * @version 1.1
 *
 * 
 * @see Collision
 */
public class BPCollision extends Collision
{
	/**
	 * Creates a new {@code BPCollision}.
	 * 
	 * @param s  a source space
	 * 
	 * 
	 * @see BPSpace
	 */
	public BPCollision(BPSpace s)
	{
		this(s, Doubles.pow(2, -8));
	}

	/**
	 * Creates a new {@code BPCollision}.
	 * 
	 * @param s  a source space
	 * @param e  an error margin
	 * 
	 * 
	 * @see BPSpace
	 */
	public BPCollision(BPSpace s, double e)
	{
		super(s, e);
	}
	
	
	@Override
	public Response intersect(Collidable c)
	{
		BPSpace s = Source();

		// Eliminate points.
		if(c instanceof Point)
		{
			Point p = (Point) c;
			return new CNTPoint(s, p);
		}
		
		// Eliminate geometry.
		if(c instanceof Geometry)
		{
			Geometry g = (Geometry) c;
			return new ISCGeometry(s, g);
		}
		
		return () -> s;
	}
	
	@Override
	public Response contain(Collidable c)
	{
		BPSpace s = Source();

		// Eliminate points.
		if(c instanceof Point)
		{
			Point p = (Point) c;
			return new CNTPoint(s, p);
		}
		
		return () -> s;
	}
	
	@Override
	public BPSpace Source()
	{
		return (BPSpace) super.Source();
	}
}