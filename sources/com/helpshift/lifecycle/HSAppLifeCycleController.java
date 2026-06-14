package com.helpshift.lifecycle;

import android.app.Application;

/* JADX INFO: loaded from: classes7.dex */
public class HSAppLifeCycleController {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HSAppLifeCycleController f30989b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f30990a;

    public static HSAppLifeCycleController getInstance() {
        if (f30989b == null) {
            f30989b = new HSAppLifeCycleController();
        }
        return f30989b;
    }

    public void init(Application application, boolean z10, k4.c cVar) {
        if (this.f30990a != null) {
            return;
        }
        if (z10) {
            this.f30990a = new c(cVar);
        } else {
            this.f30990a = new b(application, cVar);
        }
    }

    public void onAppForeground() {
        a aVar = this.f30990a;
        if (aVar == null) {
            return;
        }
        aVar.b();
    }

    public void onManualAppBackgroundAPI() {
        a aVar = this.f30990a;
        if (aVar == null) {
            return;
        }
        aVar.onManualAppBackgroundAPI();
    }

    public void onManualAppForegroundAPI() {
        a aVar = this.f30990a;
        if (aVar == null) {
            return;
        }
        aVar.onManualAppForegroundAPI();
    }
}
