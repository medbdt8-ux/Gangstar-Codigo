package com.fyber.inneractive.sdk.measurement;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.model.vast.x;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements com.fyber.inneractive.sdk.response.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public URL f16045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16046b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16050f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f16047c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16051g = false;

    public final void a(x xVar, String str) {
        List arrayList = (List) this.f16047c.get(xVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f16047c.put(xVar, arrayList);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    public final boolean b() {
        String str;
        return this.f16051g && this.f16045a != null && ((str = this.f16046b) == null || (!TextUtils.isEmpty(str) && this.f16046b.equalsIgnoreCase(CampaignEx.KEY_OMID)));
    }

    public final String toString() {
        return "Verification{mJavaScriptResource=" + this.f16045a + ", mTrackingEvents=" + this.f16047c + ", mVerificationParameters='" + this.f16048d + "', mVendor='" + this.f16049e + "'}";
    }

    @Override // com.fyber.inneractive.sdk.response.i
    public final List a(x xVar) {
        HashMap map;
        if (xVar == null || (map = this.f16047c) == null) {
            return null;
        }
        return (List) map.get(xVar);
    }

    public final String a() {
        if (!this.f16051g) {
            return "JavaScriptResource = ";
        }
        if (TextUtils.isEmpty(this.f16046b)) {
            return "apiFramework = ";
        }
        if (!this.f16046b.equalsIgnoreCase(CampaignEx.KEY_OMID)) {
            return "apiFramework = " + this.f16046b;
        }
        return "JavaScriptResource_url = " + (TextUtils.isEmpty(this.f16050f) ? "" : this.f16050f);
    }
}
