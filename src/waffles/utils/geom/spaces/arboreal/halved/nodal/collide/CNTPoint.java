package waffles.utils.geom.spaces.arboreal.halved.nodal.collide;

import waffles.utils.alg.lin.measure.vector.Vector;
import waffles.utils.alg.lin.measure.vector.Vectors;
import waffles.utils.geom.shapes.collision.Collision.Response;
import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.halved.nodal.BPNode;
import waffles.utils.geom.spaces.arboreal.halved.nodal.BPSpace;
import waffles.utils.geom.spatial.bounds.Bounds;

/**
 * A {@code CNTPoint} computes a containment {@code Response} between a bp space and a point.
 *
 * @author Waffles
 * @since Oct 9, 2026
 * @version 1.1
 *
 * 
 * @see Response
 */
public class CNTPoint implements Response
{
	private Point tgt;
	private BPSpace src;
	private Response rsp;
	private BPNode node;

	/**
	 * Creates a new {@code CNTPoint}.
	 * 
	 * @param s  a source space
	 * @param t  a target point
	 * 
	 * 
	 * @see BPSpace
	 * @see Point
	 */
	public CNTPoint(BPSpace s, Point t)
	{
		src = s;
		tgt = t;
	}

	
	Response Response()
	{
		if(rsp == null)
		{
			Bounds b = src.Bounds();
			rsp = b.Box().contain(tgt);
			if(rsp.hasImpact())
			{
				node = src.search(tgt);
				if(node != null)
				{
					HSpace s = node.Plane();
					rsp = s.contain(tgt);
				}
			}
		}
				
		return rsp;
	}

	@Override
	public Point Shape()
	{
		return tgt;
	}
	
	@Override
	public Vector Distance()
	{
		if(!hasImpact())
		{
			return rsp.Distance();
		}

		int dim = Dimension();
		return Vectors.create(dim);
	}
	
	@Override
	public Vector Penetration()
	{
		if(hasImpact())
		{
			return rsp.Penetration();
		}

		int dim = Dimension();
		return Vectors.create(dim);
	}
	
	@Override
	public boolean hasImpact()
	{
		return Response().hasImpact();
	}
	
	@Override
	public BPSpace Source()
	{
		return src;
	}
	
	@Override
	public Point Contact()
	{
		return tgt;
	}
}