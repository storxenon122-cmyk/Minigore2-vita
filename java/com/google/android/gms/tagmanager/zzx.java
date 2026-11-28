package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.tagmanager.DataLayer;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

class zzx implements DataLayer.zzc {
    private static final String zzbFL = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", "ID", "key", "value", "expires");
    private final Context mContext;
    private final Executor zzbFM;
    private zza zzbFN;
    private int zzbFO;
    private com.google.android.gms.common.util.zze zzuP;

    class 1 implements Runnable {
        final List zzbFP;
        final long zzbFQ;

        1(List list, long j) {
            this.zzbFP = list;
            this.zzbFQ = j;
        }

        @Override
        public void run() {
            zzx.zza(zzx.this, this.zzbFP, this.zzbFQ);
        }
    }

    class 2 implements Runnable {
        final DataLayer.zzc.zza zzbFS;

        2(DataLayer.zzc.zza zzaVar) {
            this.zzbFS = zzaVar;
        }

        @Override
        public void run() {
            this.zzbFS.zzM(zzx.zza(zzx.this));
        }
    }

    class 3 implements Runnable {
        final String zzbFT;

        3(String str) {
            this.zzbFT = str;
        }

        @Override
        public void run() {
            zzx.zza(zzx.this, this.zzbFT);
        }
    }

    class zza extends SQLiteOpenHelper {
        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        private boolean zza(String str, SQLiteDatabase sQLiteDatabase) throws Throwable {
            Cursor cursor;
            Cursor cursorQuery;
            Cursor cursor2 = null;
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
            } catch (SQLiteException e) {
                cursor = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                if (cursorQuery == null) {
                    return zMoveToFirst;
                }
                cursorQuery.close();
                return zMoveToFirst;
            } catch (SQLiteException e2) {
                cursor = cursorQuery;
                try {
                    String strValueOf = String.valueOf(str);
                    zzbo.zzbh(strValueOf.length() != 0 ? "Error querying for table ".concat(strValueOf) : new String("Error querying for table "));
                    if (cursor != null) {
                        cursor.close();
                    }
                    return false;
                } catch (Throwable th2) {
                    cursor2 = cursor;
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        }

        private void zzc(SQLiteDatabase sQLiteDatabase) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM datalayer WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : cursorRawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                cursorRawQuery.close();
                if (!hashSet.remove("key") || !hashSet.remove("value") || !hashSet.remove("ID") || !hashSet.remove("expires")) {
                    throw new SQLiteException("Database column missing");
                }
                if (!hashSet.isEmpty()) {
                    throw new SQLiteException("Database has extra columns");
                }
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }

        @Override
        public SQLiteDatabase getWritableDatabase() {
            SQLiteDatabase writableDatabase = null;
            try {
                writableDatabase = super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzx.zzb(zzx.this).getDatabasePath("google_tagmanager.db").delete();
            }
            return writableDatabase == null ? super.getWritableDatabase() : writableDatabase;
        }

        @Override
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzan.zzca(sQLiteDatabase.getPath());
        }

        @Override
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (Build.VERSION.SDK_INT < 15) {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=memory", null);
                try {
                    cursorRawQuery.moveToFirst();
                    cursorRawQuery.close();
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            if (zza("datalayer", sQLiteDatabase)) {
                zzc(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzx.zzQE());
            }
        }

        @Override
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    private static class zzb {
        final String zzAX;
        final byte[] zzbFU;

        zzb(String str, byte[] bArr) {
            this.zzAX = str;
            this.zzbFU = bArr;
        }

        public String toString() {
            String str = this.zzAX;
            return new StringBuilder(String.valueOf(str).length() + 54).append("KeyAndSerialized: key = ").append(str).append(" serialized hash = ").append(Arrays.hashCode(this.zzbFU)).toString();
        }
    }

    public zzx(Context context) {
        this(context, com.google.android.gms.common.util.zzi.zzzc(), "google_tagmanager.db", 2000, Executors.newSingleThreadExecutor());
    }

    zzx(Context context, com.google.android.gms.common.util.zze zzeVar, String str, int i, Executor executor) {
        this.mContext = context;
        this.zzuP = zzeVar;
        this.zzbFO = i;
        this.zzbFM = executor;
        this.zzbFN = new zza(this.mContext, str);
    }

    private byte[] zzJ(Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        Throwable th;
        byte[] byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        } catch (IOException e) {
            objectOutputStream = null;
        } catch (Throwable th2) {
            objectOutputStream = null;
            th = th2;
        }
        try {
            objectOutputStream.writeObject(obj);
            byteArray = byteArrayOutputStream.toByteArray();
            try {
                objectOutputStream.close();
                byteArrayOutputStream.close();
            } catch (IOException e2) {
            }
        } catch (IOException e3) {
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e4) {
                }
            }
            byteArrayOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e5) {
                    throw th;
                }
            }
            byteArrayOutputStream.close();
            throw th;
        }
        return byteArray;
    }

    private Object zzL(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th;
        Object object = null;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
        } catch (IOException e) {
            objectInputStream = null;
        } catch (ClassNotFoundException e2) {
            objectInputStream = null;
        } catch (Throwable th2) {
            objectInputStream = null;
            th = th2;
        }
        try {
            object = objectInputStream.readObject();
            try {
                objectInputStream.close();
                byteArrayInputStream.close();
            } catch (IOException e3) {
            }
        } catch (IOException e4) {
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException e5) {
                }
            }
            byteArrayInputStream.close();
        } catch (ClassNotFoundException e6) {
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException e7) {
                }
            }
            byteArrayInputStream.close();
        } catch (Throwable th3) {
            th = th3;
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException e8) {
                    throw th;
                }
            }
            byteArrayInputStream.close();
            throw th;
        }
        return object;
    }

    private List zzN(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb zzbVar = (zzb) it.next();
            arrayList.add(new DataLayer.zza(zzbVar.zzAX, zzL(zzbVar.zzbFU)));
        }
        return arrayList;
    }

    private List zzO(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DataLayer.zza zzaVar = (DataLayer.zza) it.next();
            arrayList.add(new zzb(zzaVar.zzAX, zzJ(zzaVar.mValue)));
        }
        return arrayList;
    }

    private List zzQA() {
        try {
            zzaz(this.zzuP.currentTimeMillis());
            return zzN(zzQB());
        } finally {
            zzQD();
        }
    }

    private List zzQB() {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for loadSerialized.");
        ArrayList arrayList = new ArrayList();
        if (sQLiteDatabaseZzhe == null) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabaseZzhe.query("datalayer", new String[]{"key", "value"}, null, null, null, null, "ID", null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(new zzb(cursorQuery.getString(0), cursorQuery.getBlob(1)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    private int zzQC() {
        Cursor cursorRawQuery = null;
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for getNumStoredEntries.");
        try {
            if (sQLiteDatabaseZzhe != null) {
                try {
                    cursorRawQuery = sQLiteDatabaseZzhe.rawQuery("SELECT COUNT(*) from datalayer", null);
                    i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                } catch (SQLiteException e) {
                    zzbo.zzbh("Error getting numStoredEntries");
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    private void zzQD() {
        try {
            this.zzbFN.close();
        } catch (SQLiteException e) {
        }
    }

    static String zzQE() {
        return zzbFL;
    }

    static List zza(zzx zzxVar) {
        return zzxVar.zzQA();
    }

    static void zza(zzx zzxVar, String str) {
        zzxVar.zzhd(str);
    }

    static void zza(zzx zzxVar, List list, long j) {
        zzxVar.zzb(list, j);
    }

    private void zzaz(long j) {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for deleteOlderThan.");
        if (sQLiteDatabaseZzhe == null) {
            return;
        }
        try {
            zzbo.v(new StringBuilder(33).append("Deleted ").append(sQLiteDatabaseZzhe.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)})).append(" expired items").toString());
        } catch (SQLiteException e) {
            zzbo.zzbh("Error deleting old entries.");
        }
    }

    static Context zzb(zzx zzxVar) {
        return zzxVar.mContext;
    }

    private synchronized void zzb(List list, long j) {
        try {
            long jCurrentTimeMillis = this.zzuP.currentTimeMillis();
            zzaz(jCurrentTimeMillis);
            zznA(list.size());
            zzc(list, jCurrentTimeMillis + j);
            zzQD();
        } catch (Throwable th) {
            zzQD();
            throw th;
        }
    }

    private void zzc(List list, long j) {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for writeEntryToDatabase.");
        if (sQLiteDatabaseZzhe == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb zzbVar = (zzb) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("expires", Long.valueOf(j));
            contentValues.put("key", zzbVar.zzAX);
            contentValues.put("value", zzbVar.zzbFU);
            sQLiteDatabaseZzhe.insert("datalayer", null, contentValues);
        }
    }

    private void zzg(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseZzhe;
        if (strArr == null || strArr.length == 0 || (sQLiteDatabaseZzhe = zzhe("Error opening database for deleteEntries.")) == null) {
            return;
        }
        try {
            sQLiteDatabaseZzhe.delete("datalayer", String.format("%s in (%s)", "ID", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
        } catch (SQLiteException e) {
            String strValueOf = String.valueOf(Arrays.toString(strArr));
            zzbo.zzbh(strValueOf.length() != 0 ? "Error deleting entries ".concat(strValueOf) : new String("Error deleting entries "));
        }
    }

    private void zzhd(String str) {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for clearKeysWithPrefix.");
        if (sQLiteDatabaseZzhe == null) {
            return;
        }
        try {
            zzbo.v(new StringBuilder(25).append("Cleared ").append(sQLiteDatabaseZzhe.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")})).append(" items").toString());
        } catch (SQLiteException e) {
            String strValueOf = String.valueOf(e);
            zzbo.zzbh(new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(strValueOf).length()).append("Error deleting entries with key prefix: ").append(str).append(" (").append(strValueOf).append(").").toString());
        } finally {
            zzQD();
        }
    }

    private SQLiteDatabase zzhe(String str) {
        try {
            return this.zzbFN.getWritableDatabase();
        } catch (SQLiteException e) {
            zzbo.zzbh(str);
            return null;
        }
    }

    private void zznA(int i) throws Throwable {
        int iZzQC = (zzQC() - this.zzbFO) + i;
        if (iZzQC > 0) {
            List listZznB = zznB(iZzQC);
            zzbo.zzbg(new StringBuilder(64).append("DataLayer store full, deleting ").append(listZznB.size()).append(" entries to make room.").toString());
            zzg((String[]) listZznB.toArray(new String[0]));
        }
    }

    private List zznB(int i) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzbo.zzbh("Invalid maxEntries specified. Skipping.");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for peekEntryIds.");
        try {
            if (sQLiteDatabaseZzhe == null) {
                return arrayList;
            }
            try {
                cursorQuery = sQLiteDatabaseZzhe.query("datalayer", new String[]{"ID"}, null, null, null, null, String.format("%s ASC", "ID"), Integer.toString(i));
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    String strValueOf = String.valueOf(e.getMessage());
                    zzbo.zzbh(strValueOf.length() != 0 ? "Error in peekEntries fetching entryIds: ".concat(strValueOf) : new String("Error in peekEntries fetching entryIds: "));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public void zza(DataLayer.zzc.zza zzaVar) {
        this.zzbFM.execute(new 2(zzaVar));
    }

    @Override
    public void zza(List list, long j) {
        this.zzbFM.execute(new 1(zzO(list), j));
    }

    @Override
    public void zzhc(String str) {
        this.zzbFM.execute(new 3(str));
    }
}
