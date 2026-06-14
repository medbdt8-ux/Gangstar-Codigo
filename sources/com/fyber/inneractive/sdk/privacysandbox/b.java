package com.fyber.inneractive.sdk.privacysandbox;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.view.MotionEvent;
import androidx.media3.common.PlaybackException;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18358a;

    public b(Context context) {
        this.f18358a = context.getApplicationContext();
    }

    public final void a(String str, MotionEvent motionEvent) {
        Context context = this.f18358a;
        MeasurementManagerFutures measurementManagerFuturesFrom = MeasurementManagerFutures.from(context.getApplicationContext());
        if (measurementManagerFuturesFrom == null) {
            IAlog.f("MeasurementManager required", new Object[0]);
        } else {
            measurementManagerFuturesFrom.registerSourceAsync(Uri.parse(str), motionEvent).addListener(new a(str), context.getMainExecutor());
        }
    }

    public static b a(Context context) {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        int extensionVersion = SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        IAlog.c("Ad services version: %d", Integer.valueOf(extensionVersion));
        if (extensionVersion < 4 || !o.a("android.permission.ACCESS_ADSERVICES_ATTRIBUTION") || (classLoader = context.getClass().getClassLoader()) == null) {
            return null;
        }
        try {
            if (classLoader.loadClass("androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures") != null) {
                return new b(context);
            }
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
