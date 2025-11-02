package homework1;

import java.util.Collection;

public class MyArrayList<E> {

    private static final int DEFAULT_CAPACITY = 10;
    private final Object[] elementData;
    private static final Object[] EMPTY_ELEMENT_DATA = {};

    private int modCount = 0;

    public MyArrayList(int initialCapacity) {
        if (initialCapacity > 0) {
            this.elementData = new Object[initialCapacity];
        } else if (initialCapacity == 0) {
            this.elementData = EMPTY_ELEMENT_DATA;
        } else {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
    }

    public MyArrayList() {
        this.elementData = new Object[DEFAULT_CAPACITY];
    }

    /**
     * Добавляет указанный элемент в конец этого списка.
     *
     * @param element элемент, который будет добавлен к этому списку
     */
    public void add(E element) {
        elementData[modCount] = element;
        modCount++;
    }

    /**
     * Возвращает элемент в указанной позиции в этом списке.
     *
     * @param index индекс возвращаемого элемента
     */
    public E get(int index) {
        checkIndex(index);
        return (E) elementData[index];
    }

    /**
     * Удаляет элемент в указанной позиции в этом списке.
     * Сдвигает все последующие элементы влево (вычитает единицу из их индексов).
     *
     * @param index индекс элемента, подлежащего удалению
     */
    public void remove(int index) {
        checkIndex(index);
        for (int i = index; i < modCount; i++) {
            elementData[i] = elementData[i + 1];
        }
        modCount--;
    }

    /**
     * Добавляет все элементы из указанной коллекции в конец
     * этого списка в том порядке, в котором они возвращаются
     * итератором указанной коллекции.
     *
     * @param c коллекция, содержащая элементы, которые будут добавлены в этот список
     */
    public void addAll(Collection<? extends E> c) {
        for (E elem : c) {
            elementData[modCount] = elem;
            modCount++;
        }
    }

    @Override
    public String toString() {
        if (modCount == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < modCount; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(elementData[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Проверяет, находится ли значение {@code index} в пределах диапазона от
     * {@code 0} (включительно) до {@code modCount} (не включительно).
     * @param index индекс
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= modCount) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + modCount);
        }
    }

}
