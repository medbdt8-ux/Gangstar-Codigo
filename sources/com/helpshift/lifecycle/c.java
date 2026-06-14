package com.helpshift.lifecycle;

import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class c extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30996b;

    public c(k4.c cVar) {
        super(cVar);
        this.f30996b = false;
    }

    @Override // com.helpshift.lifecycle.a
    public void onManualAppBackgroundAPI() {
        if (!this.f30996b) {
            HSLogger.d("MALCTracker", "Application is already in background, so ignore this event");
        } else if (!HSContext.G.get()) {
            HSLogger.e("MALCTracker", "onManualAppBackgroundAPI is called without calling install API");
        } else {
            this.f30996b = false;
            a();
        }
    }

    @Override // com.helpshift.lifecycle.a
    public void onManualAppForegroundAPI() {
        if (this.f30996b) {
            HSLogger.d("MALCTracker", "Application is already in foreground, so ignore this event");
        } else if (!HSContext.G.get()) {
            HSLogger.e("MALCTracker", "onManualAppForegroundAPI is called without calling install API");
        } else {
            this.f30996b = true;
            b();
        }
    }
}
