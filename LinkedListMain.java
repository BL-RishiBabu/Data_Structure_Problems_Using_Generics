public class LinkedListMain {
    public static void main(String[] args) {
        LinkedList<Integer> uc1List = new LinkedList<>();
        uc1List.head = new Node<>(56);
        uc1List.head.next = new Node<>(30);
        uc1List.head.next.next = new Node<>(70);
        System.out.print("UC 1 Sequence: "); uc1List.show();

        LinkedList<Integer> uc2List = new LinkedList<>();
        addNode(uc2List, 70);
        addNode(uc2List, 30);
        addNode(uc2List, 56);
        System.out.print("UC 2 Sequence: "); uc2List.show();

        LinkedList<Integer> uc3List = new LinkedList<>();
        appendNode(uc3List, 56);
        appendNode(uc3List, 30);
        appendNode(uc3List, 70);
        System.out.print("UC 3 Sequence: "); uc3List.show();
    }

    public static <T> void addNode(LinkedList<T> list, T data) {
        Node<T> newNode = new Node<>(data);
        if (list.head != null) newNode.next = list.head;
        list.head = newNode;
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

    public static <T> void insertBetween(LinkedList<T> list, T before, T after, T data) {
        Node<T> temp = list.head;
        while (temp != null) {
            if (temp.data.equals(before) && temp.next.data.equals(after)) {
                Node<T> newNode = new Node<>(data);
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
    }

    public static <T> void pop(LinkedList<T> list) {
        if (list.head != null) {
            list.head = list.head.next;
        }
    }

    public static <T> void popLast(LinkedList<T> list) {
        if (list.head == null || list.head.next == null) {
            list.head = null;
            return;
        }
        Node<T> temp = list.head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public static <T> Node<T> search(LinkedList<T> list, T key) {
        Node<T> temp = list.head;
        while (temp != null) {
            if (temp.data.equals(key)) return temp;
            temp = temp.next;
        }
        return null;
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

    // Display the list
    public void show() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data + (temp.next != null ? " -> " : ""));
            temp = temp.next;
        }
        System.out.println();
    }
}