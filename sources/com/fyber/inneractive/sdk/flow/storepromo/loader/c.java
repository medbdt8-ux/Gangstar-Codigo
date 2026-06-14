package com.fyber.inneractive.sdk.flow.storepromo.loader;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f15838b;

    public c(d dVar, String str) {
        this.f15838b = dVar;
        this.f15837a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f15838b.f15839a;
        String str = this.f15837a;
        com.fyber.inneractive.sdk.flow.storepromo.controller.webview.a aVar = fVar.f15842a;
        if (aVar != null) {
            try {
                aVar.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
            } catch (Throwable th) {
                if (fVar.f15846e != null) {
                    fVar.f15846e.a(com.fyber.inneractive.sdk.network.events.b.WEB_VIEW_CRASH_ERROR, "Unable to load data: " + th.getMessage(), "");
                }
            }
        }
    }
}
