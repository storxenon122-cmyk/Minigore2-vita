package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.tagmanager.zzde;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

class zzcg implements zzaw {
    private static final String zzaeu = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final Context mContext;
    private final zzb zzbGS;
    private volatile zzad zzbGT;
    private final zzax zzbGU;
    private final String zzbGV;
    private long zzbGW;
    private final int zzbGX;
    private com.google.android.gms.common.util.zze zzuP;

    class zza implements zzde.zza {
        zza() {
        }

        @Override
        public void zza(zzas zzasVar) {
            zzcg.zza(zzcg.this, zzasVar.zzQN());
        }

        @Override
        public void zzb(zzas zzasVar) {
            zzcg.zza(zzcg.this, zzasVar.zzQN());
            zzbo.v(new StringBuilder(57).append("Permanent failure dispatching hitId: ").append(zzasVar.zzQN()).toString());
        }

        @Override
        public void zzc(zzas zzasVar) {
            long jZzQO = zzasVar.zzQO();
            if (jZzQO == 0) {
                zzcg.zza(zzcg.this, zzasVar.zzQN(), zzcg.zza(zzcg.this).currentTimeMillis());
            } else if (jZzQO + 14400000 < zzcg.zza(zzcg.this).currentTimeMillis()) {
                zzcg.zza(zzcg.this, zzasVar.zzQN());
                zzbo.v(new StringBuilder(47).append("Giving up on failed hitId: ").append(zzasVar.zzQN()).toString());
            }
        }
    }

    class zzb extends SQLiteOpenHelper {
        private boolean zzbGZ;
        private long zzbHa;

        zzb(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
            this.zzbHa = 0L;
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
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM gtm_hits WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : cursorRawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                cursorRawQuery.close();
                if (!hashSet.remove("hit_id") || !hashSet.remove("hit_url") || !hashSet.remove("hit_time") || !hashSet.remove("hit_first_send_time")) {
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
            if (this.zzbGZ && this.zzbHa + 3600000 > zzcg.zza(zzcg.this).currentTimeMillis()) {
                throw new SQLiteException("Database creation failed");
            }
            SQLiteDatabase writableDatabase = null;
            this.zzbGZ = true;
            this.zzbHa = zzcg.zza(zzcg.this).currentTimeMillis();
            try {
                writableDatabase = super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzcg.zzc(zzcg.this).getDatabasePath(zzcg.zzb(zzcg.this)).delete();
            }
            if (writableDatabase == null) {
                writableDatabase = super.getWritableDatabase();
            }
            this.zzbGZ = false;
            return writableDatabase;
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
            if (zza("gtm_hits", sQLiteDatabase)) {
                zzc(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzcg.zzRd());
            }
        }

        @Override
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    zzcg(zzax zzaxVar, Context context) {
        this(zzaxVar, context, "gtm_urls.db", 2000);
    }

    zzcg(zzax zzaxVar, Context context, String str, int i) {
        this.mContext = context.getApplicationContext();
        this.zzbGV = str;
        this.zzbGU = zzaxVar;
        this.zzuP = com.google.android.gms.common.util.zzi.zzzc();
        this.zzbGS = new zzb(this.mContext, this.zzbGV);
        this.zzbGT = new zzde(this.mContext, new zza());
        this.zzbGW = 0L;
        this.zzbGX = i;
    }

    private void zzRa() throws Throwable {
        int iZzRb = (zzRb() - this.zzbGX) + 1;
        if (iZzRb > 0) {
            List listZznG = zznG(iZzRb);
            zzbo.v(new StringBuilder(51).append("Store full, deleting ").append(listZznG.size()).append(" hits to make room.").toString());
            zzh((String[]) listZznG.toArray(new String[0]));
        }
    }

    static String zzRd() {
        return zzaeu;
    }

    static com.google.android.gms.common.util.zze zza(zzcg zzcgVar) {
        return zzcgVar.zzuP;
    }

    static void zza(zzcg zzcgVar, long j) {
        zzcgVar.zzv(j);
    }

    static void zza(zzcg zzcgVar, long j, long j2) {
        zzcgVar.zzj(j, j2);
    }

    static String zzb(zzcg zzcgVar) {
        return zzcgVar.zzbGV;
    }

    static Context zzc(zzcg zzcgVar) {
        return zzcgVar.mContext;
    }

    private void zzh(long j, String str) {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for putHit");
        if (sQLiteDatabaseZzhe == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        try {
            sQLiteDatabaseZzhe.insert("gtm_hits", null, contentValues);
            this.zzbGU.zzaS(false);
        } catch (SQLiteException e) {
            zzbo.zzbh("Error storing hit");
        }
    }

    private SQLiteDatabase zzhe(String str) {
        try {
            return this.zzbGS.getWritableDatabase();
        } catch (SQLiteException e) {
            zzbo.zzbh(str);
            return null;
        }
    }

    private void zzj(long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzhe == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            sQLiteDatabaseZzhe.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException e) {
            zzbo.zzbh(new StringBuilder(69).append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ").append(j).toString());
            zzv(j);
        }
    }

    private void zzv(long j) {
        zzh(new String[]{String.valueOf(j)});
    }

    @Override
    public void dispatch() throws Throwable {
        zzbo.v("GTM Dispatch running...");
        if (this.zzbGT.zzQF()) {
            List listZznH = zznH(40);
            if (listZznH.isEmpty()) {
                zzbo.v("...nothing to dispatch");
                this.zzbGU.zzaS(true);
            } else {
                this.zzbGT.zzP(listZznH);
                if (zzRc() > 0) {
                    zzdc.zzRy().dispatch();
                }
            }
        }
    }

    int zzRb() {
        Cursor cursorRawQuery = null;
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for getNumStoredHits.");
        try {
            if (sQLiteDatabaseZzhe != null) {
                try {
                    cursorRawQuery = sQLiteDatabaseZzhe.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                    i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                } catch (SQLiteException e) {
                    zzbo.zzbh("Error getting numStoredHits");
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    int zzRc() throws Throwable {
        Cursor cursor;
        int count;
        Cursor cursor2 = null;
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzhe == null) {
            return 0;
        }
        try {
            Cursor cursorQuery = sQLiteDatabaseZzhe.query("gtm_hits", new String[]{"hit_id", "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
            try {
                count = cursorQuery.getCount();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e) {
                cursor = cursorQuery;
                try {
                    zzbo.zzbh("Error getting num untried hits");
                    if (cursor != null) {
                        cursor.close();
                        count = 0;
                    } else {
                        count = 0;
                    }
                } catch (Throwable th) {
                    cursor2 = cursor;
                    th = th;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        return count;
    }

    @Override
    public void zzg(long j, String str) throws Throwable {
        zzot();
        zzRa();
        zzh(j, str);
    }

    void zzh(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseZzhe;
        if (strArr == null || strArr.length == 0 || (sQLiteDatabaseZzhe = zzhe("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            sQLiteDatabaseZzhe.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
            this.zzbGU.zzaS(zzRb() == 0);
        } catch (SQLiteException e) {
            zzbo.zzbh("Error deleting hits");
        }
    }

    List zznG(int i) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzbo.zzbh("Invalid maxHits specified. Skipping");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for peekHitIds.");
        try {
            if (sQLiteDatabaseZzhe == null) {
                return arrayList;
            }
            try {
                cursorQuery = sQLiteDatabaseZzhe.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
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
                    zzbo.zzbh(strValueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf) : new String("Error in peekHits fetching hitIds: "));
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

    public List zznH(int i) throws Throwable {
        SQLiteException sQLiteException;
        Cursor cursor;
        ArrayList arrayList;
        ArrayList<zzas> arrayList2;
        Cursor cursorQuery;
        ArrayList arrayList3 = new ArrayList();
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for peekHits");
        if (sQLiteDatabaseZzhe == null) {
            return arrayList3;
        }
        Cursor cursor2 = null;
        try {
            Cursor cursorQuery2 = sQLiteDatabaseZzhe.query("gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
            try {
                try {
                    arrayList2 = new ArrayList();
                } catch (SQLiteException e) {
                    sQLiteException = e;
                    cursor = cursorQuery2;
                    arrayList = arrayList3;
                }
                try {
                    if (cursorQuery2.moveToFirst()) {
                        do {
                            arrayList2.add(new zzas(cursorQuery2.getLong(0), cursorQuery2.getLong(1), cursorQuery2.getLong(2)));
                        } while (cursorQuery2.moveToNext());
                    }
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
                    }
                    try {
                        try {
                            cursorQuery = sQLiteDatabaseZzhe.query("gtm_hits", new String[]{"hit_id", "hit_url"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int i2 = 0;
                            while (true) {
                                if (((SQLiteCursor) cursorQuery).getWindow().getNumRows() > 0) {
                                    ((zzas) arrayList2.get(i2)).zzhi(cursorQuery.getString(1));
                                } else {
                                    zzbo.zzbh(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzas) arrayList2.get(i2)).zzQN())));
                                }
                                int i3 = i2 + 1;
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                i2 = i3;
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return arrayList2;
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursorQuery2 = cursorQuery;
                        String strValueOf = String.valueOf(e.getMessage());
                        zzbo.zzbh(strValueOf.length() != 0 ? "Error in peekHits fetching hit url: ".concat(strValueOf) : new String("Error in peekHits fetching hit url: "));
                        ArrayList arrayList4 = new ArrayList();
                        boolean z = false;
                        for (zzas zzasVar : arrayList2) {
                            if (TextUtils.isEmpty(zzasVar.zzQP())) {
                                if (z) {
                                    break;
                                }
                                z = true;
                            }
                            arrayList4.add(zzasVar);
                        }
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        return arrayList4;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorQuery2 = cursorQuery;
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e4) {
                    sQLiteException = e4;
                    cursor = cursorQuery2;
                    arrayList = arrayList2;
                    try {
                        String strValueOf2 = String.valueOf(sQLiteException.getMessage());
                        zzbo.zzbh(strValueOf2.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf2) : new String("Error in peekHits fetching hitIds: "));
                        if (cursor == null) {
                            return arrayList;
                        }
                        cursor.close();
                        return arrayList;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursorQuery2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e5) {
            sQLiteException = e5;
            cursor = null;
            arrayList = arrayList3;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    int zzot() {
        long jCurrentTimeMillis = this.zzuP.currentTimeMillis();
        if (jCurrentTimeMillis <= this.zzbGW + 86400000) {
            return 0;
        }
        this.zzbGW = jCurrentTimeMillis;
        SQLiteDatabase sQLiteDatabaseZzhe = zzhe("Error opening database for deleteStaleHits.");
        if (sQLiteDatabaseZzhe == null) {
            return 0;
        }
        int iDelete = sQLiteDatabaseZzhe.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzuP.currentTimeMillis() - 2592000000L)});
        this.zzbGU.zzaS(zzRb() == 0);
        return iDelete;
    }
}
