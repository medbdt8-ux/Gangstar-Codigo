package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;

/* JADX INFO: loaded from: classes5.dex */
public class DataCollectionArbiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f28859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseApp f28860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f28861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TaskCompletionSource f28862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f28863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f28865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TaskCompletionSource f28866h;

    public DataCollectionArbiter(FirebaseApp firebaseApp) {
        Object obj = new Object();
        this.f28861c = obj;
        this.f28862d = new TaskCompletionSource();
        this.f28863e = false;
        this.f28864f = false;
        this.f28866h = new TaskCompletionSource();
        Context applicationContext = firebaseApp.getApplicationContext();
        this.f28860b = firebaseApp;
        this.f28859a = CommonUtils.getSharedPrefs(applicationContext);
        Boolean boolB = b();
        this.f28865g = boolB == null ? a(applicationContext) : boolB;
        synchronized (obj) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    this.f28862d.trySetResult(null);
                    this.f28863e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolE = e(context);
        if (boolE == null) {
            this.f28864f = false;
            return null;
        }
        this.f28864f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolE));
    }

    private Boolean b() {
        if (!this.f28859a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f28864f = false;
        return Boolean.valueOf(this.f28859a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private boolean c() {
        try {
            return this.f28860b.isDataCollectionDefaultEnabled();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private void d(boolean z10) {
        Logger.getLogger().d(String.format("Crashlytics automatic data collection %s by %s.", z10 ? "ENABLED" : "DISABLED", this.f28865g == null ? "global Firebase setting" : this.f28864f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    private static Boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e10) {
            Logger.getLogger().e("Could not read data collection permission from manifest", e10);
            return null;
        }
    }

    private static void f(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    public void grantDataCollectionPermission(boolean z10) {
        if (!z10) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f28866h.trySetResult(null);
    }

    public synchronized boolean isAutomaticDataCollectionEnabled() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f28865g;
            zBooleanValue = bool != null ? bool.booleanValue() : c();
            d(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public synchronized void setCrashlyticsDataCollectionEnabled(@Nullable Boolean bool) {
        if (bool != null) {
            try {
                this.f28864f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f28865g = bool != null ? bool : a(this.f28860b.getApplicationContext());
        f(this.f28859a, bool);
        synchronized (this.f28861c) {
            try {
                if (isAutomaticDataCollectionEnabled()) {
                    if (!this.f28863e) {
                        this.f28862d.trySetResult(null);
                        this.f28863e = true;
                    }
                } else if (this.f28863e) {
                    this.f28862d = new TaskCompletionSource();
                    this.f28863e = false;
                }
            } finally {
            }
        }
    }

    public Task<Void> waitForAutomaticDataCollectionEnabled() {
        Task<Void> task;
        synchronized (this.f28861c) {
            task = this.f28862d.getTask();
        }
        return task;
    }

    public Task<Void> waitForDataCollectionPermission() {
        return CrashlyticsTasks.race(this.f28866h.getTask(), waitForAutomaticDataCollectionEnabled());
    }
}
