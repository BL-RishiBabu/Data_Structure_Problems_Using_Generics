public class LinkedListMain {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        appendNode(list, 56);
        appendNode(list, 30);
        appendNode(list, 70);

        System.out.print("Before UC 8 Insertion: ");
        list.show();

        Node<Integer> nodeToInsertAfter = search(list, 30);

        if (nodeToInsertAfter != null) {
            insertAfter(nodeToInsertAfter, 40);
        }

        System.out.print("After UC 8 Insertion: ");
        list.show();
    }

    public static <T> void insertAfter(Node<T> prevNode, T data) {
        if (prevNode == null) {
            System.out.println("Previous node cannot be null");
            return;
        }
        Node<T> newNode = new Node<>(data);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
    }

    public static <T> Node<T> search(LinkedList<T> list, T key) {
        Node<T> temp = list.head;
        while (temp != null) {
            if (temp.data.equals(key)) return temp;
            temp = temp.next;
        }
        return null;
    }

    public static <T> void appendNode(LinkedList<T> list, T data) {
        Node<T> newNode = new Node<>(data);
        if (list.head == null) {
            list.head = newNode;
            list.tail = newNode;
        } else {
            list.tail.next = newNode;
            list.tail = newNode;
        }
    }

    public static <T> int size(LinkedList<T> list) {
        int count = 0;
        Node<T> temp = list.head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}

class Node<T> {
    T data;
    Node<T> next;

    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList<T> {
    Node<T> head;
    Node<T> tail;

    public void show() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " -> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }
}