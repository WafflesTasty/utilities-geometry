package waffles.utils.geom.spaces.arboreal.halved.queries;

import java.util.Iterator;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNodal;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNode;
import waffles.utils.sets.queues.Queue;
import waffles.utils.sets.queues.wrapper.FIFOQueue;

/**
 * A {@code QRYCuboid} queries a cuboid in a {@code PlanarBoreal}.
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
public class QRYCuboid<N extends HalvedNodal> implements Iterator<N>
{
	private HyperCuboid cube;
	private Queue<HalvedNodal> nodes;
	
	/**
	 * Creates a new {@code QRYCuboid}.
	 * 
	 * @param r  a root nodal
	 * @param c  a cuboid
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public QRYCuboid(N r, HyperCuboid c)
	{
		nodes = new FIFOQueue<>();
		nodes.push(r);
		cube = c;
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

		if(s.contains(cube))
			nodes.push(n.RChild());
		else if(!s.intersects(cube))
			nodes.push(n.LChild());
		else
		{
			nodes.push(n.LChild());
			nodes.push(n.RChild());
		}

		return curr;
	}
}