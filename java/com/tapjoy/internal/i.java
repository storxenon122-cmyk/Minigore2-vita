package com.tapjoy.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;

public final class i extends ay implements bc, Closeable {
    private SQLiteDatabase a;
    private final bi b;
    private int c;

    public i(File file, bi biVar) {
        this.a = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        this.b = biVar;
        if (this.a.getVersion() != 1) {
            this.a.beginTransaction();
            try {
                this.a.execSQL("CREATE TABLE IF NOT EXISTS List(value BLOB)");
                this.a.setVersion(1);
                this.a.setTransactionSuccessful();
                this.a.endTransaction();
            } catch (Throwable th) {
                this.a.endTransaction();
                throw th;
            }
        }
        this.c = a();
    }

    protected final void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override
    public final void close() {
        if (this.a != null) {
            this.a.close();
            this.a = null;
        }
    }

    private int a() {
        Cursor cursorRawQuery = null;
        int i = 0;
        try {
            cursorRawQuery = this.a.rawQuery("SELECT COUNT(1) FROM List", null);
            if (cursorRawQuery.moveToNext()) {
                i = cursorRawQuery.getInt(0);
            }
            return i;
        } finally {
            a(cursorRawQuery);
        }
    }

    @Override
    public final int size() {
        return this.c;
    }

    @Override
    public final void clear() {
        this.a.delete("List", "1", null);
        this.c = 0;
    }

    @Override
    public final boolean offer(Object obj) {
        cs.a(obj);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                this.b.a(byteArrayOutputStream, obj);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dc.a(byteArrayOutputStream);
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", byteArray);
                if (this.a.insert("List", null, contentValues) == -1) {
                    return false;
                }
                this.c++;
                return true;
            } catch (IOException e) {
                throw new IllegalArgumentException(e);
            }
        } catch (Throwable th) {
            dc.a(byteArrayOutputStream);
            throw th;
        }
    }

    @Override
    public final Object poll() throws Throwable {
        if (this.c <= 0) {
            return null;
        }
        Object objPeek = peek();
        b(1);
        return objPeek;
    }

    @Override
    public final Object peek() {
        if (this.c > 0) {
            return a(0);
        }
        return null;
    }

    @Override
    public final Object a(int i) {
        Cursor cursorRawQuery = null;
        if (i < 0 || i >= this.c) {
            throw new IndexOutOfBoundsException();
        }
        try {
            cursorRawQuery = this.a.rawQuery("SELECT value FROM List ORDER BY rowid LIMIT " + i + ",1", null);
            if (cursorRawQuery.moveToNext()) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(cursorRawQuery.getBlob(0));
                try {
                    try {
                        Object objB = this.b.b(byteArrayInputStream);
                        dc.a(byteArrayInputStream);
                        a(cursorRawQuery);
                        return objB;
                    } catch (IOException e) {
                        throw new IllegalStateException(e);
                    }
                } catch (Throwable th) {
                    dc.a(byteArrayInputStream);
                    throw th;
                }
            }
            throw new NoSuchElementException();
        } catch (Throwable th2) {
            a(cursorRawQuery);
            throw th2;
        }
    }

    @Override
    public final void b(int i) throws Throwable {
        Cursor cursor = null;
        if (i <= 0 || i > this.c) {
            throw new IndexOutOfBoundsException();
        }
        if (i == this.c) {
            clear();
            return;
        }
        try {
            Cursor cursorRawQuery = this.a.rawQuery("SELECT rowid FROM List ORDER BY rowid LIMIT " + (i - 1) + ",1", null);
            try {
                if (cursorRawQuery.moveToNext()) {
                    long j = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    int iDelete = this.a.delete("List", "rowid <= " + j, null);
                    this.c -= iDelete;
                    if (iDelete != i) {
                        throw new IllegalStateException("Try to delete " + i + ", but deleted " + iDelete);
                    }
                    a((Cursor) null);
                    return;
                }
                throw new IllegalStateException();
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        a(cursor);
        throw th;
    }

    private static Cursor a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
            return null;
        }
        return null;
    }
}
