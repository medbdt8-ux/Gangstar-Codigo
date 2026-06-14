package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tapjoy.TJSession;
import com.tapjoy.TapjoyLog;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f53246a;

    public b(c cVar) {
        this.f53246a = cVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        TJSession tJSession;
        String str = activity.getClass().getName() + "@" + System.identityHashCode(activity);
        this.f53246a.f53272d.add(str);
        TapjoyLog.d("onActivityStarted: " + str + " activityCount = " + this.f53246a.f53272d.size());
        if (this.f53246a.f53272d.size() != 1 || (tJSession = this.f53246a.f53271c) == null) {
            return;
        }
        tJSession.initSession();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        TJSession tJSession;
        String str = activity.getClass().getName() + "@" + System.identityHashCode(activity);
        this.f53246a.f53272d.remove(str);
        TapjoyLog.d("onActivityStopped: " + str + " activityCount = " + this.f53246a.f53272d.size());
        if (!this.f53246a.f53272d.isEmpty() || (tJSession = this.f53246a.f53271c) == null) {
            return;
        }
        tJSession.endSession();
    }
}
