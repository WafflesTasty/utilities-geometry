package waffles.utils.geom.spaces.lists;

import java.util.Iterator;

import waffles.utils.geom.spaces.Manifold;
import waffles.utils.geom.spaces.lists.query.PairIterator;
import waffles.utils.sets.countable.wrapper.JavaList;
import waffles.utils.sets.utilities.keymaps.Pair;

/**
 * A {@code ListSpace} defines a {@code JavaList} as a {@code Manifold}.
 *
 * @author Waffles
 * @since 24 Feb 2026
 * @version 1.1
 * 
 * 
 * @param <O>  an object type
 * @see JavaList
 * @see Manifold
 */
public abstract class ListSpace<O> extends JavaList<O> implements Manifold<O>
{
	/**
	 * A {@code Query} defines queries for a {@code ListSpace}.
	 *
	 * @author Waffles
	 * @since Oct 16, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Manifold
	 */
	public class Query implements Manifold.Query<O>
	{
		@Override
		public Iterator<Pair<O, O>> Pairs()
		{
			return new PairIterator<>(ListSpace.this);
		}
	
		@Override
		public Iterator<O> All()
		{
			return iterator();
		}
	}
	
	
	@Override
	public Query Query()
	{
		return new Query();
	}
}