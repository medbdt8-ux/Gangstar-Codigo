package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class z0 implements b9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f65099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f65100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f65101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f65102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f65103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f65104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f65105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f65106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f65107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CreativeFormat f65108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f65109k;

    z0(AdsType adsType, Response.Seatbid seatbid, Response.Seatbid.Bid bid, Ad ad2, NetworkAdapter networkAdapter, AdExtension adExtension) {
        this.f65099a = bid.getId();
        this.f65100b = seatbid.getSeat();
        this.f65101c = bid.getPrice();
        this.f65102d = bid.getDeal();
        this.f65103e = ad2.getId();
        this.f65104f = bid.getCid();
        if (ad2.getAdomainCount() > 0) {
            this.f65105g = (String[]) ad2.getAdomainList().toArray(new String[0]);
        } else {
            this.f65105g = null;
        }
        this.f65109k = b(adExtension);
        this.f65106h = networkAdapter.getKey();
        this.f65107i = a(adsType.obtainHeaderBiddingAd(ad2));
        this.f65108j = c(ad2);
    }

    private Map b(AdExtension adExtension) {
        HashMap map = new HashMap();
        if (adExtension != null) {
            try {
                map.putAll(adExtension.getCustomParamsMap());
            } catch (Exception unused) {
            }
        }
        return map;
    }

    static CreativeFormat c(Ad ad2) {
        if (!ad2.hasDisplay()) {
            if (ad2.hasVideo()) {
                return CreativeFormat.Video;
            }
            return null;
        }
        Ad.Display display = ad2.getDisplay();
        if (display.hasBanner() || !TextUtils.isEmpty(display.getAdm())) {
            return CreativeFormat.Banner;
        }
        if (display.hasNative()) {
            return CreativeFormat.Native;
        }
        return null;
    }

    Map a(HeaderBiddingAd headerBiddingAd) {
        Map<String, String> clientParamsMap;
        HashMap map = new HashMap();
        if (headerBiddingAd != null && (clientParamsMap = headerBiddingAd.getClientParamsMap()) != null) {
            map.putAll(clientParamsMap);
        }
        return map;
    }

    @Override // b9.c
    @Nullable
    public String[] getAdDomains() {
        return this.f65105g;
    }

    @Override // b9.c
    @Nullable
    public String getCid() {
        return this.f65104f;
    }

    @Override // b9.c
    @Nullable
    public CreativeFormat getCreativeFormat() {
        return this.f65108j;
    }

    @Override // b9.c
    @NonNull
    public String getCreativeId() {
        return this.f65103e;
    }

    @Override // b9.c
    @NonNull
    public Map<String, String> getCustomParams() {
        return this.f65109k;
    }

    @Override // b9.c
    @Nullable
    public String getDeal() {
        return this.f65102d;
    }

    @Override // b9.c
    @Nullable
    public String getDemandSource() {
        return this.f65100b;
    }

    @Override // b9.c
    @NonNull
    public String getId() {
        return this.f65099a;
    }

    @Override // b9.c
    @NonNull
    public String getNetworkKey() {
        return this.f65106h;
    }

    @Override // b9.c
    @NonNull
    public Map<String, String> getNetworkParams() {
        return this.f65107i;
    }

    @Override // b9.c
    public double getPrice() {
        return this.f65101c;
    }

    @NonNull
    public String toString() {
        return "id=" + this.f65099a + ", demandSource=" + this.f65100b + ", price=" + this.f65101c + ", creativeId=" + this.f65103e + ", cid=" + this.f65104f;
    }
}
