package waffles.utils.geom.spaces.arboreal.halved;

import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.nodal.SpatialNodal;
import waffles.utils.sets.arboreal.binary.BiNodal;

/**
 * A {@code HalvedNodal} is a {@code SpatialNodal} with a splitting plane.
 *
 * @author Waffles
 * @since 14 Feb 2026
 * @version 1.1
 *
 * 
 * @see SpatialNodal
 * @see BiNodal
 */
public interface HalvedNodal extends SpatialNodal, BiNodal
{	
	/**
	 * Returns a {@code HalvedNodal} plane.
	 * 
	 * @return  a splitting plane
	 * 
	 * 
	 * @see HSpace
	 */
	public abstract HSpace Plane();
	
	
	@Override
	public default Point Origin()
	{
		return Plane().Origin();
	}
	
	@Override
	public abstract HalvedNode Arch();
	
	@Override
	public default int Dimension()
	{
		return Plane().Dimension();
	}
}