package codingtest.programmers;

public interface MyCollection<E> extends Iterable<E> {

    int size();

    void clear();

    boolean contains(E element);

    boolean add(E element);

    boolean remove(E element);
}
