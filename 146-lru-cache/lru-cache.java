class LRUCache {
    class Node { 
        int key;
        int val; 
        Node prev;
        Node next; 
        
        Node(int k, int v) { 
            key = k; 
            val = v; 
        }
    }

    private Map<Integer, Node> map = new HashMap<>();
    private Node head = new Node(0, 0), tail = new Node(0, 0);  // dummies
    private int cap;

    LRUCache(int capacity) {
        cap = capacity;
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node n) {          // unlink n from the list
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void addFront(Node n) {        // insert n right after head
        n.next = head.next;
        n.prev = head;
        head.next.prev = n;
        head.next = n;
    }

    public int get(int key) {
        if (!map.containsKey(key)){
            return -1;
        }
        Node n = map.get(key);
        remove(n);
        addFront(n);                      //since it was just moved add to the front. 
        return n.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {        // update existing: remove old position
            remove(map.get(key));
        }
        Node n = new Node(key, value);
        addFront(n);
        map.put(key, n);
        if (map.size() > cap) {            // over capacity: evict from the back
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */