package homework1;

class MyHashSet<E> {

    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Entry<E>[] buckets;
    private int size;

    public MyHashSet() {
        buckets = new Entry[INITIAL_CAPACITY];
        size = 0;
    }

    public MyHashSet(int capacity) {
        buckets = new Entry[capacity];
        size = 0;
    }

    private static class Entry<E>
    {
        E value;
        Entry<E> next;

        Entry(E value) {
            this.value = value;
        }
    }

    /**
     * Добавляет указанный элемент в этот набор, если он еще не присутствует.
     * @param element элемент, который будет добавлен в этот набор
     */
    public boolean add(E element) {
        if (contains(element)) return false;

        int index = hash(element.hashCode());
        Entry<E> newEntry = new Entry<>(element);

        newEntry.next = buckets[index];
        buckets[index] = newEntry;
        size++;

        if (size > LOAD_FACTOR * buckets.length)
            rehash();
        return true;
    }

    /**
     * Удаляет указанный элемент из этого набора, если он присутствует.
     * @param element объект, подлежащий удалению из этого набора, если таковой имеется
     */
    public boolean remove(E element) {
        int index = hash(element.hashCode());
        Entry<E> head = buckets[index];
        Entry<E> prev = null;

        while (head != null) {
            if (head.value == element) {
                if (prev == null) {
                    buckets[index] = head.next;
                } else {
                    prev.next = head.next;
                }
                size--;
                return true;
            }
            prev = head;
            head = head.next;
        }
        return false;
    }

    /**
     * Возвращает {@code true}, если этот набор содержит указанный элемент.
     *
     * @param element элемент, наличие которого в этом наборе подлежит проверке
     * @return {@code true}, если этот набор содержит указанный элемент
     */
    public boolean contains(E element) {
        int index = hash(element.hashCode());
        Entry<E> head = buckets[index];

        while (head != null) {
            if (head.value == element)
                return true;
            head = head.next;
        }
        return false;
    }

    private int hash(int hashCode) {
        int index = hashCode;
        if (index < 0) { index = -index; }
        return index % buckets.length;
    }

    private void rehash() {
        Entry<E>[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        size = 0;

        for (Entry<E> head: oldBuckets) {
            while (head != null) {
                add(head.value);
                head = head.next;
            }
        }
    }

    @Override
    public String toString() {
        Entry<E> currentEntry;
        StringBuilder sb = new StringBuilder();
        boolean firstEntry = true;

        sb.append("[");
        for (Entry<E> bucket : buckets) {
            currentEntry = bucket;

            while (currentEntry != null) {
                if (!firstEntry) { sb.append(", "); }
                sb.append(currentEntry.value.toString());
                firstEntry = false;
                currentEntry = currentEntry.next;
            }

        }
        sb.append("]");

        return sb.toString();
    }

    public static void main(String[] args) {
        MyHashSet<String> myHashSet = new MyHashSet<>();
        myHashSet.add("a");
        myHashSet.add("b");
        myHashSet.remove("a");
        System.out.println(myHashSet);
    }

}
