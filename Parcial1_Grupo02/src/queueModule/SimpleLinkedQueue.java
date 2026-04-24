package queueModule;

public class SimpleLinkedQueue<E> implements SimpleQueue<E> {
	
	private int size = 0;
	private Node<E> first;//El primer nodo
	private Node<E> last;//El ultimo nodo

	
	private static class Node<E>{
		E data;
		Node<E> next;
		Node<E> prev;
		
		Node(E element){
			this.data = element; // lo que quiero guardar
			this.next = null;
			this.prev = null;
		}
	}
	
	@Override
	public void enqueue(E element) {
		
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
	}

	@Override
	public E dequeue() {
		E elementRemoved = first.data;
		if(size > 1) {
			first = first.next;
			first.prev = null;
			this.size --;
		}
		else {
			first = null;
			last = null;
			this.size --;
		}
		
		return elementRemoved;
	}

	@Override
	public E peek() {
		return first.data;
	}

	@Override
	public void clear() {
		first = null;
		last = null;
		this.size = 0;
	}

	@Override
	public int size() {
		return this.size;
	}

	@Override
	public boolean isEmpty() {
		if(this.size == 0) return true;
		else return false;
	}
	
}