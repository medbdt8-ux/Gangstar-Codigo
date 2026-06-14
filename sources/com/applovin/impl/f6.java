package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.d6;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f6 extends i5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final AtomicBoolean f7375o = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a3 f7376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f7377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f7378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a.InterfaceC0141a f7379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final WeakReference f7380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f7381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f7382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f7383n;

    private class b extends i5 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f7384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f7385h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final y2 f7386i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final List f7387j;

        class a extends i3 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MaxAdFormat f7389b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f7390c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a.InterfaceC0141a interfaceC0141a, MaxAdFormat maxAdFormat, String str) {
                super(interfaceC0141a);
                this.f7389b = maxAdFormat;
                this.f7390c = str;
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f7384g;
                com.applovin.impl.sdk.o unused = b.this.f7610c;
                if (com.applovin.impl.sdk.o.a()) {
                    b.this.f7610c.a(b.this.f7609b, "Ad failed to load in " + jElapsedRealtime + " ms for " + this.f7389b.getLabel() + " ad unit " + str + " with error: " + maxError);
                }
                b.this.b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.a(bVar.f7386i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (b.this.f7385h >= b.this.f7387j.size() - 1) {
                    f6.this.b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                } else {
                    b bVar2 = b.this;
                    b.this.f7608a.q0().a((i5) new b(bVar2.f7385h + 1, b.this.f7387j), d6.b.MEDIATION);
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
                b.this.b("loaded ad");
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.f7384g;
                com.applovin.impl.sdk.o unused = b.this.f7610c;
                if (com.applovin.impl.sdk.o.a()) {
                    b.this.f7610c.a(b.this.f7609b, "Ad loaded in " + jElapsedRealtime + "ms for " + this.f7389b.getLabel() + " ad unit " + this.f7390c);
                }
                y2 y2Var = (y2) maxAd;
                b.this.a(y2Var, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, jElapsedRealtime, null);
                int i10 = b.this.f7385h;
                while (true) {
                    i10++;
                    if (i10 >= b.this.f7387j.size()) {
                        f6.this.b(y2Var);
                        return;
                    } else {
                        b bVar = b.this;
                        bVar.a((y2) bVar.f7387j.get(i10), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str) {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strB = f6.this.f7376g.b();
            MaxAdFormat maxAdFormatA = f6.this.f7376g.a();
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Loading ad " + (this.f7385h + 1) + " of " + this.f7387j.size() + " from " + this.f7386i.c() + " for " + maxAdFormatA.getLabel() + " ad unit " + strB);
            }
            b("started to load ad");
            Context context = (Context) f6.this.f7380k.get();
            Activity activityU0 = context instanceof Activity ? (Activity) context : this.f7608a.u0();
            this.f7608a.a0().b(this.f7386i);
            this.f7608a.X().loadThirdPartyMediatedAd(strB, this.f7386i, activityU0, new a(f6.this.f7379j, maxAdFormatA, strB));
        }

        private b(int i10, List list) {
            super(f6.this.f7609b, f6.this.f7608a, f6.this.f7376g.b());
            this.f7384g = SystemClock.elapsedRealtime();
            this.f7385h = i10;
            this.f7386i = (y2) list.get(i10);
            this.f7387j = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(y2 y2Var, MaxNetworkResponseInfo.AdLoadState adLoadState, long j10, MaxError maxError) {
            f6.this.f7383n.add(new MaxNetworkResponseInfoImpl(adLoadState, w3.a(y2Var.b()), y2Var.E(), y2Var.W(), j10, y2Var.B(), maxError));
        }
    }

    public f6(a3 a3Var, JSONObject jSONObject, Context context, com.applovin.impl.sdk.k kVar, a.InterfaceC0141a interfaceC0141a) {
        super("TaskProcessMediationWaterfall", kVar, a3Var.b());
        this.f7376g = a3Var;
        this.f7377h = jSONObject;
        this.f7379j = interfaceC0141a;
        this.f7380k = new WeakReference(context);
        this.f7381l = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, new JSONArray());
        this.f7378i = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            this.f7378i.add(y2.a(a3Var, JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) null), jSONObject, kVar));
        }
        this.f7383n = new ArrayList(this.f7378i.size());
    }

    @Override // java.lang.Runnable
    public void run() {
        final MaxErrorImpl maxErrorImpl;
        this.f7382m = SystemClock.elapsedRealtime();
        int i10 = 0;
        if (this.f7377h.optBoolean("is_testing", false) && !this.f7608a.s0().c() && f7375o.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ra
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8892a.e();
                }
            });
        }
        String strB = this.f7376g.b();
        MaxAdFormat maxAdFormatA = this.f7376g.a();
        if (this.f7378i.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7610c.a(this.f7609b, "Starting waterfall for " + maxAdFormatA.getLabel() + " ad unit " + strB + " with " + this.f7378i.size() + " ad(s)...");
            }
            this.f7608a.q0().a(new b(i10, this.f7378i));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.k(this.f7609b, "No ads were returned from the server for " + maxAdFormatA.getLabel() + " ad unit " + strB);
        }
        n7.a(strB, maxAdFormatA, this.f7377h, this.f7608a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f7377h, "settings", new JSONObject());
        long j10 = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (w3.a(this.f7377h, strB, this.f7608a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, "Ad Unit ID " + strB + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://support.axon.ai/en/max/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
            if (n7.c(this.f7608a) && ((Boolean) this.f7608a.a(x4.A6)).booleanValue()) {
                j10 = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j10 <= 0) {
            b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j10);
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.sa
            @Override // java.lang.Runnable
            public final void run() {
                this.f8955a.b(maxErrorImpl);
            }
        };
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            g0.a(millis, this.f7608a, runnable);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(runnable, millis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(y2 y2Var) {
        this.f7608a.a0().c(y2Var);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f7382m;
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.d(this.f7609b, "Waterfall loaded in " + jElapsedRealtime + "ms from " + y2Var.c() + " for " + this.f7376g.a().getLabel() + " ad unit " + this.f7376g.b());
        }
        y2Var.a(new MaxAdWaterfallInfoImpl(y2Var, jElapsedRealtime, this.f7383n, this.f7381l));
        t2.f(this.f7379j, y2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        n7.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.f7608a.u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.f7383n.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.f7383n) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb2 = new StringBuilder("======FAILED AD LOADS======");
            sb2.append("\n");
            int i10 = 0;
            while (i10 < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i10);
                i10++;
                sb2.append(i10);
                sb2.append(") ");
                sb2.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb2.append("\n");
                sb2.append("..code: ");
                sb2.append(maxNetworkResponseInfo2.getError().getCode());
                sb2.append("\n");
                sb2.append("..message: ");
                sb2.append(maxNetworkResponseInfo2.getError().getMessage());
                sb2.append("\n");
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb2.toString());
        }
        String strB = this.f7376g.b();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f7382m;
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.d(this.f7609b, "Waterfall failed in " + jElapsedRealtime + "ms for " + this.f7376g.a().getLabel() + " ad unit " + strB + " with error: " + maxError);
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f7377h, "waterfall_name", ""), JsonUtils.getString(this.f7377h, "waterfall_test_name", ""), jElapsedRealtime, this.f7383n, this.f7376g, JsonUtils.optList(JsonUtils.getJSONArray(this.f7377h, "mwf_info_urls", null), Collections.EMPTY_LIST), this.f7381l, JsonUtils.getString(this.f7377h, "event_id", "")));
        t2.a(this.f7379j, strB, maxError);
    }
}
