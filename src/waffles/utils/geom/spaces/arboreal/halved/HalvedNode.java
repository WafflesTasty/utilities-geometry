package waffles.utils.geom.spaces.arboreal.halved;

import waffles.utils.geom.shapes.linear.halved.HSpace;
import waffles.utils.sets.arboreal.binary.BiNode;

/**
 * 
 * A {@code HalvedNode} is a node in a {@code HalvedBoreal}.
 *
 * @author Waffles
 * @since 14 Feb 2026
 * @version 1.1
 *
 * 
 * @see HalvedNodal
 * @see BiNode
 */
public class HalvedNode extends BiNode implements HalvedNodal
{
	private HSpace space;

	/**
	 * Creates a new {@code HalvedNode}.
	 * 
	 * @param p  a parent space
	 * 
	 * 
	 * @see HalvedBoreal
	 */
	public HalvedNode(HalvedBoreal<?> p)
	{
		super(p);
	}
	
	/**
	 * Changes the {@code HalvedNode} space.
	 * 
	 * @param s  a half space
	 * 
	 * 
	 * @see HSpace
	 */
	public void setSpace(HSpace s)
	{
		space = s;
	}

	
	@Override
	public HalvedNodal Parent()
	{
		return (HalvedNodal) super.Parent();
	}
	
	@Override
	public HalvedBoreal<?> Set()
	{
		return (HalvedBoreal<?>) super.Set();
	}
		
	@Override
	public HalvedNodal LChild()
	{
		return (HalvedNodal) super.LChild();
	}
	
	@Override
	public HalvedNodal RChild()
	{
		return (HalvedNodal) super.RChild();
	}
			
	@Override
	public HalvedNode Arch()
	{
		return this;
	}
	
	@Override
	public HSpace Plane()
	{
		return space;
	}
}