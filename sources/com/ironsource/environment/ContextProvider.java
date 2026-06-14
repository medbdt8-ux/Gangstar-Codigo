package com.ironsource.environment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class ContextProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile ContextProvider f37068d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f37069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f37070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f37071c = new ConcurrentHashMap<>();

    public interface a {
        void onPause(Activity activity);

        void onResume(Activity activity);
    }

    private ContextProvider() {
    }

    public static ContextProvider getInstance() {
        if (f37068d == null) {
            synchronized (ContextProvider.class) {
                try {
                    if (f37068d == null) {
                        f37068d = new ContextProvider();
                    }
                } finally {
                }
            }
        }
        return f37068d;
    }

    public Context getActiveContext() {
        Activity activity = this.f37069a;
        return activity != null ? activity : this.f37070b;
    }

    public Context getApplicationContext() {
        Activity activity;
        Context context = this.f37070b;
        return (context != null || (activity = this.f37069a) == null) ? context : activity.getApplicationContext();
    }

    public Activity getCurrentActiveActivity() {
        return this.f37069a;
    }

    public void onPause(Activity activity) {
        if (activity != null) {
            Iterator<a> it = this.f37071c.values().iterator();
            while (it.hasNext()) {
                it.next().onPause(activity);
            }
        }
    }

    public void onResume(Activity activity) {
        if (activity != null) {
            this.f37069a = activity;
            Iterator<a> it = this.f37071c.values().iterator();
            while (it.hasNext()) {
                it.next().onResume(this.f37069a);
            }
        }
    }

    public void registerLifeCycleListener(a aVar) {
        this.f37071c.put(aVar.getClass().getSimpleName(), aVar);
    }

    public void updateActivity(Activity activity) {
        if (activity != null) {
            this.f37069a = activity;
        }
    }

    public void updateAppContext(Context context) {
        if (context != null) {
            this.f37070b = context;
        }
    }
}
