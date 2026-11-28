class LRUCache {
    Map<Integer, Integer> map = new HashMap();
    PriorityQueue<LRUPair> pq = new PriorityQueue();
    final int cap;
    public LRUCache(int capacity) {
        cap = capacity;
    }

    public int get(int key) {
        return map.containsKey(key) ? map.get(key) : -1;
    }

    public void put(int key, int value) {
        map.put(key, value);
        pq.add(new LRUPair(key, System.currentTimeMillis()));
        if (pq.size() > cap) {
            LRUPair lru = pq.remove();
            map.remove(lru.key);
        }
    }

    class LRUPair implements Comparable<LRUPair> {
        int key;
        long time;
        LRUPair(int k, long t) {
            key = k;
            time = t;
        }
        public int compareTo(LRUPair o) {
            return Long.compare(this.time, o.time);
        }
    }
}
