package listModule;

public class SimpleArrayList<E> implements SimpleList<E> {

	private E[] elements;
	private static final int DEFAULT_CAPACITY = 4;
	private int size = 0;
	

	@SuppressWarnings("unchecked")
	public SimpleArrayList() {
		elements = (E[]) new Object[DEFAULT_CAPACITY];
	}
	
	@SuppressWarnings("unchecked")
	public SimpleArrayList(int capacity) {
		elements = (E[]) new Object[capacity];
	}

	@SuppressWarnings("unchecked")
	@Override
	public boolean add(E element) {
		
		if (validateSize()) {
			resize();
		}
		
		elements[size()] = element;
		this.size ++;
		
		return true;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void add(int index, E element) {
		
		
		if (validateSize()) {
			resize();
		}
		
		for (int i = size(); i > index; i-- ) {
			elements[i] = elements[i-1];
		}
		elements[index] = element;
		this.size ++;
	}

	@Override
	public E remove(int index) {
		validateIndex(index);
		E num = elements[index];
		
		for (int i = index; i < size-1 ; i ++) {
			elements[i] = elements[i+1];
		}
		
		elements[size-1] = null;
		this.size --;
		
		return num;
	}

	@Override
	public boolean remove(Object object) {
		boolean flag = false;
		for (int i = 0; i < size; i ++) {
			if (object == null && elements[i] == null || (object != null && object.equals(elements[i]))) {
				flag = true;
				
				for (int j = i ; j < size-1 ; j ++) {
					elements[j] = elements[j+1];
				}
				elements[size-1] = null;
				this.size --;
				break;
			}
		}
		
		return flag;
	}

	@Override
	public void clear() {
		for (int i = 0; i < size; i ++) {
			elements[i] = null;
		}
		this.size = 0;

	}

	@Override
	public boolean contains(Object object) {
		boolean flag = false;
		for (int i = 0; i < size; i ++ ) {
			if (elements[i] != null && elements[i].equals(object)) {
				flag = true;
				break;
			}
		}
		return flag;
	}

	@Override
	public E get(int index) {
		validateIndex(index);
		return elements[index];
	}

	@Override
	public E set(int index, E element) {
		E currentElement = get(index);
		elements[index] = element;
		return currentElement;
		
	}

	@Override
	public int size() {
		return size;
	}
	
	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public boolean validateSize() {
		if (size()== elements.length) return true;
		else return false;
	}
	
	public void resize() {
		E[] newElements = (E[]) new Object[elements.length * 2];
		
		for (int i = 0; i<elements.length; i++) {
			newElements[i] = elements[i];
		}
		elements = newElements;

	}
	
	private void validateIndex(int index) {
		if(index < 0 || index > size)
			throw new IndexOutOfBoundsException("Index no puede ser menor a 0 o mayor a la cantidad de elementos");
	}
	
}