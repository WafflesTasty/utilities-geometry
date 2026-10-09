package waffles.utils.geom.spaces.arboreal.halved;

import java.util.Iterator;

import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.ArborealSpace;
import waffles.utils.geom.spaces.arboreal.halved.queries.QRYCuboid;
import waffles.utils.geom.spaces.arboreal.halved.queries.QRYPoint;
import waffles.utils.sets.arboreal.Arboreal;
import waffles.utils.sets.arboreal.binary.BiArboreal;

/**
 * A {@code HalvedBoreal} is a plane splitting {@code ArborealSpace}.
 * Each node separates the subspace into an inside and an outside.
 *
 * @author Waffles
 * @since 11 Feb 2026
 * @version 1.1
 *
 * 
 * @param <O>  an object type
 * @see ArborealSpace
 * @see BiArboreal
 * @see Arboreal
 */
public interface HalvedBoreal<O> extends ArborealSpace<O>, BiArboreal, Arboreal.Mutable
{
	/**
	 * A {@code HalvedBoreal.Query} defines queries for a {@code HalvedBoreal} tree.
	 *
	 * @author Waffles
	 * @since 16 Feb 2026
	 * @version 1.1
	 *
	 *
	 * @param <O>  an object type
	 * @see ArborealSpace
	 * @see BiArboreal
	 */
	public static interface Query<O> extends ArborealSpace.Query<O>, BiArboreal.Query<O>
	{		
		/**
		 * Iterates over nodes at a cuboid in a {@code PlanarBoreal}.
		 * 
		 * @param c  a target cuboid
		 * @return   a node iterator
		 * 
		 * 
		 * @see HalvedNodal
		 * @see HyperCuboid
		 * @see Iterator
		 */
		public default <N extends HalvedNodal> Iterator<N> Nodes(HyperCuboid c)
		{
			return new QRYCuboid<>((N) Tree().Root(), c);
		}
		
		/**
		 * Iterates over nodes at a point in a {@code PlanarBoreal}.
		 * 
		 * @param p  a target point
		 * @return   a node iterator
		 * 
		 * 
		 * @see HalvedNodal
		 * @see Iterator
		 * @see Point
		 */
		public default <N extends HalvedNodal> Iterator<N> Nodes(Point p)
		{
			return new QRYPoint<>((N) Tree().Root(), p);
		}
		
		
		@Override
		public abstract HalvedBoreal<O> Tree();
	}

	
	@Override
	public abstract HalvedNodal Root();

	@Override
	public abstract Query<O> Query();
}