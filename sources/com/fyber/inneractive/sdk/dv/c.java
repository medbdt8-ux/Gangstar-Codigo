package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.k;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.query.AdInfo;
import com.google.android.gms.ads.query.QueryInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f15461m;

    public c() {
        boolean z10;
        try {
            Class.forName("com.google.android.gms.ads.InterstitialAd");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        this.f15461m = !z10;
    }

    @Override // com.fyber.inneractive.sdk.flow.k, com.fyber.inneractive.sdk.interfaces.b
    public final void a() {
        x xVar = this.f15687c;
        if (xVar != null) {
            a aVar = (a) xVar;
            aVar.f15452g = null;
            aVar.f15454i = null;
        }
        super.a();
    }

    @Override // com.fyber.inneractive.sdk.flow.k, com.fyber.inneractive.sdk.interfaces.c
    public final void cancel() {
        x xVar = this.f15687c;
        if (xVar != null) {
            a aVar = (a) xVar;
            aVar.f15452g = null;
            aVar.f15454i = null;
        }
        this.f15695k.a();
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(this));
        r.f18828b.removeCallbacks(this.f15696l);
        this.f15685a = null;
        this.f15686b = null;
        this.f15687c = null;
        this.f15688d = null;
        this.f15689e = null;
        this.f15690f = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.k
    public final String e() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.k
    public final void h() {
        com.fyber.inneractive.sdk.response.e eVar = this.f15686b;
        if (eVar == null || ((i) eVar).f18673u == null) {
            j();
            return;
        }
        InneractiveAdRequest inneractiveAdRequest = this.f15685a;
        if (inneractiveAdRequest != null) {
            boolean muteVideo = inneractiveAdRequest.getMuteVideo();
            try {
                MobileAds.setAppMuted(muteVideo);
                MobileAds.setAppVolume(muteVideo ? 0.0f : 1.0f);
            } catch (Throwable unused) {
            }
        }
        i iVar = (i) this.f15686b;
        UnitDisplayType unitDisplayType = iVar.f18668p;
        QueryInfo queryInfo = iVar.f18673u.f15481a;
        int i10 = b.f15455a[unitDisplayType.ordinal()];
        x bVar = i10 != 1 ? (i10 == 2 || i10 == 3) ? new com.fyber.inneractive.sdk.dv.banner.b(f(), this.f15691g, (i) this.f15686b) : i10 != 4 ? null : this.f15461m ? new com.fyber.inneractive.sdk.dv.rewarded.d(f(), this.f15691g, (i) this.f15686b) : new com.fyber.inneractive.sdk.dv.rewarded.g(f(), this.f15691g, (i) this.f15686b) : this.f15461m ? new com.fyber.inneractive.sdk.dv.interstitial.d(f(), this.f15691g, (i) this.f15686b) : new com.fyber.inneractive.sdk.dv.interstitial.g(f(), this.f15691g, (i) this.f15686b);
        this.f15687c = bVar;
        if (queryInfo == null || bVar == null || this.f15686b == null) {
            j();
            return;
        }
        try {
            AdRequest.Builder builder = new AdRequest.Builder();
            try {
                AdRequest.Builder.class.getMethod("setAdString", String.class).invoke(builder, ((i) this.f15686b).N);
            } catch (Exception unused2) {
                builder.setAdInfo(new AdInfo(queryInfo, ((i) this.f15686b).N));
            }
            ((a) this.f15687c).a(builder.build(), this);
        } catch (Throwable unused3) {
            j();
        }
    }

    public final void j() {
        b(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.NETWORK_ERROR));
    }
}
