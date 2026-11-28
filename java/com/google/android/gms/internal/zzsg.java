package com.google.android.gms.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class zzsg extends zzsa implements Closeable {
    private static final String zzaeu = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER);", "hits2", "hit_id", "hit_time", "hit_url", "hit_string", "hit_app_id");
    private static final String zzaev = String.format("SELECT MAX(%s) FROM %s WHERE 1;", "hit_time", "hits2");
    private final zza zzaew;
    private final zztj zzaex;
    private final zztj zzaey;

    class zza extends SQLiteOpenHelper {
        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        private void zza(SQLiteDatabase sQLiteDatabase) {
            Set setZzb = zzb(sQLiteDatabase, "hits2");
            String[] strArr = {"hit_id", "hit_string", "hit_time", "hit_url"};
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (!setZzb.remove(str)) {
                    String strValueOf = String.valueOf(str);
                    throw new SQLiteException(strValueOf.length() != 0 ? "Database hits2 is missing required column: ".concat(strValueOf) : new String("Database hits2 is missing required column: "));
                }
            }
            boolean z = setZzb.remove("hit_app_id") ? false : true;
            if (!setZzb.isEmpty()) {
                throw new SQLiteException("Database hits2 has extra columns");
            }
            if (z) {
                sQLiteDatabase.execSQL("ALTER TABLE hits2 ADD COLUMN hit_app_id INTEGER");
            }
        }

        private boolean zza(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
            Cursor cursorQuery;
            Cursor cursor = null;
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                try {
                    try {
                        boolean zMoveToFirst = cursorQuery.moveToFirst();
                        if (cursorQuery == null) {
                            return zMoveToFirst;
                        }
                        cursorQuery.close();
                        return zMoveToFirst;
                    } catch (SQLiteException e) {
                        e = e;
                        zzsg.this.zzc("Error querying for table", str, e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }

        private Set zzb(SQLiteDatabase sQLiteDatabase, String str) {
            HashSet hashSet = new HashSet();
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(new StringBuilder(String.valueOf(str).length() + 22).append("SELECT * FROM ").append(str).append(" LIMIT 0").toString(), null);
            try {
                for (String str2 : cursorRawQuery.getColumnNames()) {
                    hashSet.add(str2);
                }
                cursorRawQuery.close();
                return hashSet;
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }

        private void zzb(SQLiteDatabase sQLiteDatabase) {
            Set setZzb = zzb(sQLiteDatabase, "properties");
            String[] strArr = {"app_uid", "cid", "tid", "params", "adid", "hits_count"};
            for (int i = 0; i < 6; i++) {
                String str = strArr[i];
                if (!setZzb.remove(str)) {
                    String strValueOf = String.valueOf(str);
                    throw new SQLiteException(strValueOf.length() != 0 ? "Database properties is missing required column: ".concat(strValueOf) : new String("Database properties is missing required column: "));
                }
            }
            if (!setZzb.isEmpty()) {
                throw new SQLiteException("Database properties table has extra columns");
            }
        }

        @Override
        public SQLiteDatabase getWritableDatabase() {
            if (!zzsg.zza(zzsg.this).zzA(3600000L)) {
                throw new SQLiteException("Database open failed");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzsg.zza(zzsg.this).start();
                zzsg.this.zzbT("Opening the database failed, dropping the table and recreating it");
                zzsg.this.getContext().getDatabasePath(zzsg.zzb(zzsg.this)).delete();
                try {
                    SQLiteDatabase writableDatabase = super.getWritableDatabase();
                    zzsg.zza(zzsg.this).clear();
                    return writableDatabase;
                } catch (SQLiteException e2) {
                    zzsg.this.zze("Failed to open freshly created database", e2);
                    throw e2;
                }
            }
        }

        @Override
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzsv.zzca(sQLiteDatabase.getPath());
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
            if (zza(sQLiteDatabase, "hits2")) {
                zza(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzsg.zzox());
            }
            if (zza(sQLiteDatabase, "properties")) {
                zzb(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS properties ( app_uid INTEGER NOT NULL, cid TEXT NOT NULL, tid TEXT NOT NULL, params TEXT NOT NULL, adid INTEGER NOT NULL, hits_count INTEGER NOT NULL, PRIMARY KEY (app_uid, cid, tid)) ;");
            }
        }

        @Override
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    zzsg(zzsc zzscVar) {
        super(zzscVar);
        this.zzaex = new zztj(zznR());
        this.zzaey = new zztj(zznR());
        this.zzaew = new zza(zzscVar.getContext(), zzow());
    }

    private static String zzT(Map map) {
        com.google.android.gms.common.internal.zzac.zzw(map);
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry entry : map.entrySet()) {
            builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String encodedQuery = builder.build().getEncodedQuery();
        return encodedQuery == null ? "" : encodedQuery;
    }

    private long zza(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    static zztj zza(zzsg zzsgVar) {
        return zzsgVar.zzaey;
    }

    private long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    static String zzb(zzsg zzsgVar) {
        return zzsgVar.zzow();
    }

    private String zzd(zzsz zzszVar) {
        return zzszVar.zzpS() ? zznT().zzpj() : zznT().zzpk();
    }

    private static String zze(zzsz zzszVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry entry : zzszVar.zzfE().entrySet()) {
            String str = (String) entry.getKey();
            if (!"ht".equals(str) && !"qt".equals(str) && !"AppUID".equals(str)) {
                builder.appendQueryParameter(str, (String) entry.getValue());
            }
        }
        String encodedQuery = builder.build().getEncodedQuery();
        return encodedQuery == null ? "" : encodedQuery;
    }

    private void zzov() throws Throwable {
        int iZzpt = zznT().zzpt();
        long jZzom = zzom();
        if (jZzom > iZzpt - 1) {
            List listZzt = zzt((jZzom - ((long) iZzpt)) + 1);
            zzd("Store full, deleting hits to make room, count", Integer.valueOf(listZzt.size()));
            zzr(listZzt);
        }
    }

    private String zzow() {
        return zznT().zzpv();
    }

    static String zzox() {
        return zzaeu;
    }

    public void beginTransaction() {
        zzob();
        getWritableDatabase().beginTransaction();
    }

    @Override
    public void close() {
        try {
            this.zzaew.close();
        } catch (SQLiteException e) {
            zze("Sql error closing database", e);
        } catch (IllegalStateException e2) {
            zze("Error closing database", e2);
        }
    }

    public void endTransaction() {
        zzob();
        getWritableDatabase().endTransaction();
    }

    SQLiteDatabase getWritableDatabase() {
        try {
            return this.zzaew.getWritableDatabase();
        } catch (SQLiteException e) {
            zzd("Error opening database", e);
            throw e;
        }
    }

    boolean isEmpty() {
        return zzom() == 0;
    }

    public void setTransactionSuccessful() {
        zzob();
        getWritableDatabase().setTransactionSuccessful();
    }

    public long zza(long j, String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzob();
        zzmR();
        return zza("SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{String.valueOf(j), str, str2}, 0L);
    }

    public void zza(long j, String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzob();
        zzmR();
        int iDelete = getWritableDatabase().delete("properties", "app_uid=? AND cid<>?", new String[]{String.valueOf(j), str});
        if (iDelete > 0) {
            zza("Deleted property records", Integer.valueOf(iDelete));
        }
    }

    public void zzb(zzse zzseVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzseVar);
        zzob();
        zzmR();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String strZzT = zzT(zzseVar.zzfE());
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_uid", Long.valueOf(zzseVar.zzoj()));
        contentValues.put("cid", zzseVar.zzmy());
        contentValues.put("tid", zzseVar.zzok());
        contentValues.put("adid", Integer.valueOf(zzseVar.zzol() ? 1 : 0));
        contentValues.put("hits_count", Long.valueOf(zzseVar.zzom()));
        contentValues.put("params", strZzT);
        try {
            if (writableDatabase.insertWithOnConflict("properties", null, contentValues, 5) == -1) {
                zzbT("Failed to insert/update a property (got -1)");
            }
        } catch (SQLiteException e) {
            zze("Error storing a property", e);
        }
    }

    Map zzbU(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            if (!str.startsWith("?")) {
                String strValueOf = String.valueOf(str);
                str = strValueOf.length() != 0 ? "?".concat(strValueOf) : new String("?");
            }
            return com.google.android.gms.common.util.zzo.zza(new URI(str), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing hit parameters", e);
            return new HashMap(0);
        }
    }

    Map zzbV(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            String strValueOf = String.valueOf(str);
            return com.google.android.gms.common.util.zzo.zza(new URI(strValueOf.length() != 0 ? "?".concat(strValueOf) : new String("?")), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing property parameters", e);
            return new HashMap(0);
        }
    }

    public void zzc(zzsz zzszVar) throws Throwable {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        zzmR();
        zzob();
        String strZze = zze(zzszVar);
        if (strZze.length() > 8192) {
            zznS().zza(zzszVar, "Hit length exceeds the maximum allowed size");
            return;
        }
        zzov();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_string", strZze);
        contentValues.put("hit_time", Long.valueOf(zzszVar.zzpQ()));
        contentValues.put("hit_app_id", Integer.valueOf(zzszVar.zzpO()));
        contentValues.put("hit_url", zzd(zzszVar));
        try {
            long jInsert = writableDatabase.insert("hits2", null, contentValues);
            if (jInsert == -1) {
                zzbT("Failed to insert a hit (got -1)");
            } else {
                zzb("Hit saved to database. db-id, hit", Long.valueOf(jInsert), zzszVar);
            }
        } catch (SQLiteException e) {
            zze("Error storing a hit", e);
        }
    }

    @Override
    protected void zzmS() {
    }

    public long zzom() {
        zzmR();
        zzob();
        return zzb("SELECT COUNT(*) FROM hits2", (String[]) null);
    }

    public void zzor() {
        zzmR();
        zzob();
        getWritableDatabase().delete("hits2", null, null);
    }

    public void zzos() {
        zzmR();
        zzob();
        getWritableDatabase().delete("properties", null, null);
    }

    public int zzot() {
        zzmR();
        zzob();
        if (!this.zzaex.zzA(86400000L)) {
            return 0;
        }
        this.zzaex.start();
        zzbP("Deleting stale hits (if any)");
        int iDelete = getWritableDatabase().delete("hits2", "hit_time < ?", new String[]{Long.toString(zznR().currentTimeMillis() - 2592000000L)});
        zza("Deleted stale hits, count", Integer.valueOf(iDelete));
        return iDelete;
    }

    public long zzou() {
        zzmR();
        zzob();
        return zza(zzaev, (String[]) null, 0L);
    }

    public void zzr(List list) {
        com.google.android.gms.common.internal.zzac.zzw(list);
        zzmR();
        zzob();
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("hit_id");
        sb.append(" in (");
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                sb.append(")");
                String string = sb.toString();
                try {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    zza("Deleting dispatched hits. count", Integer.valueOf(list.size()));
                    int iDelete = writableDatabase.delete("hits2", string, null);
                    if (iDelete != list.size()) {
                        zzb("Deleted fewer hits then expected", Integer.valueOf(list.size()), Integer.valueOf(iDelete), string);
                        return;
                    }
                    return;
                } catch (SQLiteException e) {
                    zze("Error deleting hits", e);
                    throw e;
                }
            }
            Long l = (Long) list.get(i2);
            if (l == null || l.longValue() == 0) {
                throw new SQLiteException("Invalid hit id");
            }
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append(l);
            i = i2 + 1;
        }
    }

    public List zzt(long j) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        Cursor cursor2 = null;
        zzmR();
        zzob();
        if (j <= 0) {
            return Collections.emptyList();
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursorQuery = writableDatabase.query("hits2", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Long.toString(j));
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(Long.valueOf(cursorQuery.getLong(0)));
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzd("Error selecting hit ids", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        return arrayList;
    }

    public List zzu(long j) throws Throwable {
        Cursor cursor;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzac.zzax(j >= 0);
        zzmR();
        zzob();
        try {
            try {
                Cursor cursorQuery = getWritableDatabase().query("hits2", new String[]{"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Long.toString(j));
                try {
                    ArrayList arrayList = new ArrayList();
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(new zzsz(this, zzbU(cursorQuery.getString(2)), cursorQuery.getLong(1), zztm.zzcj(cursorQuery.getString(3)), cursorQuery.getLong(0), cursorQuery.getInt(4)));
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (SQLiteException e) {
                    e = e;
                    cursor = cursorQuery;
                    try {
                        zze("Error loading hits from the database", e);
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        }
    }

    public void zzv(long j) {
        zzmR();
        zzob();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        zza("Deleting hit, id", Long.valueOf(j));
        zzr(arrayList);
    }

    public List zzw(long j) throws Throwable {
        Cursor cursor;
        zzob();
        zzmR();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursor2 = null;
        try {
            try {
                int iZzpu = zznT().zzpu();
                Cursor cursorQuery = writableDatabase.query("properties", new String[]{"cid", "tid", "adid", "hits_count", "params"}, "app_uid=?", new String[]{String.valueOf(j)}, null, null, null, String.valueOf(iZzpu));
                try {
                    ArrayList arrayList = new ArrayList();
                    if (cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(0);
                            String string2 = cursorQuery.getString(1);
                            boolean z = cursorQuery.getInt(2) != 0;
                            long j2 = cursorQuery.getInt(3);
                            Map mapZzbV = zzbV(cursorQuery.getString(4));
                            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                                zzc("Read property with empty client id or tracker id", string, string2);
                            } else {
                                arrayList.add(new zzse(j, string, string2, z, j2, mapZzbV));
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    if (arrayList.size() >= iZzpu) {
                        zzbS("Sending hits to too many properties. Campaign report might be incorrect");
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (SQLiteException e) {
                    e = e;
                    cursor = cursorQuery;
                    try {
                        zze("Error loading hits from the database", e);
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursor = null;
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }
}
