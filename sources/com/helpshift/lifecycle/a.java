package com.helpshift.lifecycle;

import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k4.c f30991a;

    protected a(k4.c cVar) {
        this.f30991a = cVar;
    }

    void a() {
        HSLogger.d("LifecycleTkr", "App is in background");
        this.f30991a.onAppBackground();
    }

    void b() {
        HSLogger.d("LifecycleTkr", "App is in foreground");
        this.f30991a.onAppForeground();
    }

    public abstract void onManualAppBackgroundAPI();

    public abstract void onManualAppForegroundAPI();
}
