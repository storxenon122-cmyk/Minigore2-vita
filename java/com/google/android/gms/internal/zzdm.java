package com.google.android.gms.internal;

import com.google.android.gms.internal.zzdh;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

@zzme
public class zzdm {
    private final boolean zzyA = false;
    private final int zzyB;
    private final int zzyC;
    private final int zzyo;
    private final zzdg zzyq;
    private String zzyy;
    private String zzyz;

    public class zza implements Comparator<zzdf> {
        public zza(zzdm zzdmVar) {
        }

        @Override
        public int compare(zzdf zzdfVar, zzdf zzdfVar2) {
            if (zzdfVar.zzep() < zzdfVar2.zzep()) {
                return -1;
            }
            if (zzdfVar.zzep() > zzdfVar2.zzep()) {
                return 1;
            }
            if (zzdfVar.zzeo() < zzdfVar2.zzeo()) {
                return -1;
            }
            if (zzdfVar.zzeo() > zzdfVar2.zzeo()) {
                return 1;
            }
            float fZzer = (zzdfVar.zzer() - zzdfVar.zzep()) * (zzdfVar.zzeq() - zzdfVar.zzeo());
            float fZzer2 = (zzdfVar2.zzer() - zzdfVar2.zzep()) * (zzdfVar2.zzeq() - zzdfVar2.zzeo());
            if (fZzer <= fZzer2) {
                return fZzer < fZzer2 ? 1 : 0;
            }
            return -1;
        }
    }

    public zzdm(int i, int i2, int i3) {
        this.zzyo = i;
        if (i2 > 64 || i2 < 0) {
            this.zzyB = 64;
        } else {
            this.zzyB = i2;
        }
        if (i3 < 1) {
            this.zzyC = 1;
        } else {
            this.zzyC = i3;
        }
        this.zzyq = new zzdl(this.zzyB);
    }

    String zza(String str, char c) {
        StringBuilder sb = new StringBuilder(str);
        boolean z = false;
        int i = 1;
        while (i + 2 <= sb.length()) {
            if (sb.charAt(i) == '\'') {
                if (sb.charAt(i - 1) == c || !((sb.charAt(i + 1) == 's' || sb.charAt(i + 1) == 'S') && (i + 2 == sb.length() || sb.charAt(i + 2) == c))) {
                    sb.setCharAt(i, c);
                } else {
                    sb.insert(i, c);
                    i += 2;
                }
                z = true;
            }
            i++;
        }
        if (z) {
            return sb.toString();
        }
        return null;
    }

    public String zza(ArrayList arrayList, ArrayList arrayList2) {
        Collections.sort(arrayList2, new zza(this));
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= arrayList2.size() || !zza(Normalizer.normalize((CharSequence) arrayList.get(((zzdf) arrayList2.get(i2)).zzes()), Normalizer.Form.NFKC).toLowerCase(Locale.US), hashSet)) {
                break;
            }
            i = i2 + 1;
        }
        zzdh.zza zzaVar = new zzdh.zza();
        this.zzyy = "";
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                zzaVar.write(this.zzyq.zzF((String) it.next()));
            } catch (IOException e) {
                zzpk.zzb("Error while writing hash to byteStream", e);
            }
        }
        return zzaVar.toString();
    }

    boolean zza(String str, HashSet hashSet) {
        String strZza;
        boolean z;
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return true;
        }
        for (String str2 : strArrSplit) {
            if (str2.indexOf("'") == -1 || (strZza = zza(str2, ' ')) == null) {
                strZza = str2;
            } else {
                this.zzyz = strZza;
            }
            String[] strArrZzd = zzdi.zzd(strZza, true);
            if (strArrZzd.length >= this.zzyC) {
                for (int i = 0; i < strArrZzd.length; i++) {
                    String strConcat = "";
                    int i2 = 0;
                    while (true) {
                        if (i2 >= this.zzyC) {
                            z = true;
                            break;
                        }
                        if (i + i2 >= strArrZzd.length) {
                            z = false;
                            break;
                        }
                        if (i2 > 0) {
                            strConcat = String.valueOf(strConcat).concat(" ");
                        }
                        String strValueOf = String.valueOf(strConcat);
                        String strValueOf2 = String.valueOf(strArrZzd[i + i2]);
                        strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                        i2++;
                    }
                    if (!z) {
                        break;
                    }
                    hashSet.add(strConcat);
                    if (hashSet.size() >= this.zzyo) {
                        return false;
                    }
                }
                if (hashSet.size() >= this.zzyo) {
                    return false;
                }
            }
        }
        return true;
    }
}
