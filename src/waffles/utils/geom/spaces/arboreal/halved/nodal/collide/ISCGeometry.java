package waffles.utils.geom.spaces.arboreal.halved.nodal.collide;

import waffles.utils.geom.shapes.Geometry;
import waffles.utils.geom.shapes.collision.Collision.Response;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.spaces.arboreal.halved.nodal.BPNode;
import waffles.utils.geom.spaces.arboreal.halved.nodal.BPSpace;

/**
 * An {@code ISCGeometry} computes an intersection {@code Response} between a bp space and a geometry.
 *
 * @author Waffles
 * @since Oct 9, 2026
 * @version 1.1
 *
 * 
 * @see Response
 */
public class ISCGeometry implements Response
{
	private BPSpace src;
	private Boolean impact;
	private Geometry tgt;

	/**
	 * Creates a new {@code CNTPoint}.
	 * 
	 * @param s  a source space
	 * @param t  a target shape
	 * 
	 * 
	 * @see Geometry
	 * @see BPSpace
	 */
	public ISCGeometry(BPSpace s, Geometry t)
	{
		src = s;
		tgt = t;
	}

	
	boolean hasImpact(BPNode n)
	{
		BPNode l = n.LChild();
		BPNode r = n.RChild();
		HSpace p = n.Plane();
		
		if(p.intersects(tgt))
		{
			if(r == null)
				return true;
			if(hasImpact(r))
			{
				return true;
			}
		}
		
		if(hasImpact(l))
		{
			return true;
		}
		
		return false;
	}

	@Override
	public boolean hasImpact()
	{
		if(impact == null)
		{
			HyperCuboid c = src.Bounds().Box();
			if(!c.intersects(tgt))
				impact = false;
			else
			{
				BPNode n = src.Root();
				impact = hasImpact(n);				
			}
		}
		
		return impact;
	}
	
	@Override
	public BPSpace Source()
	{
		return src;
	}
}