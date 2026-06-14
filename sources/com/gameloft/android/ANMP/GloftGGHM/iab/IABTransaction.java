package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
abstract class IABTransaction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19863a = "InAppBilling";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.gameloft.android.ANMP.GloftGGHM.iab.common.a f19864b;

    public IABTransaction(com.gameloft.android.ANMP.GloftGGHM.iab.common.a aVar) {
        this.f19864b = aVar;
    }

    private static void info(String str, String str2) {
    }

    public String getTUserId() {
        return "";
    }

    public boolean isBillingSupported() {
        return true;
    }

    public boolean notifyActivityResult(int i10, int i11, Intent intent) {
        info("InAppBilling", "notifyActivityResult undefined for this store");
        return false;
    }

    public void notifyPostNativePause() {
        info("InAppBilling", "notifyPostNativePause undefined for this store");
    }

    public void notifyPostNativeResume() {
        info("InAppBilling", "notifyPostNativeResume undefined for this store");
    }

    public void notifyPreNativePause() {
        info("InAppBilling", "notifyPreNativePause undefined for this store");
    }

    public void notifyPreNativeResume() {
        info("InAppBilling", "notifyPreNativeResume undefined for this store");
    }

    public void requestProductData(String str) {
        info("InAppBilling", "requestProductData undefined for this store");
    }

    public void requestSubscriptionData(String str) {
        info("InAppBilling", "requestSubscriptionData undefined for this store");
    }

    public abstract boolean requestTransaction(String str);

    public boolean restoreTransactions() {
        return true;
    }

    public void sendNotifyConfirmation(String str) {
    }

    public abstract void showDialog(int i10, String str);

    public void requestSubscriptionData() {
        info("InAppBilling", "requestSubscriptionData undefined for this store");
    }
}
