package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.events.Event;
import com.google.firebase.events.Publisher;

/* JADX INFO: loaded from: classes5.dex */
public class DataCollectionConfigStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f29818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Publisher f29819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29820d;

    public DataCollectionConfigStorage(Context context, String str, Publisher publisher) {
        Context contextA = a(context);
        this.f29817a = contextA;
        this.f29818b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f29819c = publisher;
        this.f29820d = b();
    }

    private static Context a(Context context) {
        return ContextCompat.createDeviceProtectedStorageContext(context);
    }

    private boolean b() {
        return this.f29818b.contains("firebase_data_collection_default_enabled") ? this.f29818b.getBoolean("firebase_data_collection_default_enabled", true) : c();
    }

    private boolean c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f29817a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f29817a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void d(boolean z10) {
        if (this.f29820d != z10) {
            this.f29820d = z10;
            this.f29819c.publish(new Event<>(DataCollectionDefaultChange.class, new DataCollectionDefaultChange(z10)));
        }
    }

    public synchronized boolean isEnabled() {
        return this.f29820d;
    }

    public synchronized void setEnabled(Boolean bool) {
        try {
            if (bool == null) {
                this.f29818b.edit().remove("firebase_data_collection_default_enabled").apply();
                d(c());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.f29818b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                d(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
