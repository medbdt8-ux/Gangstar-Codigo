package s5;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.appevents.edp.TTHierarchyHelper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f82417a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82418b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82419c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f82420e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f82421f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f82422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f82423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f82424c;

        /* JADX INFO: renamed from: s5.b$a$a, reason: collision with other inner class name */
        class RunnableC1111a implements Runnable {
            RunnableC1111a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTEDPEventTrack.f53789e = true;
                    String simpleName = ((Activity) a.this.f82422a.get()).getClass().getSimpleName();
                    a aVar = a.this;
                    TTEDPEventTrack.trackPageShow(simpleName, aVar.f82423b, aVar.f82424c, TTHierarchyHelper.getViewHierarchy(new WeakReference(((Activity) a.this.f82422a.get()).getWindow().getDecorView()), EDPConfig.f53779g), TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((Activity) a.this.f82422a.get()).getWindow().getDecorView()), a.this.f82422a));
                } catch (Throwable unused) {
                }
            }
        }

        /* JADX INFO: renamed from: s5.b$a$b, reason: collision with other inner class name */
        class RunnableC1112b implements Runnable {
            RunnableC1112b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((Activity) a.this.f82422a.get()).getWindow().getDecorView()), a.this.f82422a);
                } catch (Throwable unused) {
                }
            }
        }

        a(WeakReference weakReference, int i10, boolean z10) {
            this.f82422a = weakReference;
            this.f82423b = i10;
            this.f82424c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!EDPConfig.f53775c) {
                TikTokBusinessSdk.getAppEventLogger().addToQ(new RunnableC1112b());
            } else {
                if (TTEDPEventTrack.f53789e) {
                    return;
                }
                TikTokBusinessSdk.getAppEventLogger().addToQ(new RunnableC1111a());
            }
        }
    }

    /* JADX INFO: renamed from: s5.b$b, reason: collision with other inner class name */
    class RunnableC1113b implements Runnable {
        RunnableC1113b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TTEDPEventTrack.trackAppLaunch(((Activity) b.this.f82421f.get()).getReferrer().toString(), (((Activity) b.this.f82421f.get()).getIntent() == null || ((Activity) b.this.f82421f.get()).getIntent().getData() == null) ? "" : ((Activity) b.this.f82421f.get()).getIntent().getData().toString());
            } catch (Throwable unused) {
            }
        }
    }

    private void b(WeakReference weakReference, int i10, boolean z10) {
        try {
            ((Activity) weakReference.get()).getWindow().getDecorView().post(new a(weakReference, i10, z10));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        WeakReference weakReference = this.f82421f;
        if (weakReference == null || weakReference.get() == null || this.f82421f.get() != activity) {
            this.f82419c++;
        }
        this.f82421f = new WeakReference(activity);
        if (EDPConfig.f53774b && this.f82417a && activity.getReferrer() != null) {
            TikTokBusinessSdk.getAppEventLogger().addToQ(new RunnableC1113b());
        }
        boolean z10 = this.f82417a;
        if (TikTokBusinessSdk.isInitialized()) {
            this.f82420e = true;
            b(this.f82421f, this.f82419c, z10);
        }
        this.f82418b++;
        this.f82417a = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        int i10 = this.f82418b - 1;
        this.f82418b = i10;
        if (i10 <= 0) {
            this.f82418b = 0;
            this.f82417a = true;
        }
    }

    public void registerFirstActivity() {
        WeakReference weakReference = this.f82421f;
        if (weakReference == null || weakReference.get() == null || this.f82420e) {
            return;
        }
        b(this.f82421f, this.f82419c, this.f82417a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
