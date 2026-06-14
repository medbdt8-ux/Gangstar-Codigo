package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class Metadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f29916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29918e = 0;

    Metadata(Context context) {
        this.f29914a = context;
    }

    static String c(FirebaseApp firebaseApp) {
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = firebaseApp.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:")) {
            return applicationId;
        }
        String[] strArrSplit = applicationId.split(CertificateUtil.DELIMITER);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f29914a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f29914a.getPackageName());
        if (packageInfoF != null) {
            this.f29915b = Integer.toString(packageInfoF.versionCode);
            this.f29916c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f29915b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29915b;
    }

    synchronized String b() {
        try {
            if (this.f29916c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29916c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f29917d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f29917d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f29917d;
    }

    synchronized int e() {
        int i10 = this.f29918e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f29914a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f29918e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f29918e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (PlatformVersion.isAtLeastO()) {
            this.f29918e = 2;
        } else {
            this.f29918e = 1;
        }
        return this.f29918e;
    }

    boolean g() {
        return e() != 0;
    }
}
