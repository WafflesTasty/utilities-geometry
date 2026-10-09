package waffles.utils.geom.spaces.arboreal.halved.nodal;

import java.util.Iterator;

import waffles.utils.geom.Collidable;
import waffles.utils.geom.shapes.convex.axial.cube.HyperCuboid;
import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.shapes.points.Arrow;
import waffles.utils.geom.shapes.points.Point;
import waffles.utils.geom.spaces.arboreal.NodalSpace;
import waffles.utils.geom.spaces.arboreal.halved.HalvedBoreal;
import waffles.utils.geom.spaces.arboreal.halved.nodal.collide.BPCollision;
import waffles.utils.geom.spatial.bounds.Bounds;
import waffles.utils.sets.arboreal.binary.BiArboreal;
import waffles.utils.sets.arboreal.binary.BiTree;
import waffles.utils.sets.utilities.arboreal.iterators.data.DataIterator;

/**
 * A {@code BPSpace} is a binary partition space implemented as a {@code HalvedBoreal}.
 * Each node separates the subspace through a {@code HSpace} with its left child
 * existing outside and its right child inside the space.
 *
 * @author Waffles
 * @since 14 Feb 2026
 * @version 1.1
 *
 *
 * @see Collidable
 * @see HalvedBoreal
 * @see NodalSpace
 * @see BPNode
 * @see BiTree
 */
public class BPSpace extends BiTree implements Collidable, HalvedBoreal<BPNode>, NodalSpace<BPNode>
{
	/**
	 * A {@code BPSpace.Factory} generates {@code BPNode} objects.
	 *
	 * @author Waffles
	 * @since 14 Feb 2026
	 * @version 1.1
	 *
	 * 
	 * @see BiArboreal
	 */
	public static interface Factory extends BiArboreal.Factory
	{
		@Override
		public default BPNode node(Object... data)
		{
			HSpace s = (HSpace) data[0];
			return new BPNode(Tree(), s);
		}
		
		@Override
		public abstract BPSpace Tree();
	}
	
	/**
	 * A {@code BPSpace.Query} defines spatial queries for a {@code BPSpace}.
	 *
	 * @author Waffles
	 * @since May 12, 2026
	 * @version 1.1
	 *
	 *
	 * @see HalvedBoreal
	 * @see NodalSpace
	 * @see BPNode
	 */
	public class Query implements HalvedBoreal.Query<BPNode>, NodalSpace.Query<BPNode>
	{				
		@Override
		public Iterator<BPNode> at(Point p)
		{
			return new DataIterator<>(Nodes(p));
		}
		
		@Override
		public Iterator<BPNode> in(HyperCuboid c)
		{
			return new DataIterator<>(Nodes(c));
		}
		
		@Override
		public Iterator<BPNode> All()
		{
			return BFSearch(Tree().Root());
		}

		@Override
		public BPSpace Tree()
		{
			return BPSpace.this;
		}
	}
	

	private HyperCuboid box;
	
	/**
	 * Creates a new {@code BPSpace}.
	 * 
	 * @param b  a bounding box
	 * 
	 * 
	 * @see HyperCuboid
	 */
	public BPSpace(HyperCuboid b)
	{
		box = b;
	}
	
	/**
	 * Creates a new {@code BPSpace}.
	 * 
	 * @param o  a space origin
	 * @param s  a space scale
	 * 
	 * 
	 * @see Arrow
	 * @see Point
	 */
	public BPSpace(Point o, Arrow s)
	{
		this(HyperCuboid.create(o, s));
	}

	/**
	 * Checks containment of a {@code Point}.
	 * 
	 * @param o  a point
	 * @return  {@code true} if contained
	 * 
	 * 
	 * @see Point
	 */
	public boolean contains(Point o)
	{		
		if(box.contains(o))
		{
			BPNode n = search(o);
			if(n == null)
			{
				return false;
			}
			
			HSpace s = n.Plane();
			return s.contains(o);
		}
		
		return false;
	}
	
	/**
	 * Searches a {@code BPNode} at a point.
	 * 
	 * @param o  a point
	 * @return   a node
	 * 
	 * 
	 * @see BPNode
	 * @see Point
	 */
	public BPNode search(Point o)
	{
		BPNode n = Root();
		if(n == null)
		{
			return null;
		}
		
		while(!n.isLeaf())
		{
			HSpace s = n.Plane();
			if(s.contains(o))
				n = n.RChild();
			else
				n = n.LChild();
		}
		
		return n;
	}
	

	@Override
	public Query Query()
	{
		return new Query();
	}
			
	@Override
	public Factory Factory()
	{
		return () -> this;
	}
		
	@Override
	public BPCollision Collision()
	{
		return new BPCollision(this);
	}
	
	@Override
	public Bounds Bounds()
	{
		return box.Bounds();
	}
	
	@Override
	public BPNode Root()
	{
		return (BPNode) super.Root();
	}
}