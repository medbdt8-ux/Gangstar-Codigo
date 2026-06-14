package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f55601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f55602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f55603d;

    public s(@NonNull String str, float f10, float f11, @NonNull Map<String, String> map) {
        this.f55600a = str;
        this.f55601b = f10;
        this.f55602c = f11;
        this.f55603d = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return this.f55600a.equals(sVar.f55600a) && Float.compare(sVar.f55601b, this.f55601b) == 0 && Float.compare(sVar.f55602c, this.f55602c) == 0;
    }

    @NonNull
    public String getAdUnitId() {
        return this.f55600a;
    }

    @NonNull
    public Map<String, String> getCustomTargeting() {
        return this.f55603d;
    }

    public float getPrice() {
        return this.f55602c;
    }

    public float getScore() {
        return this.f55601b;
    }

    public int hashCode() {
        return (((this.f55600a.hashCode() * 31) + Float.floatToIntBits(this.f55601b)) * 31) + Float.floatToIntBits(this.f55602c);
    }

    @NonNull
    public String toString() {
        return "adUnitId - " + this.f55600a + ", score - " + this.f55601b + ", price - " + this.f55602c;
    }
}
