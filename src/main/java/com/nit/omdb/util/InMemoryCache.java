package com.nit.omdb.util;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A generic Thread-Safe In-Memory Cache.
 * Implements:
 * 1. Max Size (Least Recently Used eviction policy via LinkedHashMap logic).
 * 2. Time-to-live (Expiry).
 * * @param <K> Key type
 * @param <V> Value type
 */
public class InMemoryCache<K, V> {

    private final long timeToLiveMillis;
    private final int maxItems;
    
    // LinkedHashMap is used to track insertion order for LRU (Least Recently Used) logic
    // We synchronize it to make it thread-safe.
    private final Map<K, CacheObject> cacheMap;

    /**
     * Constructor
     * @param timeToLiveSeconds How long an item stays valid.
     * @param maxItems Maximum number of items before old ones are evicted.
     */
    public InMemoryCache(long timeToLiveSeconds, final int maxItems) {
        this.timeToLiveMillis = timeToLiveSeconds * 1000;
        this.maxItems = maxItems;
        
        // Setup LRU Map. 
        // capacity, loadFactor, accessOrder (true = access order, false = insertion order)
        this.cacheMap = new LinkedHashMap<K, CacheObject>(maxItems + 1, .75F, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, CacheObject> eldest) {
                // EVICTION POLICY: Remove oldest if size exceeds maxItems
                return size() > maxItems;
            }
        };
    }

    public void put(K key, V value) {
        synchronized (cacheMap) {
            cacheMap.put(key, new CacheObject(value));
        }
    }

    public V get(K key) {
        synchronized (cacheMap) {
            CacheObject c = cacheMap.get(key);
            if (c == null) return null;

            // CHECK EXPIRY
            if (System.currentTimeMillis() > (c.lastAccessed + timeToLiveMillis)) {
                cacheMap.remove(key); // Expired, remove it
                return null;
            }
            
            // Update access time logic is handled by LinkedHashMap accessOrder=true automatically re-ordering,
            // but for expiry, we stick to creation time or last update time.
            return c.value;
        }
    }
    
    // Wrapper class to store the value and the time it was created/accessed
    private class CacheObject {
        public long lastAccessed = System.currentTimeMillis();
        public V value;

        protected CacheObject(V value) {
            this.value = value;
        }
    }
}