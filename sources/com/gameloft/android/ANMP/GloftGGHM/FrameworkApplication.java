package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.gameloft.helpshift.Helpshift;

/* JADX INFO: loaded from: classes5.dex */
public class FrameworkApplication extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19162a;

    static class GLException extends RuntimeException {
        public GLException() {
        }

        public GLException(String str) {
            super(str);
        }

        public GLException(Throwable th) {
            super(th);
        }

        public GLException(String str, Throwable th) {
            super(str, th);
        }
    }

    public static Context getContext() {
        Context context = f19162a;
        if (context != null) {
            return context;
        }
        throw new GLException("getContext() FrameworkApplication.context == null");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f19162a = getApplicationContext();
        Helpshift.Initialize(this, "737c6b6ba75a1669a7410c2db2282ae6", "gameloft.helpshift.com", "gameloft_platform_20201020101514027-80de2830648a154", false, false, -1);
    }

    public static Context getContext(Activity activity) {
        if (f19162a == null) {
            Context applicationContext = activity.getApplicationContext();
            f19162a = applicationContext;
            if (applicationContext == null) {
                throw new GLException("getContext(Activity) FrameworkApplication.context == null");
            }
        }
        return f19162a;
    }
}
