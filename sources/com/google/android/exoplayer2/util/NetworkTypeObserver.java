package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.autofill.HintConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkTypeObserver {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static NetworkTypeObserver f25268e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f25269a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f25270b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25271c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25272d = 0;

    @RequiresApi(31)
    private static final class Api31 {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final NetworkTypeObserver f25273a;

            public a(NetworkTypeObserver networkTypeObserver) {
                this.f25273a = networkTypeObserver;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f25273a.h(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void disambiguate4gAnd5gNsa(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) Assertions.checkNotNull((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE));
                a aVar = new a(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                networkTypeObserver.h(5);
            }
        }
    }

    public interface b {
        void onNetworkTypeChanged(int i10);
    }

    private final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iE = NetworkTypeObserver.e(context);
            if (Util.f25287a < 31 || iE != 5) {
                NetworkTypeObserver.this.h(iE);
            } else {
                Api31.disambiguate4gAnd5gNsa(context, NetworkTypeObserver.this);
            }
        }
    }

    private NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        Util.registerReceiverNotExported(context, new c(), intentFilter);
    }

    private static int d(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Util.f25287a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return d(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(b bVar) {
        bVar.onNetworkTypeChanged(getNetworkType());
    }

    private void g() {
        for (WeakReference weakReference : this.f25270b) {
            if (weakReference.get() == null) {
                this.f25270b.remove(weakReference);
            }
        }
    }

    public static synchronized NetworkTypeObserver getInstance(Context context) {
        try {
            if (f25268e == null) {
                f25268e = new NetworkTypeObserver(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25268e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i10) {
        synchronized (this.f25271c) {
            try {
                if (this.f25272d == i10) {
                    return;
                }
                this.f25272d = i10;
                for (WeakReference weakReference : this.f25270b) {
                    b bVar = (b) weakReference.get();
                    if (bVar != null) {
                        bVar.onNetworkTypeChanged(i10);
                    } else {
                        this.f25270b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public static synchronized void resetForTests() {
        f25268e = null;
    }

    public int getNetworkType() {
        int i10;
        synchronized (this.f25271c) {
            i10 = this.f25272d;
        }
        return i10;
    }

    public void register(final b bVar) {
        g();
        this.f25270b.add(new WeakReference(bVar));
        this.f25269a.post(new Runnable() { // from class: com.google.android.exoplayer2.util.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f25344a.f(bVar);
            }
        });
    }
}
