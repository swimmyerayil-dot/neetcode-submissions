class LRUCache {
    Node head;
    Node tail;
    int capacity;
    Map<Integer,Node> map;
    static class Node{
        int key;
        int val;
        Node next;
        Node prev;
        Node(int key, int val ) {
            this.key = key;
            this.val = val;
         }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(0,0);
        tail =new Node(0,0);
        head.next = tail;
        tail.prev= head;
        map = new HashMap<>();
    }
    
    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.val;
    }

    public void moveToHead(Node node) {
        removeNode(node);
        addToHead(node);
    }
    public void addToHead(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next=node;
        node.prev=head;
    }

    public void removeNode (Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void removeLRUElement() {
        Node node = tail.prev;
        map.remove(node.key);
        node.prev.next =tail;
        tail.prev = node.prev;

    }

    
    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            moveToHead(node);
            node.val=value;
            map.put(key,node);
            return;
        }
        if (map.size() >= capacity) {
            removeLRUElement();
        }
        node = new Node(key,value);
        map.put(key,node);
        addToHead(node);
    }
}
