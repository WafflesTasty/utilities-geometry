package waffles.utils.geom.spaces.lists.query;

import java.util.Iterator;

import waffles.utils.geom.spaces.lists.ListSpace;
import waffles.utils.sets.utilities.keymaps.Pair;

/**
 * A {@code PairIterator} iterates over all pairs in a {@code ListSpace}.
 *
 * @author Waffles
 * @since May 10, 2026
 * @version 1.1
 *
 *
 * @param <O>  an object type
 * @see Iterator
 * @see Pair
 */
public class PairIterator<O> implements Iterator<Pair<O, O>>
{
	private int[] idx;
	private ListSpace<O> space;
	
	/**
	 * Creates a new {@code PairIterator}.
	 * 
	 * @param s  a root space
	 * 
	 * 
	 * @see ListSpace
	 */
	public PairIterator(ListSpace<O> s)
	{
		idx = new int[]{0, 1};
		space = s;
	}
	
	
	Pair<O, O> create()
	{
		O o1 = space.get(idx[0]);
		O o2 = space.get(idx[1]);

		return new Pair.Base<>(o1, o2);
	}

	@Override
	public boolean hasNext()
	{
		return idx[0] < space.Count() - 1;
	}

	@Override
	public Pair<O, O> next()
	{
		Pair<O, O> p = create();

		idx[1] += 1;
		if(idx[1] == space.Count())
		{
			idx[0] += 1;
			idx[1] = idx[0] + 1;
		}
		
		return p;
	}
}