package io.bidmachine.iab.vast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class VastHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final WeakHashMap f56795a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BroadcastReceiver f56796b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final IntentFilter f56797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f56798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f56799e;

    public interface a {
        void onScreenStateChange(boolean z10);
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (VastHelper.class) {
                boolean unused = VastHelper.f56799e = "android.intent.action.SCREEN_ON".equals(intent.getAction());
            }
            WeakHashMap weakHashMap = VastHelper.f56795a;
            synchronized (weakHashMap) {
                try {
                    Iterator it = weakHashMap.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).onScreenStateChange(VastHelper.f56799e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        IntentFilter intentFilter = new IntentFilter();
        f56797c = intentFilter;
        f56798d = false;
        f56799e = false;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
    }

    private static synchronized void a(Context context) {
        if (!f56798d) {
            synchronized (VastHelper.class) {
                try {
                    if (!f56798d) {
                        f56799e = ((PowerManager) context.getSystemService("power")).isScreenOn();
                        context.getApplicationContext().registerReceiver(f56796b, f56797c);
                        f56798d = true;
                    }
                } finally {
                }
            }
        }
    }

    public static void addScreenStateChangeListener(@NonNull View view, @NonNull a aVar) {
        a(view.getContext());
        WeakHashMap weakHashMap = f56795a;
        synchronized (weakHashMap) {
            weakHashMap.put(view, aVar);
        }
    }

    public static boolean isScreenOn(Context context) {
        a(context);
        return f56799e;
    }

    public static void removeScreenStateChangeListener(@NonNull View view) {
        if (f56798d) {
            WeakHashMap weakHashMap = f56795a;
            synchronized (weakHashMap) {
                weakHashMap.remove(view);
            }
        }
    }
}
