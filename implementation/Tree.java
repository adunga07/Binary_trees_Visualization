package trees.implementation;

public interface Tree<E> extends Iterable<E> {
    public boolean insert(E e);
    public boolean delete(E e);
	int getSize();
	boolean isEmpty();
    
}
