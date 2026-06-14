package com.android.billingclient.api;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6134c;

    /* synthetic */ zzc(JSONObject jSONObject, zzd zzdVar) {
        this.f6132a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f6133b = jSONObject.optString(C3411b4.i.f36666m);
        String strOptString = jSONObject.optString("offerToken");
        this.f6134c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return this.f6132a.equals(zzcVar.f6132a) && this.f6133b.equals(zzcVar.f6133b) && Objects.equals(this.f6134c, zzcVar.f6134c);
    }

    public final int hashCode() {
        return Objects.hash(this.f6132a, this.f6133b, this.f6134c);
    }

    public final String toString() {
        return String.format("{id: %s, type: %s, offer token: %s}", this.f6132a, this.f6133b, this.f6134c);
    }
}
