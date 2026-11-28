package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class zzbg extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.JOINER.toString();
    private static final String zzbGf = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzbGx = com.google.android.gms.internal.zzai.ITEM_SEPARATOR.toString();
    private static final String zzbGy = com.google.android.gms.internal.zzai.KEY_VALUE_SEPARATOR.toString();
    private static final String zzbGz = com.google.android.gms.internal.zzai.ESCAPE.toString();

    private enum zza {
        NONE,
        URL,
        BACKSLASH
    }

    public zzbg() {
        super(ID, zzbGf);
    }

    private String zza(String str, zza zzaVar, Set set) {
        switch (zzaVar) {
            case URL:
                try {
                    return zzdp.zzhD(str);
                } catch (UnsupportedEncodingException e) {
                    zzbo.zzb("Joiner: unsupported encoding", e);
                    return str;
                }
            case BACKSLASH:
                String strReplace = str.replace("\\", "\\\\");
                Iterator it = set.iterator();
                while (true) {
                    String str2 = strReplace;
                    if (!it.hasNext()) {
                        return str2;
                    }
                    String string = ((Character) it.next()).toString();
                    String strValueOf = String.valueOf(string);
                    strReplace = str2.replace(string, strValueOf.length() != 0 ? "\\".concat(strValueOf) : new String("\\"));
                }
                break;
            default:
                return str;
        }
    }

    private void zza(StringBuilder sb, String str, zza zzaVar, Set set) {
        sb.append(zza(str, zzaVar, set));
    }

    private void zza(Set set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        HashSet hashSet;
        zza zzaVar;
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbGf);
        if (zzaVar2 == null) {
            return zzdl.zzRR();
        }
        zzak.zza zzaVar3 = (zzak.zza) map.get(zzbGx);
        String strZze = zzaVar3 != null ? zzdl.zze(zzaVar3) : "";
        zzak.zza zzaVar4 = (zzak.zza) map.get(zzbGy);
        String strZze2 = zzaVar4 != null ? zzdl.zze(zzaVar4) : "=";
        zza zzaVar5 = zza.NONE;
        zzak.zza zzaVar6 = (zzak.zza) map.get(zzbGz);
        if (zzaVar6 != null) {
            String strZze3 = zzdl.zze(zzaVar6);
            if ("url".equals(strZze3)) {
                zzaVar = zza.URL;
                hashSet = null;
            } else {
                if (!"backslash".equals(strZze3)) {
                    String strValueOf = String.valueOf(strZze3);
                    zzbo.e(strValueOf.length() != 0 ? "Joiner: unsupported escape type: ".concat(strValueOf) : new String("Joiner: unsupported escape type: "));
                    return zzdl.zzRR();
                }
                zzaVar = zza.BACKSLASH;
                hashSet = new HashSet();
                zza(hashSet, strZze);
                zza(hashSet, strZze2);
                hashSet.remove('\\');
            }
        } else {
            hashSet = null;
            zzaVar = zzaVar5;
        }
        StringBuilder sb = new StringBuilder();
        switch (zzaVar2.type) {
            case 2:
                boolean z = true;
                zzak.zza[] zzaVarArr = zzaVar2.zzlu;
                int length = zzaVarArr.length;
                int i = 0;
                while (i < length) {
                    zzak.zza zzaVar7 = zzaVarArr[i];
                    if (!z) {
                        sb.append(strZze);
                    }
                    zza(sb, zzdl.zze(zzaVar7), zzaVar, hashSet);
                    i++;
                    z = false;
                }
                break;
            case 3:
                for (int i2 = 0; i2 < zzaVar2.zzlv.length; i2++) {
                    if (i2 > 0) {
                        sb.append(strZze);
                    }
                    String strZze4 = zzdl.zze(zzaVar2.zzlv[i2]);
                    String strZze5 = zzdl.zze(zzaVar2.zzlw[i2]);
                    zza(sb, strZze4, zzaVar, hashSet);
                    sb.append(strZze2);
                    zza(sb, strZze5, zzaVar, hashSet);
                }
                break;
            default:
                zza(sb, zzdl.zze(zzaVar2), zzaVar, hashSet);
                break;
        }
        return zzdl.zzR(sb.toString());
    }
}
