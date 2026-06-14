package q4;

import android.app.Activity;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4.e f81808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.helpshift.proactive.a f81809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.helpshift.notification.a f81810c;

    public x(com.helpshift.notification.a aVar, com.helpshift.proactive.a aVar2, e4.e eVar) {
        this.f81809b = aVar2;
        this.f81808a = eVar;
        this.f81810c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Activity activity, boolean z10) {
        this.f81809b.onAppResumed(activity, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f81809b.onAppStopped();
    }

    @RequiresApi(api = 21)
    public void onAppResumeEvent(final Activity activity, final boolean z10) {
        this.f81808a.runOnUIThread(new Runnable() { // from class: q4.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f81805a.c(activity, z10);
            }
        });
    }

    @RequiresApi(api = 16)
    public void onAppStoppedEvent() {
        this.f81808a.runOnUIThread(new Runnable() { // from class: q4.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f81804a.d();
            }
        });
    }

    public void onNetworkToggle(boolean z10) {
        if (z10) {
            this.f81810c.showProactiveInAppNotificationIfPresent(true);
        }
    }
}
