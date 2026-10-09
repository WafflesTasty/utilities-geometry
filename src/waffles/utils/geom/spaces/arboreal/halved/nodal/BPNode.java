package waffles.utils.geom.spaces.arboreal.halved.nodal;

import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.geom.spaces.arboreal.halved.HalvedNode;

/**
 * A {@code BPNode} is a single node in a {@code BPSpace}.
 *
 * @author Waffles
 * @since 14 Feb 2026
 * @version 1.1
 *
 *
 * @see HalvedNode
 */
public class BPNode extends HalvedNode
{
	/**
	 * Creates a new {@code BPNode}.
	 * 
	 * @param p  a parent space
	 * @param s  a half space
	 * 
	 * 
	 * @see BPSpace
	 * @see HSpace
	 */
	public BPNode(BPSpace p, HSpace s)
	{
		super(p); setSpace(s);
	}

	
	@Override
	public BPNode Parent()
	{
		return (BPNode) super.Parent();
	}
	
	@Override
	public BPNode LChild()
	{
		return (BPNode) super.LChild();
	}
	
	@Override
	public BPNode RChild()
	{
		return (BPNode) super.RChild();
	}
	
	@Override
	public BPNode Arch()
	{
		return this;
	}
}