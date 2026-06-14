package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdsFormat f55597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f55598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55599c;

    public r(@NonNull AdsFormat adsFormat, @NonNull List<s> list, int i10) {
        this.f55597a = adsFormat;
        this.f55599c = i10;
        this.f55598b = list;
    }

    @NonNull
    public AdsFormat getAdsFormat() {
        return this.f55597a;
    }

    public int getCacheSize() {
        return this.f55599c;
    }

    @NonNull
    public List<s> getGAMUnitDataList() {
        return this.f55598b;
    }
}
