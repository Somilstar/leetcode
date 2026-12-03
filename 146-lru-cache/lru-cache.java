import java.util.HashMap;
import java.util.Map;

class LRUCache {

    // Doubly Linked List Node
    class Node {
        int key;
        int value;
        Node prev;
        Node next;
        
        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        
        // Initialize dummy head and tail
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        
        // Connect head and tail
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }
        
        Node node = cache.get(key);
        // Move the accessed node to the front (most recently used)
        remove(node);
        insert(node);
        
        return node.value;
    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            // Update existing node and move to front
            Node node = cache.get(key);
            node.value = value;
            remove(node);
            insert(node);
        } else {
            // Create new node and insert at front
            Node newNode = new Node(key, value);
            cache.put(key, newNode);
            insert(newNode);
            
            // Check capacity and evict if necessary
            if (cache.size() > capacity) {
                // The LRU node is the one right before the dummy tail
                Node lruNode = tail.prev;
                cache.remove(lruNode.key);
                remove(lruNode);
            }
        }
    }
    
    // --- Helper Methods for Doubly Linked List ---
    
    // Removes a node from its current position
    private void remove(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;
        
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }
    
    // Inserts a node right after the dummy head (most recently used position)
    private void insert(Node node) {
        Node nextNode = head.next;
        
        head.next = node;
        node.prev = head;
        
        node.next = nextNode;
        nextNode.prev = node;
    }
}