package android.support.v7.util;

import android.util.SparseArray;
import java.lang.reflect.Array;

class TileList<T> {
    Tile mLastAccessedTile;
    final int mTileSize;
    private final SparseArray mTiles = new SparseArray(10);

    public TileList(int tileSize) {
        this.mTileSize = tileSize;
    }

    public Object getItemAt(int pos) {
        if (this.mLastAccessedTile == null || !this.mLastAccessedTile.containsPosition(pos)) {
            int startPosition = pos - (pos % this.mTileSize);
            int index = this.mTiles.indexOfKey(startPosition);
            if (index < 0) {
                return null;
            }
            this.mLastAccessedTile = (Tile) this.mTiles.valueAt(index);
        }
        return this.mLastAccessedTile.getByPosition(pos);
    }

    public int size() {
        return this.mTiles.size();
    }

    public void clear() {
        this.mTiles.clear();
    }

    public Tile getAtIndex(int index) {
        return (Tile) this.mTiles.valueAt(index);
    }

    public Tile addOrReplace(Tile tile) {
        int index = this.mTiles.indexOfKey(tile.mStartPosition);
        if (index < 0) {
            this.mTiles.put(tile.mStartPosition, tile);
            return null;
        }
        Tile<T> oldTile = (Tile) this.mTiles.valueAt(index);
        this.mTiles.setValueAt(index, tile);
        if (this.mLastAccessedTile == oldTile) {
            this.mLastAccessedTile = tile;
            return oldTile;
        }
        return oldTile;
    }

    public Tile removeAtPos(int startPosition) {
        Tile<T> tile = (Tile) this.mTiles.get(startPosition);
        if (this.mLastAccessedTile == tile) {
            this.mLastAccessedTile = null;
        }
        this.mTiles.delete(startPosition);
        return tile;
    }

    public static class Tile<T> {
        public int mItemCount;
        public final Object[] mItems;
        Tile mNext;
        public int mStartPosition;

        public Tile(Class cls, int size) {
            this.mItems = (Object[]) Array.newInstance((Class<?>) cls, size);
        }

        boolean containsPosition(int pos) {
            return this.mStartPosition <= pos && pos < this.mStartPosition + this.mItemCount;
        }

        Object getByPosition(int pos) {
            return this.mItems[pos - this.mStartPosition];
        }
    }
}
