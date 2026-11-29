class LRUCache {
    static class Node{
        final int key;
        int value;
        Node prev;
        Node next;
        public Node(int key,int val){
            this.key = key;
            this.value = val;
        }
    }

    final Map<Integer,Node> mp = new HashMap<>();
    final int capacity;
    final Node head = new Node(0,0);
    final Node tail = new Node(0,0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node curr = mp.get(key);
        if(curr == null){
            return -1;
        }
        moveToStart(curr);
        return curr.value;
    }
    
    public void put(int key, int value) {
        Node curr = mp.get(key);
        if(curr!=null){
            curr.value = value;
            moveToStart(curr);
            return;
        }
        curr = new Node(key,value);
        mp.put(key,curr);
        addToStart(curr);
        if(mp.size()>capacity){
            Node leastRecent = tail.prev;
            removeNode(leastRecent);
            mp.remove(leastRecent.key);
        }
    }

    public void moveToStart(Node curr){
        removeNode(curr);
        addToStart(curr);
    }

    public void addToStart(Node curr){
        Node oldFirst = head.next;
        head.next = curr;
        curr.next = oldFirst;
        oldFirst.prev = curr;
        curr.prev = head;
    }

    public void removeNode(Node curr){
        Node nextNode = curr.next;
        curr.prev.next = nextNode;
        nextNode.prev = curr.prev;
    }
}
