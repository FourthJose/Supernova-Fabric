package star.fourthjose.supernova.misc;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import star.fourthjose.supernova.Config;

public class Cache<K, V> {
    private final Map<K, V> cache = new ConcurrentHashMap<>(Config.MAX_CACHE_SIZE);

    public V getOrCreate(K key, Function<K, V> mappingFunction) {
        return cache.computeIfAbsent(key, mappingFunction);
    }

	public int size() {
		return cache.size();
	}

	public V get(K key) {
		return cache.get(key);
	}

    public void clear() {
        cache.clear();
    }

    public V remove(K key) {
        return cache.remove(key);
    }
}
