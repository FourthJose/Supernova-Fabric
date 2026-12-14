package star.fourthjose.supernova.misc;

import java.util.concurrent.ExecutionException;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import com.google.common.cache.CacheBuilder;

import star.fourthjose.supernova.Config;

public class Cache<K, V> {
    private final com.google.common.cache.Cache<K, V> cache = CacheBuilder.newBuilder()
            .maximumSize(Config.MAX_CACHE_SIZE)
            .build();

    public V getOrCreate(K key, Function<K, V> mappingFunction) {
        try {
            return cache.get(key, () -> mappingFunction.apply(key));
        } catch (ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    public long size() {
        return cache.size();
    }

    public @Nullable V get(K key) {
        return cache.getIfPresent(key);
    }

    public void clear() {
        cache.invalidateAll();
    }

    public void remove(K key) {
        cache.invalidate(key);
    }
}