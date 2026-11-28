package com.google.android.gms.internal;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class zzsk extends zzsa {
    private volatile String zzadh;
    private Future zzaeS;

    class 1 implements Callable<String> {
        1() {
        }

        @Override
        public String call() throws Exception {
            return zzsk.this.zzoS();
        }
    }

    class 2 implements Callable<String> {
        2() {
        }

        @Override
        public String call() throws Exception {
            return zzsk.zza(zzsk.this);
        }
    }

    protected zzsk(zzsc zzscVar) {
        super(zzscVar);
    }

    static String zza(zzsk zzskVar) {
        return zzskVar.zzoT();
    }

    private String zzoT() {
        String strZzoU = zzoU();
        try {
            return !zzx(zznU().getContext(), strZzoU) ? "0" : strZzoU;
        } catch (Exception e) {
            zze("Error saving clientId file", e);
            return "0";
        }
    }

    private boolean zzx(Context context, String str) {
        boolean z = false;
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzdk("ClientId should be saved from worker thread");
        FileOutputStream fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        fileOutputStreamOpenFileOutput = 0;
        try {
            try {
                try {
                    zza("Storing clientId", str);
                    fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
                    fileOutputStreamOpenFileOutput.write(str.getBytes());
                    if (fileOutputStreamOpenFileOutput != 0) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e) {
                            zze("Failed to close clientId writing stream", e);
                        }
                    }
                    z = true;
                    fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                } catch (Throwable th) {
                    if (fileOutputStreamOpenFileOutput != 0) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e2) {
                            zze("Failed to close clientId writing stream", e2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                zze("Error writing to clientId file", e3);
                fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                if (fileOutputStreamOpenFileOutput != 0) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                        fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                    } catch (IOException e4) {
                        zze("Failed to close clientId writing stream", e4);
                        fileOutputStreamOpenFileOutput = "Failed to close clientId writing stream";
                    }
                }
            }
        } catch (FileNotFoundException e5) {
            zze("Error creating clientId file", e5);
            fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
            if (fileOutputStreamOpenFileOutput != 0) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                    fileOutputStreamOpenFileOutput = fileOutputStreamOpenFileOutput;
                } catch (IOException e6) {
                    zze("Failed to close clientId writing stream", e6);
                    fileOutputStreamOpenFileOutput = "Failed to close clientId writing stream";
                }
            }
        }
        return z;
    }

    protected java.lang.String zzap(android.content.Context r7) {
        throw new UnsupportedOperationException("Method not generated: com.google.android.gms.internal.zzsk.zzap(android.content.Context):java.lang.String");
    }

    @Override
    protected void zzmS() {
    }

    public String zzoQ() {
        String str;
        zzob();
        synchronized (this) {
            if (this.zzadh == null) {
                this.zzaeS = zznU().zzc(new 1());
            }
            if (this.zzaeS != null) {
                try {
                    this.zzadh = (String) this.zzaeS.get();
                } catch (InterruptedException e) {
                    zzd("ClientId loading or generation was interrupted", e);
                    this.zzadh = "0";
                } catch (ExecutionException e2) {
                    zze("Failed to load or generate client id", e2);
                    this.zzadh = "0";
                }
                if (this.zzadh == null) {
                    this.zzadh = "0";
                }
                zza("Loaded clientId", this.zzadh);
                this.zzaeS = null;
                str = this.zzadh;
            } else {
                str = this.zzadh;
            }
            throw th;
        }
        return str;
    }

    String zzoR() {
        synchronized (this) {
            this.zzadh = null;
            this.zzaeS = zznU().zzc(new 2());
        }
        return zzoQ();
    }

    String zzoS() {
        String strZzap = zzap(zznU().getContext());
        return strZzap == null ? zzoT() : strZzap;
    }

    protected String zzoU() {
        return UUID.randomUUID().toString().toLowerCase();
    }
}
