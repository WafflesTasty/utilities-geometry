package waffles.utils.geom.shapes.linear.halved;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.alg.lin.measure.vector.Vectors;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.tools.primitives.Floats;

/**
 * A {@code HAxis} is a {@code HSpace} with a normal along a standard axis.
 *
 * @author Waffles
 * @since Oct 1, 2026
 * @version 1.1
 *
 * 
 * @see HSpace
 */
public class HAxis extends HSpace
{
	private static Point P1(int k, int d, int v)
	{
		Vector x = Vectors.create(d);
		float w = Floats.abs(v);		
		x.set(v + w, d);

		return new Point(x, 1f);
	}
	
	private static Point P2(int k, int d, int v)
	{
		Vector x = Vectors.create(d);
		x.set(v, k);
		
		return new Point(x, 1f);
	}

	
	private int plane;
	private float value;
	
	/**
	 * Creates a new {@code HAxis}.
	 * 
	 * @param k  a plane dimension
	 * @param d  a space dimension
	 * @param v  a plane value
	 */
	public HAxis(int k, int d, float v)
	{
		super(P1(k, d, d), P2(k, d, d));
		plane = k; value = v;
	}

	
	/**
	 * Returns the {@code HAxis} value.
	 * 
	 * @return  an axis value
	 */
	public float Value()
	{
		return value;
	}
	
	/**
	 * Returns the {@code HAxis} plane.
	 * 
	 * @return  a plane dimension
	 */
	public int Plane()
	{
		return plane;
	}
}