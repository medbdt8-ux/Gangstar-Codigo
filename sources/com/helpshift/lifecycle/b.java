package com.helpshift.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.helpshift.HSPluginEventBridge;
import com.helpshift.log.HSLogger;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30993c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30995f;

    b(Application application, k4.c cVar) {
        super(cVar);
        this.f30995f = false;
        application.unregisterActivityLifecycleCallbacks(this);
        application.registerActivityLifecycleCallbacks(this);
        if (HSPluginEventBridge.shouldCallFirstForegroundEvent()) {
            this.f30992b++;
            this.f30994e = true;
        }
    }

    public boolean isAppInForeground() {
        return this.f30992b > this.f30993c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        this.f30992b++;
        if (!this.f30995f) {
            if (!this.f30994e) {
                b();
            }
            this.f30994e = true;
        }
        this.f30995f = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        this.f30993c++;
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f30995f = zIsChangingConfigurations;
        if (zIsChangingConfigurations || this.f30992b != this.f30993c) {
            return;
        }
        this.f30994e = false;
        a();
    }

    @Override // com.helpshift.lifecycle.a
    public void onManualAppBackgroundAPI() {
        HSLogger.e("DALCTracker", "Install API is called with manualLifeCycleTracking config as false, Ignore this event");
    }

    @Override // com.helpshift.lifecycle.a
    public void onManualAppForegroundAPI() {
        HSLogger.e("DALCTracker", "Install API is called with manualLifeCycleTracking config as false, Ignore this event");
    }
}
