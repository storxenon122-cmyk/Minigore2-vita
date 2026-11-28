package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.zzauu;
import com.google.android.gms.internal.zzauw;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class zzatj extends zzauh {
    private static final Map zzbrg = new ArrayMap(1);
    private static final Map zzbrh;
    private static final Map zzbri;
    private static final Map zzbrj;
    private static final Map zzbrk;
    private final zzc zzbrl;
    private final zzauo zzbrm;

    public static class zza {
        long zzbrn;
        long zzbro;
        long zzbrp;
        long zzbrq;
        long zzbrr;
    }

    interface zzb {
        boolean zza(long j, zzauw.zzb zzbVar);

        void zzb(zzauw.zze zzeVar);
    }

    private class zzc extends SQLiteOpenHelper {
        zzc(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override
        @WorkerThread
        public SQLiteDatabase getWritableDatabase() {
            if (!zzatj.zza(zzatj.this).zzA(zzatj.this.zzKn().zzLc())) {
                throw new SQLiteException("Database open failed");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzatj.zza(zzatj.this).start();
                zzatj.this.zzKl().zzLY().log("Opening the database failed, dropping and recreating it");
                String strZzow = zzatj.this.zzow();
                if (!zzatj.this.getContext().getDatabasePath(strZzow).delete()) {
                    zzatj.this.zzKl().zzLY().zzj("Failed to delete corrupted db file", strZzow);
                }
                try {
                    SQLiteDatabase writableDatabase = super.getWritableDatabase();
                    zzatj.zza(zzatj.this).clear();
                    return writableDatabase;
                } catch (SQLiteException e2) {
                    zzatj.this.zzKl().zzLY().zzj("Failed to open freshly created database", e2);
                    throw e2;
                }
            }
        }

        @Override
        @WorkerThread
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase);
        }

        @Override
        @WorkerThread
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
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", zzatj.zzLN());
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", zzatj.zzLO());
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", zzatj.zzLP());
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", zzatj.zzLQ());
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
            zzatj.zza(zzatj.this.zzKl(), sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", zzatj.zzLR());
        }

        @Override
        @WorkerThread
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    static {
        zzbrg.put("origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;");
        zzbrh = new ArrayMap(18);
        zzbrh.put("app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;");
        zzbrh.put("app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;");
        zzbrh.put("gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;");
        zzbrh.put("dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;");
        zzbrh.put("measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;");
        zzbrh.put("last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;");
        zzbrh.put("day", "ALTER TABLE apps ADD COLUMN day INTEGER;");
        zzbrh.put("daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;");
        zzbrh.put("daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;");
        zzbrh.put("daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;");
        zzbrh.put("remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;");
        zzbrh.put("config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;");
        zzbrh.put("failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;");
        zzbrh.put("app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;");
        zzbrh.put("firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;");
        zzbrh.put("daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;");
        zzbrh.put("daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;");
        zzbrh.put("health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;");
        zzbrh.put("android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;");
        zzbri = new ArrayMap(1);
        zzbri.put("realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;");
        zzbrj = new ArrayMap(1);
        zzbrj.put("has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;");
        zzbrk = new ArrayMap(1);
        zzbrk.put("previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;");
    }

    zzatj(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbrm = new zzauo(zznR());
        this.zzbrl = new zzc(getContext(), zzow());
    }

    private boolean zzLM() {
        return getContext().getDatabasePath(zzow()).exists();
    }

    static Map zzLN() {
        return zzbrg;
    }

    static Map zzLO() {
        return zzbrh;
    }

    static Map zzLP() {
        return zzbrj;
    }

    static Map zzLQ() {
        return zzbri;
    }

    static Map zzLR() {
        return zzbrk;
    }

    @WorkerThread
    @TargetApi(11)
    static int zza(Cursor cursor, int i) {
        int i2 = Build.VERSION.SDK_INT;
        return cursor.getType(i);
    }

    @WorkerThread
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
                zzKl().zzLY().zze("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    static zzauo zza(zzatj zzatjVar) {
        return zzatjVar.zzbrm;
    }

    static void zza(zzatx zzatxVar, SQLiteDatabase sQLiteDatabase) {
        if (zzatxVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        int i = Build.VERSION.SDK_INT;
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            zzatxVar.zzMa().log("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzatxVar.zzMa().log("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzatxVar.zzMa().log("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzatxVar.zzMa().log("Failed to turn on database write permission for owner");
    }

    @WorkerThread
    static void zza(zzatx zzatxVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, Map map) throws SQLiteException {
        if (zzatxVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        if (!zza(zzatxVar, sQLiteDatabase, str)) {
            sQLiteDatabase.execSQL(str2);
        }
        try {
            zza(zzatxVar, sQLiteDatabase, str, str3, map);
        } catch (SQLiteException e) {
            zzatxVar.zzLY().zzj("Failed to verify columns on table that was just created", str);
            throw e;
        }
    }

    @WorkerThread
    static void zza(zzatx zzatxVar, SQLiteDatabase sQLiteDatabase, String str, String str2, Map map) throws SQLiteException {
        if (zzatxVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Set setZzb = zzb(sQLiteDatabase, str);
        for (String str3 : str2.split(",")) {
            if (!setZzb.remove(str3)) {
                throw new SQLiteException(new StringBuilder(String.valueOf(str).length() + 35 + String.valueOf(str3).length()).append("Table ").append(str).append(" is missing required column: ").append(str3).toString());
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (!setZzb.remove(entry.getKey())) {
                    sQLiteDatabase.execSQL((String) entry.getValue());
                }
            }
        }
        if (setZzb.isEmpty()) {
            return;
        }
        zzatxVar.zzMa().zze("Table has extra columns. table, columns", str, TextUtils.join(", ", setZzb));
    }

    @WorkerThread
    private void zza(String str, zzauu.zza zzaVar) {
        boolean z = false;
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzaVar);
        com.google.android.gms.common.internal.zzac.zzw(zzaVar.zzbwm);
        com.google.android.gms.common.internal.zzac.zzw(zzaVar.zzbwl);
        if (zzaVar.zzbwk == null) {
            zzKl().zzMa().zzj("Audience with no ID. appId", zzatx.zzfE(str));
            return;
        }
        int iIntValue = zzaVar.zzbwk.intValue();
        for (zzauu.zzb zzbVar : zzaVar.zzbwm) {
            if (zzbVar.zzbwo == null) {
                zzKl().zzMa().zze("Event filter with no ID. Audience definition ignored. appId, audienceId", zzatx.zzfE(str), zzaVar.zzbwk);
                return;
            }
        }
        for (zzauu.zze zzeVar : zzaVar.zzbwl) {
            if (zzeVar.zzbwo == null) {
                zzKl().zzMa().zze("Property filter with no ID. Audience definition ignored. appId, audienceId", zzatx.zzfE(str), zzaVar.zzbwk);
                return;
            }
        }
        boolean z2 = true;
        for (zzauu.zzb zzbVar2 : zzaVar.zzbwm) {
            if (!zza(str, iIntValue, zzbVar2)) {
                z2 = false;
                break;
            }
        }
        if (!z2) {
            z = z2;
            break;
        }
        zzauu.zze[] zzeVarArr = zzaVar.zzbwl;
        int length = zzeVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = z2;
                break;
            } else if (!zza(str, iIntValue, zzeVarArr[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        zzA(str, iIntValue);
    }

    @WorkerThread
    static boolean zza(zzatx zzatxVar, SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        Cursor cursorQuery;
        boolean zMoveToFirst;
        Cursor cursor = null;
        try {
            if (zzatxVar == null) {
                throw new IllegalArgumentException("Monitor must not be null");
            }
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                try {
                    zMoveToFirst = cursorQuery.moveToFirst();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzatxVar.zzMa().zze("Error querying for table", str, e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    zMoveToFirst = false;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
            }
            return zMoveToFirst;
        } catch (Throwable th2) {
            th = th2;
            cursor = cursorQuery;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    @WorkerThread
    private boolean zza(String str, int i, zzauu.zzb zzbVar) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzbVar);
        if (TextUtils.isEmpty(zzbVar.zzbwp)) {
            zzKl().zzMa().zzd("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzatx.zzfE(str), Integer.valueOf(i), String.valueOf(zzbVar.zzbwo));
            return false;
        }
        try {
            byte[] bArr = new byte[zzbVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzbVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("filter_id", zzbVar.zzbwo);
            contentValues.put("event_name", zzbVar.zzbwp);
            contentValues.put("data", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                    zzKl().zzLY().zzj("Failed to insert event filter (got -1). appId", zzatx.zzfE(str));
                }
                return true;
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing event filter. appId", zzatx.zzfE(str), e);
                return false;
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Configuration loss. Failed to serialize event filter. appId", zzatx.zzfE(str), e2);
            return false;
        }
    }

    @WorkerThread
    private boolean zza(String str, int i, zzauu.zze zzeVar) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzeVar);
        if (TextUtils.isEmpty(zzeVar.zzbwE)) {
            zzKl().zzMa().zzd("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzatx.zzfE(str), Integer.valueOf(i), String.valueOf(zzeVar.zzbwo));
            return false;
        }
        try {
            byte[] bArr = new byte[zzeVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzeVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("filter_id", zzeVar.zzbwo);
            contentValues.put("property_name", zzeVar.zzbwE);
            contentValues.put("data", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                    return true;
                }
                zzKl().zzLY().zzj("Failed to insert property filter (got -1). appId", zzatx.zzfE(str));
                return false;
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing property filter. appId", zzatx.zzfE(str), e);
                return false;
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Configuration loss. Failed to serialize property filter. appId", zzatx.zzfE(str), e2);
            return false;
        }
    }

    @WorkerThread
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
                zzKl().zzLY().zze("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    static Set zzb(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(new StringBuilder(String.valueOf(str).length() + 22).append("SELECT * FROM ").append(str).append(" LIMIT 0").toString(), null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    @WorkerThread
    public void beginTransaction() {
        zzob();
        getWritableDatabase().beginTransaction();
    }

    @WorkerThread
    public void endTransaction() {
        zzob();
        getWritableDatabase().endTransaction();
    }

    @WorkerThread
    SQLiteDatabase getWritableDatabase() {
        zzmR();
        try {
            return this.zzbrl.getWritableDatabase();
        } catch (SQLiteException e) {
            zzKl().zzMa().zzj("Error opening database", e);
            throw e;
        }
    }

    @WorkerThread
    public void setTransactionSuccessful() {
        zzob();
        getWritableDatabase().setTransactionSuccessful();
    }

    @WorkerThread
    void zzA(String str, int i) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
        writableDatabase.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
    }

    public void zzJ(List list) {
        com.google.android.gms.common.internal.zzac.zzw(list);
        zzmR();
        zzob();
        StringBuilder sb = new StringBuilder("rowid in (");
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                break;
            }
            if (i2 != 0) {
                sb.append(",");
            }
            sb.append(((Long) list.get(i2)).longValue());
            i = i2 + 1;
        }
        sb.append(")");
        int iDelete = getWritableDatabase().delete("raw_events", sb.toString(), null);
        if (iDelete != list.size()) {
            zzKl().zzLY().zze("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list.size()));
        }
    }

    @WorkerThread
    public String zzLD() throws Throwable {
        Cursor cursorRawQuery;
        Throwable th;
        String string = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        string = cursorRawQuery.getString(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzKl().zzLY().zzj("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            cursorRawQuery = null;
            th = th3;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return string;
    }

    public boolean zzLE() {
        return zzb("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    @WorkerThread
    void zzLF() {
        zzmR();
        zzob();
        if (zzLM()) {
            long j = zzKm().zzbtc.get();
            long jElapsedRealtime = zznR().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - j) > zzKn().zzLk()) {
                zzKm().zzbtc.set(jElapsedRealtime);
                zzLG();
            }
        }
    }

    @WorkerThread
    void zzLG() {
        int iDelete;
        zzmR();
        zzob();
        if (zzLM() && (iDelete = getWritableDatabase().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zznR().currentTimeMillis()), String.valueOf(zzKn().zzLj())})) > 0) {
            zzKl().zzMe().zzj("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
        }
    }

    @WorkerThread
    public long zzLH() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    @WorkerThread
    public long zzLI() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public boolean zzLJ() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public boolean zzLK() {
        return zzb("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    public long zzLL() {
        long j = -1;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = getWritableDatabase().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
            if (cursorRawQuery.moveToFirst()) {
                j = cursorRawQuery.getLong(0);
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zzj("Error querying raw events", e);
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
        return j;
    }

    @WorkerThread
    public zzatn zzQ(String str, String str2) {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        try {
            cursorQuery = getWritableDatabase().query("events", new String[]{"lifetime_count", "current_bundle_count", "last_fire_timestamp"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
        } catch (SQLiteException e) {
            e = e;
            cursor = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            zzatn zzatnVar = new zzatn(str, str2, cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getLong(2));
            if (cursorQuery.moveToNext()) {
                zzKl().zzLY().zzj("Got multiple records for event aggregates, expected one. appId", zzatx.zzfE(str));
            }
            if (cursorQuery == null) {
                return zzatnVar;
            }
            cursorQuery.close();
            return zzatnVar;
        } catch (SQLiteException e2) {
            e = e2;
            cursor = cursorQuery;
            try {
                zzKl().zzLY().zzd("Error querying events. appId", zzatx.zzfE(str), str2, e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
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

    @WorkerThread
    public void zzR(String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        try {
            zzKl().zzMe().zzj("Deleted user attribute rows", Integer.valueOf(getWritableDatabase().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e) {
            zzKl().zzLY().zzd("Error deleting user attribute. appId", zzatx.zzfE(str), str2, e);
        }
    }

    @WorkerThread
    public zzaus zzS(String str, String str2) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        try {
            cursorQuery = getWritableDatabase().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
        } catch (SQLiteException e) {
            e = e;
            cursor = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            zzaus zzausVar = new zzaus(str, cursorQuery.getString(2), str2, cursorQuery.getLong(0), zzb(cursorQuery, 1));
            if (cursorQuery.moveToNext()) {
                zzKl().zzLY().zzj("Got multiple records for user property, expected one. appId", zzatx.zzfE(str));
            }
            if (cursorQuery == null) {
                return zzausVar;
            }
            cursorQuery.close();
            return zzausVar;
        } catch (SQLiteException e2) {
            e = e2;
            cursor = cursorQuery;
            try {
                zzKl().zzLY().zzd("Error querying user property. appId", zzatx.zzfE(str), str2, e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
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

    @WorkerThread
    public zzatg zzT(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        try {
            cursorQuery = getWritableDatabase().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                String string = cursorQuery.getString(0);
                Object objZzb = zzb(cursorQuery, 1);
                boolean z = cursorQuery.getInt(2) != 0;
                zzatg zzatgVar = new zzatg(str, string, new zzauq(str2, cursorQuery.getLong(8), objZzb, string), cursorQuery.getLong(6), z, cursorQuery.getString(3), (zzatq) zzKh().zzb(cursorQuery.getBlob(5), zzatq.CREATOR), cursorQuery.getLong(4), (zzatq) zzKh().zzb(cursorQuery.getBlob(7), zzatq.CREATOR), cursorQuery.getLong(9), (zzatq) zzKh().zzb(cursorQuery.getBlob(10), zzatq.CREATOR));
                if (cursorQuery.moveToNext()) {
                    zzKl().zzLY().zze("Got multiple records for conditional property, expected one", zzatx.zzfE(str), str2);
                }
                if (cursorQuery == null) {
                    return zzatgVar;
                }
                cursorQuery.close();
                return zzatgVar;
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzKl().zzLY().zzd("Error querying conditional property", zzatx.zzfE(str), str2, e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @WorkerThread
    public int zzU(String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        try {
            return getWritableDatabase().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzKl().zzLY().zzd("Error deleting conditional property", zzatx.zzfE(str), str2, e);
            return 0;
        }
    }

    Map zzV(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        ArrayMap arrayMap = new ArrayMap();
        try {
            try {
                cursorQuery = getWritableDatabase().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map mapEmptyMap = Collections.emptyMap();
                        if (cursorQuery == null) {
                            return mapEmptyMap;
                        }
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        zzbxl zzbxlVarZzaf = zzbxl.zzaf(cursorQuery.getBlob(1));
                        zzauu.zzb zzbVar = new zzauu.zzb();
                        try {
                            zzbVar.zzb(zzbxlVarZzaf);
                            int i = cursorQuery.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), arrayList);
                            }
                            arrayList.add(zzbVar);
                        } catch (IOException e) {
                            zzKl().zzLY().zze("Failed to merge filter. appId", zzatx.zzfE(str), e);
                        }
                    } while (cursorQuery.moveToNext());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzKl().zzLY().zze("Database error querying filters. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    Map zzW(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        ArrayMap arrayMap = new ArrayMap();
        try {
            try {
                cursorQuery = getWritableDatabase().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map mapEmptyMap = Collections.emptyMap();
                        if (cursorQuery == null) {
                            return mapEmptyMap;
                        }
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        zzbxl zzbxlVarZzaf = zzbxl.zzaf(cursorQuery.getBlob(1));
                        zzauu.zze zzeVar = new zzauu.zze();
                        try {
                            zzeVar.zzb(zzbxlVarZzaf);
                            int i = cursorQuery.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), arrayList);
                            }
                            arrayList.add(zzeVar);
                        } catch (IOException e) {
                            zzKl().zzLY().zze("Failed to merge filter", zzatx.zzfE(str), e);
                        }
                    } while (cursorQuery.moveToNext());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzKl().zzLY().zze("Database error querying filters. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    protected long zzX(String str, String str2) {
        SQLiteException e;
        long jZza;
        ContentValues contentValues;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            try {
                jZza = zza(new StringBuilder(String.valueOf(str2).length() + 32).append("select ").append(str2).append(" from app2 where app_id=?").toString(), new String[]{str}, -1L);
                if (jZza == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (writableDatabase.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        zzKl().zzLY().zze("Failed to insert column (got -1). appId", zzatx.zzfE(str), str2);
                        writableDatabase.endTransaction();
                        jZza = -1;
                    } else {
                        jZza = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put(str2, Long.valueOf(1 + jZza));
                            if (writableDatabase.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                zzKl().zzLY().zze("Failed to update column (got 0). appId", zzatx.zzfE(str), str2);
                                writableDatabase.endTransaction();
                                jZza = -1;
                            } else {
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            zzKl().zzLY().zzd("Error inserting column. appId", zzatx.zzfE(str), str2, e);
                            writableDatabase.endTransaction();
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put(str2, Long.valueOf(1 + jZza));
                    if (writableDatabase.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        zzKl().zzLY().zze("Failed to update column (got 0). appId", zzatx.zzfE(str), str2);
                        writableDatabase.endTransaction();
                        jZza = -1;
                    } else {
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    }
                }
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            jZza = 0;
            zzKl().zzLY().zzd("Error inserting column. appId", zzatx.zzfE(str), str2, e);
            writableDatabase.endTransaction();
        }
        return jZza;
    }

    public long zza(zzauw.zze zzeVar) throws IOException {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzeVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzeVar.zzaS);
        try {
            byte[] bArr = new byte[zzeVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzeVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            long jZzz = zzKh().zzz(bArr);
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzeVar.zzaS);
            contentValues.put("metadata_fingerprint", Long.valueOf(jZzz));
            contentValues.put("metadata", bArr);
            try {
                getWritableDatabase().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jZzz;
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing raw event metadata. appId", zzatx.zzfE(zzeVar.zzaS), e);
                throw e;
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Data loss. Failed to serialize event metadata. appId", zzatx.zzfE(zzeVar.zzaS), e2);
            throw e2;
        }
    }

    @WorkerThread
    public zza zza(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws Throwable {
        Cursor cursorQuery;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        String[] strArr = {str};
        zza zzaVar = new zza();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                cursorQuery = writableDatabase.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        zzKl().zzMa().zzj("Not updating daily counts, app is not known. appId", zzatx.zzfE(str));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return zzaVar;
                    }
                    if (cursorQuery.getLong(0) == j) {
                        zzaVar.zzbro = cursorQuery.getLong(1);
                        zzaVar.zzbrn = cursorQuery.getLong(2);
                        zzaVar.zzbrp = cursorQuery.getLong(3);
                        zzaVar.zzbrq = cursorQuery.getLong(4);
                        zzaVar.zzbrr = cursorQuery.getLong(5);
                    }
                    if (z) {
                        zzaVar.zzbro++;
                    }
                    if (z2) {
                        zzaVar.zzbrn++;
                    }
                    if (z3) {
                        zzaVar.zzbrp++;
                    }
                    if (z4) {
                        zzaVar.zzbrq++;
                    }
                    if (z5) {
                        zzaVar.zzbrr++;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(zzaVar.zzbrn));
                    contentValues.put("daily_events_count", Long.valueOf(zzaVar.zzbro));
                    contentValues.put("daily_conversions_count", Long.valueOf(zzaVar.zzbrp));
                    contentValues.put("daily_error_events_count", Long.valueOf(zzaVar.zzbrq));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(zzaVar.zzbrr));
                    writableDatabase.update("apps", contentValues, "app_id=?", strArr);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return zzaVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzKl().zzLY().zze("Error updating daily counts. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return zzaVar;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    void zza(ContentValues contentValues, String str, Object obj) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    @WorkerThread
    public void zza(zzatc zzatcVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatcVar);
        zzmR();
        zzob();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzatcVar.zzke());
        contentValues.put("app_instance_id", zzatcVar.getAppInstanceId());
        contentValues.put("gmp_app_id", zzatcVar.getGmpAppId());
        contentValues.put("resettable_device_id_hash", zzatcVar.zzKp());
        contentValues.put("last_bundle_index", Long.valueOf(zzatcVar.zzKy()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzatcVar.zzKr()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzatcVar.zzKs()));
        contentValues.put("app_version", zzatcVar.zzmZ());
        contentValues.put("app_store", zzatcVar.zzKu());
        contentValues.put("gmp_version", Long.valueOf(zzatcVar.zzKv()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzatcVar.zzKw()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzatcVar.zzKx()));
        contentValues.put("day", Long.valueOf(zzatcVar.zzKC()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzatcVar.zzKD()));
        contentValues.put("daily_events_count", Long.valueOf(zzatcVar.zzKE()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzatcVar.zzKF()));
        contentValues.put("config_fetched_time", Long.valueOf(zzatcVar.zzKz()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzatcVar.zzKA()));
        contentValues.put("app_version_int", Long.valueOf(zzatcVar.zzKt()));
        contentValues.put("firebase_instance_id", zzatcVar.zzKq());
        contentValues.put("daily_error_events_count", Long.valueOf(zzatcVar.zzKH()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzatcVar.zzKG()));
        contentValues.put("health_monitor_sample", zzatcVar.zzKI());
        contentValues.put("android_id", Long.valueOf(zzatcVar.zzuW()));
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase.update("apps", contentValues, "app_id = ?", new String[]{zzatcVar.zzke()}) == 0 && writableDatabase.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzKl().zzLY().zzj("Failed to insert/update app (got -1). appId", zzatx.zzfE(zzatcVar.zzke()));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error storing app. appId", zzatx.zzfE(zzatcVar.zzke()), e);
        }
    }

    @WorkerThread
    public void zza(zzatn zzatnVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatnVar);
        zzmR();
        zzob();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzatnVar.mAppId);
        contentValues.put("name", zzatnVar.mName);
        contentValues.put("lifetime_count", Long.valueOf(zzatnVar.zzbrA));
        contentValues.put("current_bundle_count", Long.valueOf(zzatnVar.zzbrB));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzatnVar.zzbrC));
        try {
            if (getWritableDatabase().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                zzKl().zzLY().zzj("Failed to insert/update event aggregates (got -1). appId", zzatx.zzfE(zzatnVar.mAppId));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error storing event aggregates. appId", zzatx.zzfE(zzatnVar.mAppId), e);
        }
    }

    void zza(String str, int i, zzauw.zzf zzfVar) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzfVar);
        try {
            byte[] bArr = new byte[zzfVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzfVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("current_results", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzKl().zzLY().zzj("Failed to insert filter results (got -1). appId", zzatx.zzfE(str));
                }
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing filter results. appId", zzatx.zzfE(str), e);
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Configuration loss. Failed to serialize filter results. appId", zzatx.zzfE(str), e2);
        }
    }

    public void zza(String str, long j, long j2, zzb zzbVar) throws Throwable {
        SQLiteDatabase writableDatabase;
        String str2;
        Cursor cursorQuery;
        String str3;
        String[] strArr;
        com.google.android.gms.common.internal.zzac.zzw(zzbVar);
        zzmR();
        zzob();
        Cursor cursor = null;
        try {
            try {
                writableDatabase = getWritableDatabase();
                if (TextUtils.isEmpty(str)) {
                    String[] strArr2 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                    String str4 = j2 != -1 ? "rowid <= ? and " : "";
                    Cursor cursorRawQuery = writableDatabase.rawQuery(new StringBuilder(String.valueOf(str4).length() + 148).append("select app_id, metadata_fingerprint from raw_events where ").append(str4).append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;").toString(), strArr2);
                    if (!cursorRawQuery.moveToFirst()) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                            return;
                        }
                        return;
                    } else {
                        str = cursorRawQuery.getString(0);
                        String string = cursorRawQuery.getString(1);
                        cursorRawQuery.close();
                        str2 = string;
                        cursorQuery = cursorRawQuery;
                    }
                } else {
                    String[] strArr3 = j2 != -1 ? new String[]{str, String.valueOf(j2)} : new String[]{str};
                    String str5 = j2 != -1 ? " and rowid <= ?" : "";
                    Cursor cursorRawQuery2 = writableDatabase.rawQuery(new StringBuilder(String.valueOf(str5).length() + 84).append("select metadata_fingerprint from raw_events where app_id = ?").append(str5).append(" order by rowid limit 1;").toString(), strArr3);
                    if (!cursorRawQuery2.moveToFirst()) {
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                            return;
                        }
                        return;
                    } else {
                        String string2 = cursorRawQuery2.getString(0);
                        cursorRawQuery2.close();
                        str2 = string2;
                        cursorQuery = cursorRawQuery2;
                    }
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (SQLiteException e) {
            e = e;
        }
        try {
            cursorQuery = writableDatabase.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str, str2}, null, null, "rowid", "2");
            if (!cursorQuery.moveToFirst()) {
                zzKl().zzLY().zzj("Raw event metadata record is missing. appId", zzatx.zzfE(str));
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
            zzbxl zzbxlVarZzaf = zzbxl.zzaf(cursorQuery.getBlob(0));
            zzauw.zze zzeVar = new zzauw.zze();
            try {
                zzeVar.zzb(zzbxlVarZzaf);
                if (cursorQuery.moveToNext()) {
                    zzKl().zzMa().zzj("Get multiple raw event metadata records, expected one. appId", zzatx.zzfE(str));
                }
                cursorQuery.close();
                zzbVar.zzb(zzeVar);
                if (j2 != -1) {
                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                    strArr = new String[]{str, str2, String.valueOf(j2)};
                } else {
                    str3 = "app_id = ? and metadata_fingerprint = ?";
                    strArr = new String[]{str, str2};
                }
                Cursor cursorQuery2 = writableDatabase.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr, null, null, "rowid", null);
                if (!cursorQuery2.moveToFirst()) {
                    zzKl().zzMa().zzj("Raw event data disappeared while in transaction. appId", zzatx.zzfE(str));
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
                        return;
                    }
                    return;
                }
                do {
                    long j3 = cursorQuery2.getLong(0);
                    zzbxl zzbxlVarZzaf2 = zzbxl.zzaf(cursorQuery2.getBlob(3));
                    zzauw.zzb zzbVar2 = new zzauw.zzb();
                    try {
                        zzbVar2.zzb(zzbxlVarZzaf2);
                        zzbVar2.name = cursorQuery2.getString(1);
                        zzbVar2.zzbwZ = Long.valueOf(cursorQuery2.getLong(2));
                        if (!zzbVar.zza(j3, zzbVar2)) {
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                                return;
                            }
                            return;
                        }
                    } catch (IOException e2) {
                        zzKl().zzLY().zze("Data loss. Failed to merge raw event. appId", zzatx.zzfE(str), e2);
                    }
                } while (cursorQuery2.moveToNext());
                if (cursorQuery2 != null) {
                    cursorQuery2.close();
                }
            } catch (IOException e3) {
                zzKl().zzLY().zze("Data loss. Failed to merge raw event metadata. appId", zzatx.zzfE(str), e3);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor = cursorQuery;
            zzKl().zzLY().zze("Data loss. Error selecting raw event. appId", zzatx.zzfE(str), e);
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = cursorQuery;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public boolean zza(zzatg zzatgVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        zzmR();
        zzob();
        if (zzS(zzatgVar.packageName, zzatgVar.zzbqW.name) == null) {
            long jZzb = zzb("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzatgVar.packageName});
            zzKn().zzKZ();
            if (jZzb >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzatgVar.packageName);
        contentValues.put("origin", zzatgVar.zzbqV);
        contentValues.put("name", zzatgVar.zzbqW.name);
        zza(contentValues, "value", zzatgVar.zzbqW.getValue());
        contentValues.put("active", Boolean.valueOf(zzatgVar.zzbqY));
        contentValues.put("trigger_event_name", zzatgVar.zzbqZ);
        contentValues.put("trigger_timeout", Long.valueOf(zzatgVar.zzbrb));
        contentValues.put("timed_out_event", zzKh().zza(zzatgVar.zzbra));
        contentValues.put("creation_timestamp", Long.valueOf(zzatgVar.zzbqX));
        contentValues.put("triggered_event", zzKh().zza(zzatgVar.zzbrc));
        contentValues.put("triggered_timestamp", Long.valueOf(zzatgVar.zzbqW.zzbwc));
        contentValues.put("time_to_live", Long.valueOf(zzatgVar.zzbrd));
        contentValues.put("expired_event", zzKh().zza(zzatgVar.zzbre));
        try {
            if (getWritableDatabase().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                zzKl().zzLY().zzj("Failed to insert/update conditional user property (got -1)", zzatx.zzfE(zzatgVar.packageName));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error storing conditional user property", zzatx.zzfE(zzatgVar.packageName), e);
        }
        return true;
    }

    public boolean zza(zzatm zzatmVar, long j, boolean z) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzatmVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzatmVar.mAppId);
        zzauw.zzb zzbVar = new zzauw.zzb();
        zzbVar.zzbxa = Long.valueOf(zzatmVar.zzbry);
        zzbVar.zzbwY = new zzauw.zzc[zzatmVar.zzbrz.size()];
        int i = 0;
        for (String str : zzatmVar.zzbrz) {
            zzauw.zzc zzcVar = new zzauw.zzc();
            zzbVar.zzbwY[i] = zzcVar;
            zzcVar.name = str;
            zzKh().zza(zzcVar, zzatmVar.zzbrz.get(str));
            i++;
        }
        try {
            byte[] bArr = new byte[zzbVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzbVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            zzKl().zzMe().zze("Saving event, name, data size", zzatmVar.mName, Integer.valueOf(bArr.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzatmVar.mAppId);
            contentValues.put("name", zzatmVar.mName);
            contentValues.put("timestamp", Long.valueOf(zzatmVar.zzaxb));
            contentValues.put("metadata_fingerprint", Long.valueOf(j));
            contentValues.put("data", bArr);
            contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
            try {
                if (getWritableDatabase().insert("raw_events", null, contentValues) != -1) {
                    return true;
                }
                zzKl().zzLY().zzj("Failed to insert raw event (got -1). appId", zzatx.zzfE(zzatmVar.mAppId));
                return false;
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing raw event. appId", zzatx.zzfE(zzatmVar.mAppId), e);
                return false;
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Data loss. Failed to serialize event params/data. appId", zzatx.zzfE(zzatmVar.mAppId), e2);
            return false;
        }
    }

    @WorkerThread
    public boolean zza(zzaus zzausVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzausVar);
        zzmR();
        zzob();
        if (zzS(zzausVar.mAppId, zzausVar.mName) == null) {
            if (zzaut.zzfT(zzausVar.mName)) {
                long jZzb = zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzausVar.mAppId});
                zzKn().zzKW();
                if (jZzb >= 25) {
                    return false;
                }
            } else {
                long jZzb2 = zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzausVar.mAppId, zzausVar.mOrigin});
                zzKn().zzKY();
                if (jZzb2 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzausVar.mAppId);
        contentValues.put("origin", zzausVar.mOrigin);
        contentValues.put("name", zzausVar.mName);
        contentValues.put("set_timestamp", Long.valueOf(zzausVar.zzbwg));
        zza(contentValues, "value", zzausVar.mValue);
        try {
            if (getWritableDatabase().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                zzKl().zzLY().zzj("Failed to insert/update user property (got -1). appId", zzatx.zzfE(zzausVar.mAppId));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error storing user property. appId", zzatx.zzfE(zzausVar.mAppId), e);
        }
        return true;
    }

    @WorkerThread
    public boolean zza(zzauw.zze zzeVar, boolean z) {
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzeVar);
        com.google.android.gms.common.internal.zzac.zzdr(zzeVar.zzaS);
        com.google.android.gms.common.internal.zzac.zzw(zzeVar.zzbxk);
        zzLF();
        long jCurrentTimeMillis = zznR().currentTimeMillis();
        if (zzeVar.zzbxk.longValue() < jCurrentTimeMillis - zzKn().zzLj() || zzeVar.zzbxk.longValue() > zzKn().zzLj() + jCurrentTimeMillis) {
            zzKl().zzMa().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzatx.zzfE(zzeVar.zzaS), Long.valueOf(jCurrentTimeMillis), zzeVar.zzbxk);
        }
        try {
            byte[] bArr = new byte[zzeVar.zzaeT()];
            zzbxm zzbxmVarZzag = zzbxm.zzag(bArr);
            zzeVar.zza(zzbxmVarZzag);
            zzbxmVarZzag.zzaeG();
            byte[] bArrZzk = zzKh().zzk(bArr);
            zzKl().zzMe().zzj("Saving bundle, size", Integer.valueOf(bArrZzk.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzeVar.zzaS);
            contentValues.put("bundle_end_timestamp", zzeVar.zzbxk);
            contentValues.put("data", bArrZzk);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            try {
                if (getWritableDatabase().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzKl().zzLY().zzj("Failed to insert bundle (got -1). appId", zzatx.zzfE(zzeVar.zzaS));
                return false;
            } catch (SQLiteException e) {
                zzKl().zzLY().zze("Error storing bundle. appId", zzatx.zzfE(zzeVar.zzaS), e);
                return false;
            }
        } catch (IOException e2) {
            zzKl().zzLY().zze("Data loss. Failed to serialize bundle. appId", zzatx.zzfE(zzeVar.zzaS), e2);
            return false;
        }
    }

    @WorkerThread
    public void zzan(long j) {
        zzmR();
        zzob();
        try {
            if (getWritableDatabase().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) != 1) {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zzj("Failed to delete a bundle in a queue table", e);
            throw e;
        }
    }

    public String zzao(long j) throws Throwable {
        Cursor cursorRawQuery;
        Throwable th;
        String string = null;
        zzmR();
        zzob();
        try {
            cursorRawQuery = getWritableDatabase().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(j)});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        string = cursorRawQuery.getString(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        zzKl().zzMe().log("No expired configs for apps with pending events");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzKl().zzLY().zzj("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            cursorRawQuery = null;
            th = th3;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return string;
    }

    @WorkerThread
    Object zzb(Cursor cursor, int i) {
        int iZza = zza(cursor, i);
        switch (iZza) {
            case 0:
                zzKl().zzLY().log("Loaded invalid null value from database");
                return null;
            case 1:
                return Long.valueOf(cursor.getLong(i));
            case 2:
                return Double.valueOf(cursor.getDouble(i));
            case 3:
                return cursor.getString(i);
            case 4:
                zzKl().zzLY().log("Loaded invalid blob type value, ignoring it");
                return null;
            default:
                zzKl().zzLY().zzj("Loaded invalid unknown value type, ignoring it", Integer.valueOf(iZza));
                return null;
        }
    }

    @WorkerThread
    void zzb(String str, zzauu.zza[] zzaVarArr) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzw(zzaVarArr);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            zzfx(str);
            for (zzauu.zza zzaVar : zzaVarArr) {
                zza(str, zzaVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zzauu.zza zzaVar2 : zzaVarArr) {
                arrayList.add(zzaVar2.zzbwk);
            }
            zzd(str, arrayList);
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @WorkerThread
    public List zzc(String str, String str2, long j) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdr(str2);
        zzmR();
        zzob();
        if (j >= 0) {
            return zzc("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
        }
        zzKl().zzMa().zzd("Invalid time querying triggered conditional properties", zzatx.zzfE(str), str2, Long.valueOf(j));
        return Collections.emptyList();
    }

    public List zzc(String str, String[] strArr) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        zzmR();
        zzob();
        ArrayList arrayList = new ArrayList();
        try {
            zzKn().zzKZ();
            cursorQuery = getWritableDatabase().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", String.valueOf(1001));
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
                do {
                    if (arrayList.size() >= zzKn().zzKZ()) {
                        zzKl().zzLY().zzj("Read more than the max allowed conditional properties, ignoring extra", Integer.valueOf(zzKn().zzKZ()));
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objZzb = zzb(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    arrayList.add(new zzatg(string, string2, new zzauq(string3, cursorQuery.getLong(10), objZzb, string2), cursorQuery.getLong(8), z, cursorQuery.getString(5), (zzatq) zzKh().zzb(cursorQuery.getBlob(7), zzatq.CREATOR), cursorQuery.getLong(6), (zzatq) zzKh().zzb(cursorQuery.getBlob(9), zzatq.CREATOR), cursorQuery.getLong(11), (zzatq) zzKh().zzb(cursorQuery.getBlob(12), zzatq.CREATOR)));
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzKl().zzLY().zzj("Error querying conditional user property value", e);
                    List listEmptyList = Collections.emptyList();
                    if (cursor == null) {
                        return listEmptyList;
                    }
                    cursor.close();
                    return listEmptyList;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @WorkerThread
    public void zzd(String str, byte[] bArr) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        new ContentValues().put("remote_config", bArr);
        try {
            if (getWritableDatabase().update("apps", r0, "app_id = ?", new String[]{str}) == 0) {
                zzKl().zzLY().zzj("Failed to update remote config (got 0). appId", zzatx.zzfE(str));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error storing remote config. appId", zzatx.zzfE(str), e);
        }
    }

    boolean zzd(String str, List list) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzob();
        zzmR();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            long jZzb = zzb("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iZzfo = zzKn().zzfo(str);
            if (jZzb <= iZzfo) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    Integer num = (Integer) list.get(i);
                    if (num == null || !(num instanceof Integer)) {
                        return false;
                    }
                    arrayList.add(Integer.toString(num.intValue()));
                }
            }
            String strValueOf = String.valueOf(TextUtils.join(",", arrayList));
            String string = new StringBuilder(String.valueOf(strValueOf).length() + 2).append("(").append(strValueOf).append(")").toString();
            return writableDatabase.delete("audience_filter_values", new StringBuilder(String.valueOf(string).length() + 140).append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ").append(string).append(" order by rowid desc limit -1 offset ?)").toString(), new String[]{str, Integer.toString(iZzfo)}) > 0;
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Database error querying filters. appId", zzatx.zzfE(str), e);
            return false;
        }
    }

    @WorkerThread
    public long zzfA(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        return zzX(str, "first_open_count");
    }

    public void zzfB(String str) {
        try {
            getWritableDatabase().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Failed to remove unused event metadata. appId", zzatx.zzfE(str), e);
        }
    }

    public long zzfC(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @WorkerThread
    public List zzft(String str) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = getWritableDatabase().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(zzKn().zzKX()));
        } catch (SQLiteException e) {
            e = e;
            cursor = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
            do {
                String string = cursorQuery.getString(0);
                String string2 = cursorQuery.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                long j = cursorQuery.getLong(2);
                Object objZzb = zzb(cursorQuery, 3);
                if (objZzb == null) {
                    zzKl().zzLY().zzj("Read invalid user property value, ignoring it. appId", zzatx.zzfE(str));
                } else {
                    arrayList.add(new zzaus(str, string2, string, j, objZzb));
                }
            } while (cursorQuery.moveToNext());
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (SQLiteException e2) {
            e = e2;
            cursor = cursorQuery;
            try {
                zzKl().zzLY().zze("Error querying user properties. appId", zzatx.zzfE(str), e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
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

    @WorkerThread
    public zzatc zzfu(String str) throws Throwable {
        Cursor cursorQuery;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        try {
            cursorQuery = getWritableDatabase().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    zzatc zzatcVar = new zzatc(this.zzbqc, str);
                    zzatcVar.zzfd(cursorQuery.getString(0));
                    zzatcVar.zzfe(cursorQuery.getString(1));
                    zzatcVar.zzff(cursorQuery.getString(2));
                    zzatcVar.zzad(cursorQuery.getLong(3));
                    zzatcVar.zzY(cursorQuery.getLong(4));
                    zzatcVar.zzZ(cursorQuery.getLong(5));
                    zzatcVar.setAppVersion(cursorQuery.getString(6));
                    zzatcVar.zzfh(cursorQuery.getString(7));
                    zzatcVar.zzab(cursorQuery.getLong(8));
                    zzatcVar.zzac(cursorQuery.getLong(9));
                    zzatcVar.setMeasurementEnabled((cursorQuery.isNull(10) ? 1 : cursorQuery.getInt(10)) != 0);
                    zzatcVar.zzag(cursorQuery.getLong(11));
                    zzatcVar.zzah(cursorQuery.getLong(12));
                    zzatcVar.zzai(cursorQuery.getLong(13));
                    zzatcVar.zzaj(cursorQuery.getLong(14));
                    zzatcVar.zzae(cursorQuery.getLong(15));
                    zzatcVar.zzaf(cursorQuery.getLong(16));
                    zzatcVar.zzaa(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    zzatcVar.zzfg(cursorQuery.getString(18));
                    zzatcVar.zzal(cursorQuery.getLong(19));
                    zzatcVar.zzak(cursorQuery.getLong(20));
                    zzatcVar.zzfi(cursorQuery.getString(21));
                    zzatcVar.zzam(cursorQuery.isNull(22) ? 0L : cursorQuery.getLong(22));
                    zzatcVar.zzKo();
                    if (cursorQuery.moveToNext()) {
                        zzKl().zzLY().zzj("Got multiple records for app, expected one. appId", zzatx.zzfE(str));
                    }
                    if (cursorQuery == null) {
                        return zzatcVar;
                    }
                    cursorQuery.close();
                    return zzatcVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzKl().zzLY().zze("Error querying app. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        th = th;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    public long zzfv(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        try {
            return getWritableDatabase().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(zzKn().zzfs(str))});
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error deleting over the limit events. appId", zzatx.zzfE(str), e);
            return 0L;
        }
    }

    @WorkerThread
    public byte[] zzfw(String str) throws Throwable {
        Cursor cursorQuery;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        try {
            cursorQuery = getWritableDatabase().query("apps", new String[]{"remote_config"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    byte[] blob = cursorQuery.getBlob(0);
                    if (cursorQuery.moveToNext()) {
                        zzKl().zzLY().zzj("Got multiple records for app config, expected one. appId", zzatx.zzfE(str));
                    }
                    if (cursorQuery == null) {
                        return blob;
                    }
                    cursorQuery.close();
                    return blob;
                } catch (SQLiteException e) {
                    e = e;
                    zzKl().zzLY().zze("Error querying remote config. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        th = th;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    @WorkerThread
    void zzfx(String str) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("property_filters", "app_id=?", new String[]{str});
        writableDatabase.delete("event_filters", "app_id=?", new String[]{str});
    }

    Map zzfy(String str) {
        Cursor cursorQuery;
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        try {
            cursorQuery = getWritableDatabase().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    ArrayMap arrayMap = new ArrayMap();
                    do {
                        int i = cursorQuery.getInt(0);
                        zzbxl zzbxlVarZzaf = zzbxl.zzaf(cursorQuery.getBlob(1));
                        zzauw.zzf zzfVar = new zzauw.zzf();
                        try {
                            zzfVar.zzb(zzbxlVarZzaf);
                            arrayMap.put(Integer.valueOf(i), zzfVar);
                        } catch (IOException e) {
                            zzKl().zzLY().zzd("Failed to merge filter results. appId, audienceId, error", zzatx.zzfE(str), Integer.valueOf(i), e);
                        }
                    } while (cursorQuery.moveToNext());
                    if (cursorQuery == null) {
                        return arrayMap;
                    }
                    cursorQuery.close();
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzKl().zzLY().zze("Database error querying filter results. appId", zzatx.zzfE(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        th = th;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    @WorkerThread
    void zzfz(String str) {
        zzob();
        zzmR();
        com.google.android.gms.common.internal.zzac.zzdr(str);
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            String[] strArr = {str};
            int iDelete = writableDatabase.delete("audience_filter_values", "app_id=?", strArr) + writableDatabase.delete("events", "app_id=?", strArr) + 0 + writableDatabase.delete("user_attributes", "app_id=?", strArr) + writableDatabase.delete("conditional_properties", "app_id=?", strArr) + writableDatabase.delete("apps", "app_id=?", strArr) + writableDatabase.delete("raw_events", "app_id=?", strArr) + writableDatabase.delete("raw_events_metadata", "app_id=?", strArr) + writableDatabase.delete("event_filters", "app_id=?", strArr) + writableDatabase.delete("property_filters", "app_id=?", strArr);
            if (iDelete > 0) {
                zzKl().zzMe().zze("Deleted application data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error deleting application data. appId, error", zzatx.zzfE(str), e);
        }
    }

    @WorkerThread
    public List zzh(String str, long j) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        if (j >= 0) {
            return zzc("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
        }
        zzKl().zzMa().zze("Invalid time querying timed out conditional properties", zzatx.zzfE(str), Long.valueOf(j));
        return Collections.emptyList();
    }

    @WorkerThread
    public List zzi(String str, long j) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        if (j >= 0) {
            return zzc("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
        }
        zzKl().zzMa().zze("Invalid time querying expired conditional properties", zzatx.zzfE(str), Long.valueOf(j));
        return Collections.emptyList();
    }

    @WorkerThread
    public List zzk(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(str);
            StringBuilder sb = new StringBuilder("app_id=?");
            if (!TextUtils.isEmpty(str2)) {
                arrayList2.add(str2);
                sb.append(" and origin=?");
            }
            if (!TextUtils.isEmpty(str3)) {
                arrayList2.add(String.valueOf(str3).concat("*"));
                sb.append(" and name glob ?");
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String string = sb.toString();
            zzKn().zzKX();
            Cursor cursorQuery = getWritableDatabase().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", String.valueOf(1001));
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return arrayList;
                    }
                    while (true) {
                        if (arrayList.size() >= zzKn().zzKX()) {
                            zzKl().zzLY().zzj("Read more than the max allowed user properties, ignoring excess", Integer.valueOf(zzKn().zzKX()));
                            break;
                        }
                        String string2 = cursorQuery.getString(0);
                        long j = cursorQuery.getLong(1);
                        Object objZzb = zzb(cursorQuery, 2);
                        String string3 = cursorQuery.getString(3);
                        if (objZzb == null) {
                            try {
                                zzKl().zzLY().zzd("(2)Read invalid user property value, ignoring it", zzatx.zzfE(str), string3, str3);
                            } catch (SQLiteException e) {
                                e = e;
                                cursor = cursorQuery;
                                str2 = string3;
                            }
                        } else {
                            arrayList.add(new zzaus(str, string3, string2, j, objZzb));
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        str2 = string3;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                } catch (SQLiteException e2) {
                    e = e2;
                    cursor = cursorQuery;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            zzKl().zzLY().zzd("(2)Error querying user properties", zzatx.zzfE(str), str2, e);
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public List zzl(String str, String str2, String str3) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return zzc(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override
    protected void zzmS() {
    }

    @WorkerThread
    public List zzn(String str, int i, int i2) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        List listEmptyList;
        int length;
        byte[] bArrZzx;
        zzmR();
        zzob();
        com.google.android.gms.common.internal.zzac.zzax(i > 0);
        com.google.android.gms.common.internal.zzac.zzax(i2 > 0);
        com.google.android.gms.common.internal.zzac.zzdr(str);
        try {
            cursorQuery = getWritableDatabase().query("queue", new String[]{"rowid", "data"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
        } catch (SQLiteException e) {
            e = e;
            cursor = null;
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                listEmptyList = new ArrayList();
                int i3 = 0;
                while (true) {
                    long j = cursorQuery.getLong(0);
                    try {
                        bArrZzx = zzKh().zzx(cursorQuery.getBlob(1));
                    } catch (IOException e2) {
                        zzKl().zzLY().zze("Failed to unzip queued bundle. appId", zzatx.zzfE(str), e2);
                        length = i3;
                    }
                    if (!listEmptyList.isEmpty() && bArrZzx.length + i3 > i2) {
                        break;
                    }
                    zzbxl zzbxlVarZzaf = zzbxl.zzaf(bArrZzx);
                    zzauw.zze zzeVar = new zzauw.zze();
                    try {
                        zzeVar.zzb(zzbxlVarZzaf);
                        length = bArrZzx.length + i3;
                        listEmptyList.add(Pair.create(zzeVar, Long.valueOf(j)));
                    } catch (IOException e3) {
                        zzKl().zzLY().zze("Failed to merge queued bundle. appId", zzatx.zzfE(str), e3);
                        length = i3;
                    }
                    if (!cursorQuery.moveToNext() || length > i2) {
                        break;
                    }
                    i3 = length;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } else {
                listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor = cursorQuery;
            try {
                zzKl().zzLY().zze("Error querying bundles. appId", zzatx.zzfE(str), e);
                listEmptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = cursor;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return listEmptyList;
    }

    String zzow() {
        return zzKn().zzpv();
    }

    @WorkerThread
    public void zzz(String str, int i) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        zzmR();
        zzob();
        try {
            getWritableDatabase().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str, str, String.valueOf(i)});
        } catch (SQLiteException e) {
            zzKl().zzLY().zze("Error pruning currencies. appId", zzatx.zzfE(str), e);
        }
    }
}
