package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class IAP {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f19865a;

    class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f19866a;

        a(WeakReference weakReference) {
            this.f19866a = weakReference;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f19866a.get() == activity) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(IAP.f19865a);
                Application.ActivityLifecycleCallbacks unused = IAP.f19865a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            IABTransaction iABTransaction;
            if (this.f19866a.get() != activity || (iABTransaction = InAppBilling.getInstance().getIABTransaction()) == null) {
                return;
            }
            iABTransaction.notifyPostNativePause();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            IABTransaction iABTransaction;
            if (this.f19866a.get() != activity || (iABTransaction = InAppBilling.getInstance().getIABTransaction()) == null) {
                return;
            }
            iABTransaction.notifyPreNativePause();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreResumed(Activity activity) {
            IABTransaction iABTransaction;
            if (this.f19866a.get() != activity || (iABTransaction = InAppBilling.getInstance().getIABTransaction()) == null) {
                return;
            }
            iABTransaction.notifyPreNativeResume();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            IABTransaction iABTransaction;
            if (this.f19866a.get() != activity || (iABTransaction = InAppBilling.getInstance().getIABTransaction()) == null) {
                return;
            }
            iABTransaction.notifyPostNativeResume();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public static void init(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        InAppBilling.init(activity);
        if (f19865a != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(f19865a);
        }
        f19865a = new a(weakReference);
        activity.getApplication().registerActivityLifecycleCallbacks(f19865a);
    }

    public static void onActivityResult(int i10, int i11, Intent intent) {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            iABTransaction.notifyActivityResult(i10, i11, intent);
        }
    }
}
