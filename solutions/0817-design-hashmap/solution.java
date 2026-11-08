
class MyHashMap {

    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;
    private int SIZE = 1000;

    public MyHashMap() {
        buckets = new Node[SIZE];
    }

    // Insert or update key-value pair
    public void put(int key, int value) {

        int index = key % SIZE;

        Node current = buckets[index];

        while (current != null) {

            if (current.key == key) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        Node newNode = new Node(key, value);

        newNode.next = buckets[index];

        buckets[index] = newNode;
    }

    // Get value using key
    public int get(int key) {

        int index = key % SIZE;

        Node current = buckets[index];

        while (current != null) {

            if (current.key == key) {
                return current.value;
            }

            current = current.next;
        }

        return -1;
    }

    // Remove key-value pair
    public void remove(int key) {

        int index = key % SIZE;

        Node current = buckets[index];
        Node prev = null;

        while (current != null) {

            if (current.key == key) {

                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }

                return;
            }

            prev = current;
            current = current.next;
        }
    }
}

