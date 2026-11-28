package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class gt {
    public static final gt a = new gt();
    public Context b;
    public SharedPreferences c = null;
    public SharedPreferences d = null;
    ExecutorService e = new ThreadPoolExecutor(0, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private File f;

    static Context a(gt gtVar) {
        return gtVar.b;
    }

    static void b(gt gtVar) {
        gtVar.c();
    }

    static SharedPreferences c(gt gtVar) {
        return gtVar.c;
    }

    private gt() {
    }

    public static boolean a(long j) {
        return j >= 3600;
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            if (gt.a(gt.this) != null) {
                gt.b(gt.this);
            }
        }
    }

    public final void a() {
        this.e.submit(new 1());
    }

    public final File a(URL url) {
        if (this.b == null) {
            return null;
        }
        synchronized (this) {
            String strB = b(url);
            File fileA = a(strB);
            if (!fileA.exists()) {
                return null;
            }
            long jB = y.b();
            long j = this.c.getLong(strB, 0L);
            if (j >= jB) {
                Object[] objArr = {strB, url};
                return fileA;
            }
            Object[] objArr2 = {strB, Long.valueOf(jB), Long.valueOf(j)};
            if (j != 0) {
                this.c.edit().remove(strB).commit();
                this.d.edit().remove(strB).commit();
            }
            fileA.delete();
            return null;
        }
    }

    final class 2 implements Runnable {
        final URL a;
        final InputStream b;
        final long c;

        2(URL url, InputStream inputStream, long j) {
            this.a = url;
            this.b = inputStream;
            this.c = j;
        }

        @Override
        public final void run() {
            ?? r5;
            int i = 1;
            i = 1;
            i = 1;
            i = 1;
            ?? r52 = 0;
            r52 = 0;
            r52 = 0;
            r52 = 0;
            try {
                File fileCreateTempFile = File.createTempFile("tj_", null, gt.this.b());
                if (fileCreateTempFile == null) {
                    new Object[1][0] = this.a;
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        da.a(this.b, fileOutputStream);
                        fileOutputStream.close();
                        long j = this.c;
                        i = 1000;
                        long jB = ((j <= 604800 ? j : 604800L) * 1000) + y.b();
                        synchronized (gt.this) {
                            String strB = gt.this.b(this.a);
                            boolean zRenameTo = fileCreateTempFile.renameTo(gt.this.a(strB));
                            r5 = zRenameTo;
                            if (zRenameTo) {
                                SharedPreferences.Editor editorEdit = gt.c(gt.this).edit();
                                editorEdit.putLong(strB, jB).commit();
                                Object[] objArr = {fileCreateTempFile, strB, this.a};
                                r5 = editorEdit;
                            }
                        }
                        r52 = r5;
                    } catch (IOException e) {
                        new Object[1][0] = this.a;
                    }
                }
            } catch (FileNotFoundException e2) {
                new Object[i][r52] = this.a;
            } catch (IOException e3) {
                new Object[i][r52] = this.a;
            }
        }
    }

    final synchronized String b(URL url) {
        String str;
        String str2;
        String string = url.toString();
        str = new String(if.a(cm.a(string.getBytes())));
        String string2 = this.d.getString(str, null);
        if (string2 == null) {
            this.d.edit().putString(str, string).commit();
        } else if (!string2.equals(string)) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                str2 = str + "_" + i2;
                String string3 = this.d.getString(str2, null);
                if (string3 == null || string3.equals(string)) {
                    break;
                }
                i = i2;
            }
            this.d.edit().putString(str2, string).commit();
            str = str2;
        }
        return str;
    }

    final File b() {
        File file = this.f;
        if (file == null) {
            file = new File(this.b.getCacheDir(), "tapjoy_mm_cache");
            this.f = file;
        }
        if (!file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    final File a(String str) {
        return new File(b(), str);
    }

    private synchronized void c() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        synchronized (this) {
            long jB = y.b();
            File[] fileArrListFiles = b().listFiles();
            HashMap map = new HashMap();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    map.put(file.getName(), file);
                }
            }
            SharedPreferences.Editor editorEdit = this.c.edit();
            SharedPreferences.Editor editorEdit2 = this.d.edit();
            HashMap map2 = new HashMap(this.c.getAll());
            HashMap map3 = new HashMap(this.d.getAll());
            Iterator it = map2.entrySet().iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                if (map3.containsKey(str)) {
                    z2 = z4;
                } else {
                    it.remove();
                    editorEdit.remove(str);
                    new Object[1][0] = str;
                    z2 = true;
                }
                z4 = z2;
            }
            Iterator it2 = map3.entrySet().iterator();
            while (it2.hasNext()) {
                String str2 = (String) ((Map.Entry) it2.next()).getKey();
                if (map2.containsKey(str2)) {
                    z = z4;
                } else {
                    it2.remove();
                    editorEdit2.remove(str2);
                    new Object[1][0] = str2;
                    z = true;
                }
                z4 = z;
            }
            Iterator it3 = map2.entrySet().iterator();
            boolean z5 = z4;
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                String str3 = (String) entry.getKey();
                if (((Long) entry.getValue()).longValue() < jB) {
                    it3.remove();
                    editorEdit.remove(str3);
                    editorEdit2.remove(str3);
                    z5 = true;
                } else {
                    map.remove(str3);
                }
            }
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                File file2 = (File) ((Map.Entry) it4.next()).getValue();
                file2.delete();
                new Object[1][0] = file2;
            }
            if (map2.size() > 30) {
                int size = map2.size() - 30;
                LinkedList linkedList = new LinkedList(map2.entrySet());
                Collections.sort(linkedList, new 3());
                Iterator it5 = linkedList.iterator();
                for (int i = 0; i < size && it5.hasNext(); i++) {
                    Map.Entry entry2 = (Map.Entry) it5.next();
                    String str4 = (String) entry2.getKey();
                    Long l = (Long) entry2.getValue();
                    editorEdit.remove(str4);
                    editorEdit2.remove(str4);
                    File fileA = a(str4);
                    fileA.delete();
                    Object[] objArr = {fileA, l};
                }
            } else {
                z3 = z5;
            }
            if (z3) {
                editorEdit.commit();
                editorEdit2.commit();
            }
        }
    }

    final class 3 implements Comparator {
        3() {
        }

        @Override
        public final int compare(Object obj, Object obj2) {
            return ((Long) ((Map.Entry) obj).getValue()).compareTo((Long) ((Map.Entry) obj2).getValue());
        }
    }
}
