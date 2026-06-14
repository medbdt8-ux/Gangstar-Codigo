package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class InAppBillingPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f19896a;

    public static Activity getActivityContext() {
        return f19896a;
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            return iABTransaction.notifyActivityResult(i10, i11, intent);
        }
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        f19896a = activity;
        InAppBilling.init(activity);
    }

    @Override // u1.a
    public void onPostNativePause() {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            iABTransaction.notifyPostNativePause();
        }
    }

    @Override // u1.a
    public void onPostNativeResume() {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            iABTransaction.notifyPostNativeResume();
        }
    }

    @Override // u1.a
    public void onPreNativePause() {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            iABTransaction.notifyPreNativePause();
        }
    }

    @Override // u1.a
    public void onPreNativeResume() {
        IABTransaction iABTransaction = InAppBilling.getInstance().getIABTransaction();
        if (iABTransaction != null) {
            iABTransaction.notifyPreNativeResume();
        }
    }
}
