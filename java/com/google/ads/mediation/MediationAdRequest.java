package com.google.ads.mediation;

import android.location.Location;
import com.google.ads.AdRequest;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

@Deprecated
public class MediationAdRequest {
    private final Date zzcR;
    private final AdRequest.Gender zzcS;
    private final Set zzcT;
    private final boolean zzcU;
    private final Location zzcV;

    public MediationAdRequest(Date date, AdRequest.Gender gender, Set set, boolean z, Location location) {
        this.zzcR = date;
        this.zzcS = gender;
        this.zzcT = set;
        this.zzcU = z;
        this.zzcV = location;
    }

    public Integer getAgeInYears() {
        if (this.zzcR == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(this.zzcR);
        Integer numValueOf = Integer.valueOf(calendar2.get(1) - calendar.get(1));
        return (calendar2.get(2) < calendar.get(2) || (calendar2.get(2) == calendar.get(2) && calendar2.get(5) < calendar.get(5))) ? Integer.valueOf(numValueOf.intValue() - 1) : numValueOf;
    }

    public Date getBirthday() {
        return this.zzcR;
    }

    public AdRequest.Gender getGender() {
        return this.zzcS;
    }

    public Set getKeywords() {
        return this.zzcT;
    }

    public Location getLocation() {
        return this.zzcV;
    }

    public boolean isTesting() {
        return this.zzcU;
    }
}
