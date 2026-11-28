package com.google.android.gms.location;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import java.util.Collections;
import java.util.List;

public class ActivityRecognitionResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = new zzc();
    Bundle extras;
    List zzbjq;
    long zzbjr;
    long zzbjs;
    int zzbjt;

    public ActivityRecognitionResult(DetectedActivity detectedActivity, long j, long j2) {
        this(detectedActivity, j, j2, 0, (Bundle) null);
    }

    public ActivityRecognitionResult(DetectedActivity detectedActivity, long j, long j2, int i, Bundle bundle) {
        this(Collections.singletonList(detectedActivity), j, j2, i, bundle);
    }

    public ActivityRecognitionResult(List list, long j, long j2) {
        this(list, j, j2, 0, (Bundle) null);
    }

    public ActivityRecognitionResult(List list, long j, long j2, int i, Bundle bundle) {
        zzac.zzb(list != null && list.size() > 0, "Must have at least 1 detected activity");
        zzac.zzb(j > 0 && j2 > 0, "Must set times");
        this.zzbjq = list;
        this.zzbjr = j;
        this.zzbjs = j2;
        this.zzbjt = i;
        this.extras = bundle;
    }

    public static ActivityRecognitionResult extractResult(Intent intent) {
        ActivityRecognitionResult activityRecognitionResultZzu = zzu(intent);
        if (activityRecognitionResultZzu != null) {
            return activityRecognitionResultZzu;
        }
        List listZzw = zzw(intent);
        if (listZzw == null || listZzw.isEmpty()) {
            return null;
        }
        return (ActivityRecognitionResult) listZzw.get(listZzw.size() - 1);
    }

    public static boolean hasResult(Intent intent) {
        if (intent == null) {
            return false;
        }
        if (zzt(intent)) {
            return true;
        }
        List listZzw = zzw(intent);
        return (listZzw == null || listZzw.isEmpty()) ? false : true;
    }

    private static boolean zzc(Bundle bundle, Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return true;
        }
        if ((bundle == null && bundle2 != null) || (bundle != null && bundle2 == null)) {
            return false;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            if (bundle.get(str) == null) {
                if (bundle2.get(str) != null) {
                    return false;
                }
            } else if (bundle.get(str) instanceof Bundle) {
                if (!zzc(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else if (!bundle.get(str).equals(bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzt(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
    }

    private static ActivityRecognitionResult zzu(Intent intent) {
        if (!hasResult(intent)) {
            return null;
        }
        Object obj = intent.getExtras().get("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT");
        if (obj instanceof byte[]) {
            return (ActivityRecognitionResult) com.google.android.gms.common.internal.safeparcel.zzd.zza((byte[]) obj, CREATOR);
        }
        if (obj instanceof ActivityRecognitionResult) {
            return (ActivityRecognitionResult) obj;
        }
        return null;
    }

    public static boolean zzv(@Nullable Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST");
    }

    @Nullable
    public static List zzw(Intent intent) {
        if (zzv(intent)) {
            return com.google.android.gms.common.internal.safeparcel.zzd.zzb(intent, "com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST", CREATOR);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
        return this.zzbjr == activityRecognitionResult.zzbjr && this.zzbjs == activityRecognitionResult.zzbjs && this.zzbjt == activityRecognitionResult.zzbjt && zzaa.equal(this.zzbjq, activityRecognitionResult.zzbjq) && zzc(this.extras, activityRecognitionResult.extras);
    }

    public int getActivityConfidence(int i) {
        for (DetectedActivity detectedActivity : this.zzbjq) {
            if (detectedActivity.getType() == i) {
                return detectedActivity.getConfidence();
            }
        }
        return 0;
    }

    public long getElapsedRealtimeMillis() {
        return this.zzbjs;
    }

    public DetectedActivity getMostProbableActivity() {
        return (DetectedActivity) this.zzbjq.get(0);
    }

    public List getProbableActivities() {
        return this.zzbjq;
    }

    public long getTime() {
        return this.zzbjr;
    }

    public int hashCode() {
        return zzaa.hashCode(Long.valueOf(this.zzbjr), Long.valueOf(this.zzbjs), Integer.valueOf(this.zzbjt), this.zzbjq, this.extras);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zzbjq);
        long j = this.zzbjr;
        return new StringBuilder(String.valueOf(strValueOf).length() + 124).append("ActivityRecognitionResult [probableActivities=").append(strValueOf).append(", timeMillis=").append(j).append(", elapsedRealtimeMillis=").append(this.zzbjs).append("]").toString();
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
