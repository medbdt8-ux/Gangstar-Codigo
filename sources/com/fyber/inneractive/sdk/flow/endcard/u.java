package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.t0;
import com.fyber.inneractive.sdk.flow.x0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.i1;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class u extends a implements ValueCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.flow.vast.a f15649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.controller.d f15650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f15653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f15654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f15655i;

    public u(b bVar) {
        super(bVar);
        this.f15652f = false;
        this.f15654h = new AtomicBoolean(false);
        this.f15655i = new s(this);
        x0 x0Var = bVar.f15581c;
        t0 t0Var = x0Var.f15975b;
        InneractiveAdRequest inneractiveAdRequest = x0Var.f15976c;
        com.fyber.inneractive.sdk.response.g gVar = x0Var.f15977d;
        this.f15649c = new com.fyber.inneractive.sdk.flow.vast.a(gVar.f18668p, inneractiveAdRequest == null || inneractiveAdRequest.getAllowFullscreen(), gVar.f18657e, gVar.f18658f, t0Var.f15971d);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.n
    public final void a() {
        com.fyber.inneractive.sdk.util.v.a(b());
        i1 i1Var = e().f16421a;
        if (i1Var != null) {
            i1Var.a(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.n
    public final View b() {
        ViewGroup viewGroup = this.f15653g;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (!this.f15652f) {
            return null;
        }
        i1 i1Var = e().f16421a;
        com.fyber.inneractive.sdk.web.m mVar = i1Var == null ? null : i1Var.f18903b;
        if (mVar == null) {
            return null;
        }
        ViewGroup viewGroupA = a.a(mVar);
        this.f15653g = viewGroupA;
        return viewGroupA;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a
    public final void c() {
        com.fyber.inneractive.sdk.player.controller.d dVarE = e();
        i1 i1Var = dVarE.f16421a;
        if (i1Var != null) {
            UnitDisplayType unitDisplayType = dVarE.f16423c;
            if (!UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) && !UnitDisplayType.REWARDED.equals(unitDisplayType)) {
                UnitDisplayType.VERTICAL.equals(unitDisplayType);
            }
            i1Var.l();
        }
    }

    public q d() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.a, com.fyber.inneractive.sdk.flow.endcard.n
    public final void destroy() {
        a();
        com.fyber.inneractive.sdk.player.controller.d dVarE = e();
        i1 i1Var = dVarE.f16421a;
        if (i1Var != null) {
            i1Var.e();
            dVarE.f16421a = null;
        }
    }

    public final com.fyber.inneractive.sdk.player.controller.d e() {
        com.fyber.inneractive.sdk.player.controller.d dVar = this.f15650d;
        if (dVar == null) {
            b bVar = this.f15578b;
            dVar = new com.fyber.inneractive.sdk.player.controller.d(bVar.f15581c.f15974a, this.f15649c, bVar.i(), d());
            x0 x0Var = this.f15578b.f15581c;
            i1 i1Var = dVar.f16421a;
            if (i1Var != null) {
                if (i1Var.f18920s == null) {
                    i1Var.setAdContent(x0Var.f15975b);
                }
                if (i1Var.f18919r == null) {
                    i1Var.setAdRequest(x0Var.f15976c);
                }
                if (i1Var.f18921t == null) {
                    i1Var.setAdResponse(x0Var.f15977d);
                }
            }
            this.f15650d = dVar;
        }
        return dVar;
    }

    public boolean f() {
        com.fyber.inneractive.sdk.config.s sVar = IAConfigManager.O.f15250u;
        return sVar != null && sVar.f15418b.a(false, "dt_plbl");
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            IAlog.a("%s Playable detected: %s", this.f15577a, str);
            try {
                this.f15578b.a(new JSONArray(str));
            } catch (JSONException e10) {
                IAlog.f("%s invalid playable detection method: %s", this.f15577a, e10.getMessage());
            }
        }
        this.f15578b.m();
    }

    public final void a(com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a aVar) {
        com.fyber.inneractive.sdk.web.g tVar;
        String str = this.f15651e;
        if (!TextUtils.isEmpty(str)) {
            com.fyber.inneractive.sdk.player.controller.d dVarE = e();
            if (aVar == null) {
                tVar = this.f15655i;
            } else {
                tVar = new t(this, aVar);
            }
            dVarE.a(str, tVar, !(this instanceof p));
            return;
        }
        throw new com.fyber.inneractive.sdk.flow.vast.h("End-Card HTML not loaded", "No template");
    }
}
