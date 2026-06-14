package q4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class y implements Application.ActivityLifecycleCallbacks, u4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f81812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u4.c f81813c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f81811a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81814e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f81815f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81816g = false;

    public y(x xVar, u4.c cVar) {
        this.f81812b = xVar;
        this.f81813c = cVar;
    }

    private void a(Activity activity, boolean z10) {
        this.f81812b.onAppResumeEvent(activity, z10);
    }

    private void b() {
        this.f81812b.onAppStoppedEvent();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        a(activity, this.f81811a);
        this.f81811a = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        this.f81814e++;
        if (!this.f81816g) {
            this.f81813c.registerNetworkConnectivityListener(activity.getApplicationContext(), this);
        }
        this.f81816g = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        this.f81815f++;
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f81811a = zIsChangingConfigurations;
        if (zIsChangingConfigurations || this.f81814e != this.f81815f) {
            return;
        }
        this.f81816g = false;
        this.f81813c.unregisterNetworkConnectivityListener(this);
        b();
    }

    @Override // u4.d
    public void onNetworkAvailable() {
        this.f81812b.onNetworkToggle(true);
    }

    @Override // u4.d
    public void onNetworkUnavailable() {
        this.f81812b.onNetworkToggle(false);
    }

    public void registerActivityCallback(Application application) {
        application.unregisterActivityLifecycleCallbacks(this);
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
