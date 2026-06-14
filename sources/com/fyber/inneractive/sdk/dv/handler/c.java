package com.fyber.inneractive.sdk.dv.handler;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdFormat f15464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f15465b;

    public c(e eVar, AdFormat adFormat) {
        this.f15465b = eVar;
        this.f15464a = adFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            QueryInfo.generate(o.f18820a, this.f15464a, e.a(this.f15465b), new b(this));
        } catch (Throwable th) {
            IAlog.a("Error in resolveDVTokens", th, new Object[0]);
        }
    }
}
