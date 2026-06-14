package io.bidmachine;

import android.location.Location;
import androidx.annotation.Nullable;
import io.bidmachine.utils.Gender;
import java.util.Calendar;

/* JADX INFO: loaded from: classes9.dex */
class t5 implements b9.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b9.d f64779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TargetingParams f64780b;

    t5(b9.d dVar, TargetingParams targetingParams) {
        this.f64779a = dVar;
        this.f64780b = targetingParams;
    }

    @Override // b9.o
    @Nullable
    public String getCity() {
        if (this.f64779a.canSendGeoPosition()) {
            return this.f64780b.getCity();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public String getCountry() {
        if (this.f64779a.canSendGeoPosition()) {
            return this.f64780b.getCountry();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public Location getDeviceLocation() {
        if (this.f64779a.canSendGeoPosition()) {
            return this.f64780b.getDeviceLocation();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public Gender getGender() {
        if (this.f64779a.canSendUserInfo()) {
            return this.f64780b.getGender();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public String[] getKeywords() {
        if (this.f64779a.canSendUserInfo()) {
            return this.f64780b.getKeywords();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public String getStoreUrl() {
        return this.f64780b.getStoreUrl();
    }

    @Override // b9.o
    @Nullable
    public Integer getUserAge() {
        Integer userBirthdayYear = getUserBirthdayYear();
        if (userBirthdayYear != null) {
            return Integer.valueOf(Calendar.getInstance().get(1) - userBirthdayYear.intValue());
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public Integer getUserBirthdayYear() {
        if (this.f64779a.canSendUserInfo()) {
            return this.f64780b.getBirthdayYear();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public String getUserId() {
        if (this.f64779a.canSendUserInfo()) {
            return this.f64780b.getUserId();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public String getZip() {
        if (this.f64779a.canSendGeoPosition()) {
            return this.f64780b.getZip();
        }
        return null;
    }

    @Override // b9.o
    @Nullable
    public Boolean isPaid() {
        return this.f64780b.getPaid();
    }
}
