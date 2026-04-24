package stackModule;

public class SimpleArrayStack<E> implements SimpleStack<E> {

	private E[] elements;
	private static final int DEFAULT_CAPACITY = 4;
	private int size = 0;
	

	@SuppressWarnings("unchecked")
	public SimpleArrayStack() {
		elements = (E[]) new Object[DEFAULT_CAPACITY];
	}
	
	@SuppressWarnings("unchecked")
	public SimpleArrayStack(int capacity) {
		elements = (E[]) new Object[capacity];
	}

	@Override
	public void push(E element) {
		if (validateSize()) {
			resize();
		}
		elements[size] = element;
		this.size ++;

	}

	@Override
	public E pop() {
		E elementRemoved = elements[size-1];
		elements[size-1] = null;
		this.size --;
		return elementRemoved;
	}

	@Override
	public E peek() {
		return elements[size-1];
	}

	@Override
	public void clear() {
		elements = (E[]) new Object[DEFAULT_CAPACITY];
		this.size = 0;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		if (this.size == 0) return true;
		else return false;
	}
	
	public boolean validateSize() {
		if (size() == elements.length) return true;
		else return false;
	}
	
	public void resize() {
		E[] newElements = (E[]) new Object[elements.length * 2];
		
		for (int i = 0; i<elements.length; i++) {
			newElements[i] = elements[i];
		}
		elements = newElements;

	}
	
	

}