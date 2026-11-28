package rrrrrr;

import android.os.Parcel;
import android.os.Parcelable;
import com.immersion.hapticmediasdk.models.HapticFileInformation;

public class rrrcrr implements Parcelable.Creator {
    @Override
    public HapticFileInformation createFromParcel(Parcel parcel) {
        return new HapticFileInformation(parcel);
    }

    @Override
    public HapticFileInformation[] newArray(int i) {
        return new HapticFileInformation[i];
    }
}
