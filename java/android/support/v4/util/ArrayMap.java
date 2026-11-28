package android.support.v4.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {
    MapCollections mCollections;

    public ArrayMap() {
    }

    public ArrayMap(int capacity) {
        super(capacity);
    }

    public ArrayMap(SimpleArrayMap map) {
        super(map);
    }

    class 1 extends MapCollections<K, V> {
        1() {
        }

        @Override
        protected int colGetSize() {
            return ArrayMap.this.mSize;
        }

        @Override
        protected Object colGetEntry(int index, int offset) {
            return ArrayMap.this.mArray[(index << 1) + offset];
        }

        @Override
        protected int colIndexOfKey(Object key) {
            return ArrayMap.this.indexOfKey(key);
        }

        @Override
        protected int colIndexOfValue(Object value) {
            return ArrayMap.this.indexOfValue(value);
        }

        @Override
        protected Map colGetMap() {
            return ArrayMap.this;
        }

        @Override
        protected void colPut(Object obj, Object obj2) {
            ArrayMap.this.put(obj, obj2);
        }

        @Override
        protected Object colSetValue(int index, Object obj) {
            return ArrayMap.this.setValueAt(index, obj);
        }

        @Override
        protected void colRemoveAt(int index) {
            ArrayMap.this.removeAt(index);
        }

        @Override
        protected void colClear() {
            ArrayMap.this.clear();
        }
    }

    private MapCollections getCollection() {
        if (this.mCollections == null) {
            this.mCollections = new 1();
        }
        return this.mCollections;
    }

    public boolean containsAll(Collection collection) {
        return MapCollections.containsAllHelper(this, collection);
    }

    @Override
    public void putAll(Map map) {
        ensureCapacity(this.mSize + map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean removeAll(Collection collection) {
        return MapCollections.removeAllHelper(this, collection);
    }

    public boolean retainAll(Collection collection) {
        return MapCollections.retainAllHelper(this, collection);
    }

    @Override
    public Set entrySet() {
        return getCollection().getEntrySet();
    }

    @Override
    public Set keySet() {
        return getCollection().getKeySet();
    }

    @Override
    public Collection values() {
        return getCollection().getValues();
    }
}
