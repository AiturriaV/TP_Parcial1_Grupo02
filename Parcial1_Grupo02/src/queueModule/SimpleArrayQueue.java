package queueModule;

public class SimpleArrayQueue<E> implements SimpleQueue<E> {
	private E[] elements;
	private static final int DEFAULT_CAPACITY = 4;
	private int size = 0;
	

	@SuppressWarnings("unchecked")
	public SimpleArrayQueue() {
		elements = (E[]) new Object[DEFAULT_CAPACITY];
	}
	
	@SuppressWarnings("unchecked")
	public SimpleArrayQueue(int capacity) {
		elements = (E[]) new Object[capacity];
	}
	
	@Override
	public void enqueue(E element) {
		if (validateSize()) {
			resize();
		}
		elements[size] = element;
		this.size ++;


	}

	@Override
	public E dequeue() {
		E elementRemoved = elements[0];
		for (int i = 1; i < size; i++) {
			elements[i-1] = elements[i];
		}
		elements[size-1] = null;
		this.size --;
		
		return elementRemoved;
	}

	@Override
	public E peek() {
		return elements[0];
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
		if(size == 0) return true;
		else return false;
	}
	
	public boolean validateSize() {
		int tam = size();
		if (tam == elements.length) return true;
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