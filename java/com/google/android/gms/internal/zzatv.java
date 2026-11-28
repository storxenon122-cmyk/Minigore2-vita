package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.os.Parcel;
import android.os.SystemClock;
import android.support.annotation.WorkerThread;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;
import java.util.List;

public class zzatv extends zzauh {
    private final zza zzbsx;
    private boolean zzbsy;

    @TargetApi(11)
    private class zza extends SQLiteOpenHelper {
        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override
        @WorkerThread
        public SQLiteDatabase getWritableDatabase() {
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e) {
                if (Build.VERSION.SDK_INT >= 11 && (e instanceof SQLiteDatabaseLockedException)) {
                    throw e;
                }
                zzatv.this.zzKl().zzLY().log("Opening the local database failed, dropping and recreating it");
                String strZzow = zzatv.this.zzow();
                if (!zzatv.this.getContext().getDatabasePath(strZzow).delete()) {
                    zzatv.this.zzKl().zzLY().zzj("Failed to delete corrupted local db file", strZzow);
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException e2) {
                    zzatv.this.zzKl().zzLY().zzj("Failed to open local database. Events will bypass local storage", e2);
                    return null;
                }
            }
        }

        @Override
        @WorkerThread
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzatj.zza(zzatv.this.zzKl(), sQLiteDatabase);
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
            zzatj.zza(zzatv.this.zzKl(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", null);
        }

        @Override
        @WorkerThread
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    zzatv(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbsx = new zza(getContext(), zzow());
    }

    @WorkerThread
    @TargetApi(11)
    private boolean zza(int i, byte[] bArr) {
        zzJW();
        zzmR();
        if (this.zzbsy) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        zzKn().zzLp();
        int i2 = 5;
        for (int i3 = 0; i3 < 5; i3++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                if (writableDatabase == null) {
                    this.zzbsy = true;
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                    return false;
                }
                writableDatabase.beginTransaction();
                long j = 0;
                Cursor cursorRawQuery = writableDatabase.rawQuery("select count(1) from messages", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                if (j >= 100000) {
                    zzKl().zzLY().log("Data loss, local db full");
                    long j2 = (100000 - j) + 1;
                    long jDelete = writableDatabase.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                    if (jDelete != j2) {
                        zzKl().zzLY().zzd("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                    }
                }
                writableDatabase.insertOrThrow("messages", null, contentValues);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                if (writableDatabase != null) {
                    writableDatabase.close();
                }
                return true;
            } catch (SQLiteFullException e) {
                try {
                    zzKl().zzLY().zzj("Error writing entry to local database", e);
                    this.zzbsy = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                if (Build.VERSION.SDK_INT < 11 || !(e2 instanceof SQLiteDatabaseLockedException)) {
                    if (0 != 0 && sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                    zzKl().zzLY().zzj("Error writing entry to local database", e2);
                    this.zzbsy = true;
                } else {
                    SystemClock.sleep(i2);
                    i2 += 20;
                }
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzKl().zzMa().log("Failed to write entry to local database");
        return false;
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @WorkerThread
    SQLiteDatabase getWritableDatabase() {
        int i = Build.VERSION.SDK_INT;
        if (this.zzbsy) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.zzbsx.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zzbsy = true;
        return null;
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    boolean zzLM() {
        return getContext().getDatabasePath(zzow()).exists();
    }

    public boolean zza(zzatq zzatqVar) {
        int i = Build.VERSION.SDK_INT;
        Parcel parcelObtain = Parcel.obtain();
        zzatqVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return zza(0, bArrMarshall);
        }
        zzKl().zzMa().log("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public boolean zza(zzauq zzauqVar) {
        int i = Build.VERSION.SDK_INT;
        Parcel parcelObtain = Parcel.obtain();
        zzauqVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return zza(1, bArrMarshall);
        }
        zzKl().zzMa().log("User property too long for local database. Sending directly to service");
        return false;
    }

    public boolean zzc(zzatg zzatgVar) {
        int i = Build.VERSION.SDK_INT;
        byte[] bArrZza = zzKh().zza(zzatgVar);
        if (bArrZza.length <= 131072) {
            return zza(2, bArrZza);
        }
        zzKl().zzMa().log("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    @TargetApi(11)
    public List zzlD(int i) throws Throwable {
        int i2;
        zzatg zzatgVar;
        zzauq zzauqVar;
        zzmR();
        zzJW();
        int i3 = Build.VERSION.SDK_INT;
        if (this.zzbsy) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!zzLM()) {
            return arrayList;
        }
        int i4 = 5;
        int i5 = 0;
        while (i5 < 5) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    if (writableDatabase == null) {
                        this.zzbsy = true;
                        if (writableDatabase != null) {
                            writableDatabase.close();
                        }
                        return null;
                    }
                    try {
                        writableDatabase.beginTransaction();
                        Cursor cursorQuery = writableDatabase.query("messages", new String[]{"rowid", "type", "entry"}, null, null, null, null, "rowid asc", Integer.toString(i));
                        long j = -1;
                        while (cursorQuery.moveToNext()) {
                            long j2 = cursorQuery.getLong(0);
                            int i6 = cursorQuery.getInt(1);
                            byte[] blob = cursorQuery.getBlob(2);
                            if (i6 == 0) {
                                Parcel parcelObtain = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain.unmarshall(blob, 0, blob.length);
                                        parcelObtain.setDataPosition(0);
                                        zzatq zzatqVar = (zzatq) zzatq.CREATOR.createFromParcel(parcelObtain);
                                        parcelObtain.recycle();
                                        if (zzatqVar != null) {
                                            arrayList.add(zzatqVar);
                                        }
                                    } catch (Throwable th) {
                                        parcelObtain.recycle();
                                        throw th;
                                    }
                                } catch (zzb.zza e) {
                                    zzKl().zzLY().log("Failed to load event from local database");
                                    parcelObtain.recycle();
                                    j = j2;
                                }
                            } else if (i6 == 1) {
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                        parcelObtain2.setDataPosition(0);
                                        zzauqVar = (zzauq) zzauq.CREATOR.createFromParcel(parcelObtain2);
                                        parcelObtain2.recycle();
                                    } catch (Throwable th2) {
                                        parcelObtain2.recycle();
                                        throw th2;
                                    }
                                } catch (zzb.zza e2) {
                                    zzKl().zzLY().log("Failed to load user property from local database");
                                    parcelObtain2.recycle();
                                    zzauqVar = null;
                                }
                                if (zzauqVar != null) {
                                    arrayList.add(zzauqVar);
                                }
                            } else if (i6 == 2) {
                                Parcel parcelObtain3 = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain3.unmarshall(blob, 0, blob.length);
                                        parcelObtain3.setDataPosition(0);
                                        zzatgVar = (zzatg) zzatg.CREATOR.createFromParcel(parcelObtain3);
                                        parcelObtain3.recycle();
                                    } catch (zzb.zza e3) {
                                        zzKl().zzLY().log("Failed to load user property from local database");
                                        parcelObtain3.recycle();
                                        zzatgVar = null;
                                    }
                                    if (zzatgVar != null) {
                                        arrayList.add(zzatgVar);
                                    }
                                } catch (Throwable th3) {
                                    parcelObtain3.recycle();
                                    throw th3;
                                }
                            } else {
                                zzKl().zzLY().log("Unknown record type in local database");
                            }
                            j = j2;
                        }
                        cursorQuery.close();
                        if (writableDatabase.delete("messages", "rowid <= ?", new String[]{Long.toString(j)}) < arrayList.size()) {
                            zzKl().zzLY().log("Fewer entries removed from local database than expected");
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        if (writableDatabase != null) {
                            writableDatabase.close();
                        }
                        return arrayList;
                    } catch (SQLiteFullException e4) {
                        sQLiteDatabase = writableDatabase;
                        e = e4;
                        zzKl().zzLY().zzj("Error reading entries from local database", e);
                        this.zzbsy = true;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                            i2 = i4;
                        } else {
                            i2 = i4;
                        }
                        i5++;
                        i4 = i2;
                    } catch (SQLiteException e5) {
                        sQLiteDatabase = writableDatabase;
                        e = e5;
                        if (Build.VERSION.SDK_INT < 11 || !(e instanceof SQLiteDatabaseLockedException)) {
                            if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                            zzKl().zzLY().zzj("Error reading entries from local database", e);
                            this.zzbsy = true;
                            i2 = i4;
                        } else {
                            SystemClock.sleep(i4);
                            i2 = i4 + 20;
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i5++;
                        i4 = i2;
                    } catch (Throwable th4) {
                        sQLiteDatabase = writableDatabase;
                        th = th4;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (SQLiteFullException e6) {
                e = e6;
            } catch (SQLiteException e7) {
                e = e7;
            }
        }
        zzKl().zzMa().log("Failed to read events from database in reasonable time");
        return null;
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    String zzow() {
        return zzKn().zzLf();
    }
}
