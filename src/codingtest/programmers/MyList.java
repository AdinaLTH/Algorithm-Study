package codingtest.programmers;

public interface MyList<E> extends MyCollection<E> {

    E get(int index);

    E set(int index, E newElement);

    void add(int index, E element);

    E remove(int index);

    int indexOf(E element);
}
