package waffles.utils.geom.spaces.arboreal.halved.queries;

import java.util.Iterator;

import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNodal;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNode;

/**
 * A {@code QRYPoint} queries a point in a {@code HalvedBoreal}.
 *
 * @author Waffles
 * @since 31 Jul 2020
 * @version 1.1
 *
 *
 * @param <N>  a nodal type
 * @see HalvedNodal
 * @see Iterator
 */
public class QRYPoint<N extends HalvedNodal> implements Iterator<N>
{
	private Point pnt;
	private HalvedNodal next;
	
	/**
	 * Creates a new {@code QRYPoint}.
	 *
	 * @param r  a root nodal
	 * @param p  a point
	 *
	 * 
	 * @see Point
	 */
	public QRYPoint(N r, Point p)
	{
		next = r;
		pnt = p;
	}

	
	@Override
	public boolean hasNext()
	{
		return next != null;
	}

	@Override
	public N next()
	{
		N curr = (N) next;
		
		HalvedNode n = next.Arch();
		if(n.isLeaf())
			next = null;
		else
		{
			HSpace s = next.Plane();
			if(s.contains(pnt))
				next = n.RChild();
			else
				next = n.LChild();			
		}
		
		return curr;
	}
}