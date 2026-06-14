package com.fyber.inneractive.sdk.util;

import android.os.Handler;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.ironsource.D5;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.web.e f18797b;

    public e(com.fyber.inneractive.sdk.web.e eVar, String str) {
        this.f18797b = eVar;
        this.f18796a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.web.e eVar = this.f18797b;
        Object obj = this.f18796a;
        eVar.getClass();
        String str = (String) obj;
        String str2 = s.a() ? "http://" : "https://";
        if (!TextUtils.isEmpty(str) && !eVar.f18878a.isTerminated() && !eVar.f18878a.isShutdown()) {
            if (TextUtils.isEmpty(eVar.f18888k)) {
                eVar.f18889l.f18917p = str2.concat("wv.inner-active.mobi/");
            } else {
                eVar.f18889l.f18917p = str2 + eVar.f18888k;
            }
            if (eVar.f18883f) {
                return;
            }
            com.fyber.inneractive.sdk.web.i iVar = eVar.f18889l;
            com.fyber.inneractive.sdk.web.m mVar = iVar.f18903b;
            if (mVar != null) {
                mVar.loadDataWithBaseURL(iVar.f18917p, str, "text/html", D5.N, null);
                eVar.f18889l.f18918q = str;
            } else {
                InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.COULD_NOT_LOAD_TO_WEBVIEW);
                com.fyber.inneractive.sdk.web.g gVar = iVar.f18907f;
                if (gVar != null) {
                    gVar.a(iVar, inneractiveInfrastructureError);
                }
                iVar.b(true);
            }
        } else if (!eVar.f18878a.isTerminated() && !eVar.f18878a.isShutdown()) {
            com.fyber.inneractive.sdk.web.i iVar2 = eVar.f18889l;
            InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.EMPTY_FINAL_HTML);
            com.fyber.inneractive.sdk.web.g gVar2 = iVar2.f18907f;
            if (gVar2 != null) {
                gVar2.a(iVar2, inneractiveInfrastructureError2);
            }
            iVar2.b(true);
        }
        eVar.f18883f = true;
        eVar.f18878a.shutdownNow();
        Handler handler = eVar.f18879b;
        if (handler != null) {
            d dVar = eVar.f18881d;
            if (dVar != null) {
                handler.removeCallbacks(dVar);
            }
            e eVar2 = eVar.f18880c;
            if (eVar2 != null) {
                eVar.f18879b.removeCallbacks(eVar2);
            }
            eVar.f18879b = null;
        }
        eVar.f18889l.f18916o = null;
    }
}
