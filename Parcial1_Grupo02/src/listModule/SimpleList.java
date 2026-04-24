package listModule;

public interface SimpleList<E> {
	public boolean add(E element);
	public void add(int index, E element);
	public E remove(int index);
	public boolean remove(Object Object);
	public void clear();
	public boolean contains(Object Object);
	public E get(int index);
	public E set(int index, E element);
	public int size();
	public boolean isEmpty();
}
