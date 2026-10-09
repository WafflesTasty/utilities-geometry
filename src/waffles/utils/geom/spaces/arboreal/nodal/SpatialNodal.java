package waffles.utils.geom.spaces.arboreal.nodal;

import waffles.utils.geom.spatial.maps.data.unary.Positioned;
import waffles.utils.sets.utilities.arboreal.Nodal;

/**
 * A {@code SpatialNodal} defines a {@code Nodal Geometry}.
 *
 * @author Waffles
 * @since 16 Feb 2026
 * @version 1.1
 *
 * 
 * @see Positioned
 * @see Nodal
 */
public interface SpatialNodal extends Positioned, Nodal
{
	/**
	 * Returns the parent of the {@code SpatialNodal}.
	 * 
	 * @return  a nodal parent
	 */
	public default SpatialNodal Parent()
	{
		return (SpatialNodal) Arch().Parent();
	}
}