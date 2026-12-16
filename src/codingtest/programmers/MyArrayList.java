package codingtest.programmers;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyArrayList<E> implements MyList<E> {

    private E[] arr;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public MyArrayList(int initialCapacity) {
        arr = (E[]) new Object[initialCapacity];
        size = 0;
    }

    public MyArrayList() {
        this(INITIAL_CAPACITY);


    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int indexOf(E element) {
        if (element == null) {
            for (int i = 0; i < size; i++) {
                if (arr[i] == null) {
                    return i;
                }
            }
            return -1; // early return
        }

        for (int i = 0 ; i < size; i++) {
            if (arr[i].equals(element))
                return i;
        }
        return -1;
    }

    @Override
    public boolean contains(E element) {
        return indexOf(element) != -1;
    }

    @Override
    public void add(int index, E element) {
        // 삭제, 조회, 수정: 0 ~ size - 1
        // 삽입: 0 ~ size
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        // size == capacity: 현재 배열이 포화상태
        // -> resize
        if (size == arr.length) {
            resize(arr.length * 2);
        }
        // 현재 index ~ size - 1
        // index + 1 ~ size
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCapacity) {
        E[] newArr = (E[]) new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }

    @Override
    public boolean add(E element) {
        add(size, element);
        return true;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        E temp = arr[index];
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        // size - 1 : 비어있는 자리
//        arr[size - 1] = null;
//        size--;

        arr[--size] = null;

        return temp;
    }

    @Override
    public boolean remove(E element) {
        int index = indexOf(element);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        return arr[index];
    }

    @Override
    public E set(int index, E newElement) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        E temp = arr[index];
        arr[index] = newElement;
        return temp;
    }

    @Override
    public void clear() {
        size = 0;
        resize(INITIAL_CAPACITY);
    }

    // inner class : 외부 클래스의 멤버 변수, 메서드, 타입 매개변수 접근 및 사용가능
    //
    private class ArrayListIterator implements Iterator<E> {
        private int curr = 0;
        private boolean okToRemove = false;

        @Override
        public boolean hasNext() {
            return curr < size;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            okToRemove = true;

            return arr[curr++];
        }

        @Override
        public void remove() {
            if (!okToRemove) {
                throw new IllegalStateException("unable to delete.");
            }
//            MyArrayList.this.remove(curr - 1);
//            curr--;
            MyArrayList.this.remove(--curr);
            okToRemove = false;
        }
    }

    @Override
    public Iterator<E> iterator() {
        return new ArrayListIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ArrayList [");
        for (E element : this) {
            sb.append(element).append(' ');
        }
        sb.append(']');
        return sb.toString();
    }

    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
        System.out.println(list);
        for (int i = 0; i < 5; i++) {
            list.remove(0);
        }
        System.out.println(list);
    }
}
