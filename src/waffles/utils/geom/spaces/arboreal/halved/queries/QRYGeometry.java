package waffles.utils.geom.spaces.arboreal.halved.queries;

import java.util.Iterator;

import waffles.utils.geom.shapes.Geometry;
import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNodal;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNode;
import waffles.utils.sets.queues.Queue;
import waffles.utils.sets.queues.wrapper.FIFOQueue;

/**
 * A {@code QRYGeometry} queries a geometry in a {@code HalvedBoreal}.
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
public class QRYGeometry<N extends HalvedNodal> implements Iterator<N>
{
	private Geometry shape;
	private Queue<HalvedNodal> nodes;
	
	/**
	 * Creates a new {@code QRYGeometry}.
	 * 
	 * @param r  a root nodal
	 * @param s  a shape
	 * 
	 * 
	 * @see Geometry
	 */
	public QRYGeometry(N r, Geometry s)
	{
		shape = s;
		nodes = new FIFOQueue<>();
		nodes.push(r);
	}

	
	private void push(HalvedNodal n)
	{
		if(n != null)
		{
			nodes.push(n);
		}
	}
	
	@Override
	public boolean hasNext()
	{
		return !nodes.isEmpty();
	}

	@Override
	public N next()
	{
		N curr = (N) nodes.pop();
		HalvedNode n = curr.Arch();
		HSpace s = curr.Plane();

		if(s.contains(shape))
			push(n.RChild());
		else
		{
			push(n.LChild());			
			if(s.intersects(shape))
			{
				push(n.RChild());
			}
		}

		return curr;
	}
}