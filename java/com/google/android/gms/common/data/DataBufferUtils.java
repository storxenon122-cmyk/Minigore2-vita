package com.google.android.gms.common.data;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

public final class DataBufferUtils {
    private DataBufferUtils() {
    }

    public static <T, E extends Freezable<T>> ArrayList freezeAndClose(DataBuffer dataBuffer) {
        ArrayList arrayList = new ArrayList(dataBuffer.getCount());
        try {
            Iterator it = dataBuffer.iterator();
            while (it.hasNext()) {
                arrayList.add(((Freezable) it.next()).freeze());
            }
            dataBuffer.close();
            return arrayList;
        } catch (Throwable th) {
            dataBuffer.close();
            throw th;
        }
    }

    public static boolean hasData(DataBuffer dataBuffer) {
        return dataBuffer != null && dataBuffer.getCount() > 0;
    }

    public static boolean hasNextPage(DataBuffer dataBuffer) {
        Bundle bundleZzxf = dataBuffer.zzxf();
        return (bundleZzxf == null || bundleZzxf.getString("next_page_token") == null) ? false : true;
    }

    public static boolean hasPrevPage(DataBuffer dataBuffer) {
        Bundle bundleZzxf = dataBuffer.zzxf();
        return (bundleZzxf == null || bundleZzxf.getString("prev_page_token") == null) ? false : true;
    }
}
