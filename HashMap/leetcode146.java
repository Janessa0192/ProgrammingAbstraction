class LRUCache {

    class Node{
        int key,value;
        Node prev,next;

        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }

    HashMap<Integer,Node> mp;
    Node head,tail;
    int capacity;

    public LRUCache(int capacity) {
        
        // node class
        // capacity
        // hashmap<integer,node>
        // remove
        // add
        this.capacity=capacity;
        mp = new HashMap<>();

        head = new Node(0,0);
        tail = new Node(0,0);

        head.next=tail;
        tail.prev=head;
    }

    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void add(Node node){
        node.next = head.next;
        head.next = node;
        node.prev = head;
        node.next.prev = node;
    }
    
    public int get(int key) {
        
        // if(mp!contains) return -1
        // else return value
        // remove
        // add

        if(!mp.containsKey(key)) return -1;

        Node node = mp.get(key);
        
        remove(node);
        add(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        
        // if contains .. update value -> remove -> add
        // if capacity full -> delete tail prev
        // new create -> add
        if(mp.containsKey(key)){
            Node node = mp.get(key);
            node.value = value;

            remove(node);
            add(node);

            return;
        }

        Node node = new Node(key,value);
        add(node);
        mp.put(key,node);

        if(mp.size()>capacity){
            Node lru = tail.prev;
            remove(lru);
            mp.remove(lru.key);
        }
        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */