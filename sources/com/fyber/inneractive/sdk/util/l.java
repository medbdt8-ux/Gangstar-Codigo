package com.fyber.inneractive.sdk.util;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.cache.a f18810a;

    public l(com.fyber.inneractive.sdk.cache.a aVar) {
        this.f18810a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.cache.a aVar;
        try {
            if (o.f18820a == null || (aVar = this.f18810a) == null) {
                return;
            }
            o.f18820a.getSharedPreferences("IAConfigurationPreferences", 0).edit().remove(aVar.b()).apply();
        } catch (Throwable unused) {
        }
    }
}
