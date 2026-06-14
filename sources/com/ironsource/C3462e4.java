package com.ironsource;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* JADX INFO: renamed from: com.ironsource.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3462e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MutableContextWrapper f36999a;

    public synchronized void a(Activity activity) {
        try {
            if (this.f36999a == null) {
                this.f36999a = new MutableContextWrapper(activity);
            }
            this.f36999a.setBaseContext(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        this.f36999a = null;
    }

    public Activity a() {
        return (Activity) this.f36999a.getBaseContext();
    }
}
