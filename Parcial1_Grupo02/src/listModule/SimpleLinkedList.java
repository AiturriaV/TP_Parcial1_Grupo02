package listModule;

public class SimpleLinkedList<E> implements SimpleList<E>{
	
	private Node<E> first;//El primer nodo
	private Node<E> last;//El ultimo nodo
	private int size; //Para no tener que contar siempre
	
	
	private static class Node<E>{
		E data;
		Node<E> next;
		Node<E> prev;
		
		Node(E data){
			this.data = data; // lo que quiero guardar
			this.next = null;
			this.prev = null;
		}
	}


	@Override
	public boolean add(E element) {
		Node <E> newNode = new Node<>(element); //Creacion del nodo
		if (first == null) { // No hay nada en la lista
			first = newNode;
			last = newNode;
		}
		else {
			last.next = newNode;
			newNode.prev = last;
			last = newNode;
			last.next = null;		
		}
		this.size ++;
		return true;
	}

	@Override
	public void add(int index, E element) {
		
		validateIndex(index);

	    Node<E> newNode = new Node<>(element);

	    // 2. Insertar al principio
	    if (index == 0) {
	        newNode.next = first; // Nuestro nuevo nodo va a tener como nodo siguiente el primero
	        first = newNode; // Nuestro nodo pasa a ser el nuevo primero
	    } 
	    // 3. Insertar en el medio o final
	    else {
			if (size/2> index) {
				Node<E> current = last;
				for (int i = size - 1 ;i > index; i--) {
		            current = current.prev;
		        }
				
				newNode.next = current;
				newNode.prev = current.prev;
				current.prev = newNode;
				newNode.prev.next = newNode;
				
			}
			else {
				Node<E> current = first;
				for (int i = 0; i < index - 1; i++) {
		            current = current.next;
		        }
				newNode.prev = current;
				newNode.next = current.next;
				current.next = newNode;
				current.next.prev = newNode;
			}
	 
			this.size++;
	    }
	}
		
	@Override
	public E remove(int index) {
		validateIndex(index);
		E removedData = null;
		
		if(index == 0) {
			removedData = first.data;
			first = first.next;	
		}
		
		else {
			if (size/2> index) {
				Node<E> current = last;
				for (int i = size - 1 ;i > index + 1; i--) {
		            current = current.prev;
		        }
				removedData = current.prev.data;
				current.prev = current.prev.prev;
				current.prev.next = current;
				
			}
			else {
				Node<E> current = first;
				for (int i = 0; i < index - 1; i++) {
		            current = current.next;
		        }
				removedData = current.next.data;
				current.next = current.next.next;
				current.next.prev = current;
				
			}
		}
		
		this.size --;
		return removedData;
	}

	@Override
	public boolean remove(Object object) {
		boolean flag = false;
		
		Node<E> current = first;
		
		if (current.data != null && current.data.equals(object)  ){
			first = first.next;
			this.size --;
			
		} else {
			
			while (current.next != null) 
			{
				if (current.next.data.equals(object)) 
				{
					current.next = current.next.next;
					this.size --;
					flag = true;
					break;
					
				} else {
					current = current.next;
				}
			} 	
		}
		
		return flag;
	}

	@Override
	public void clear() {
		first = null;
		last = null;
		this.size = 0;
	}

	@Override
	public boolean contains(Object object) {
		boolean flag = false;
		Node<E> current = first;
		
		while (current != null) 
		{
			if (current.data != null && current.data.equals(object)) {
				flag = true;
				break;
			}
		
			current = current.next;
		}
		
		return flag;
	}

	@Override
	public E get(int index) {
		validateIndex(index);
		E data = null;
		
		if (size/2> index) {
			Node<E> current = last;
			for (int i = size - 1 ;i > index; i--) {
	            current = current.prev;
	        }
			data = current.data;
		}
		else {
			Node<E> current = first;
			for (int i = 0; i < index; i++) {
	            current = current.next;
	        }
			data = current.data;
		}
		return data;
	}

	@Override
	public E set(int index, E element) {
		
		validateIndex(index);
		E overwrittenData = null;
		
		if (size/2> index) {
			Node<E> current = last;
			for (int i = size - 1 ;i > index; i--) {
	            current = current.prev;
	        }
			overwrittenData = current.data;
			current.data = element;
		}
		else {
			Node<E> current = first;
			for (int i = 0; i < index; i++) {
	            current = current.next;
	        }
			overwrittenData = current.data;
			current.data= element;
		}
		return overwrittenData;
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
		return false;
	}
	
	private void validateIndex(int index) {
		if(index < 0 || index > size)
			throw new IndexOutOfBoundsException("Index no puede ser menor a 0 o mayor a la cantidad de elementos");
	}
	
}