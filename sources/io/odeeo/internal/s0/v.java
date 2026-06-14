package io.odeeo.internal.s0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.autofill.HintConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static v f74976e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f74977a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<c>> f74978b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f74979c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("networkTypeLock")
    public int f74980d = 0;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static volatile boolean f74981a;

        public static void disable5GNsaDisambiguation() {
            f74981a = true;
        }
    }

    public interface c {
        void onNetworkTypeChanged(int i10);
    }

    public final class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iB = v.b(context);
            int i10 = g0.f74881a;
            if (i10 >= 29 && !b.f74981a && iB == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) io.odeeo.internal.s0.a.checkNotNull((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE));
                    e eVar = new e();
                    if (i10 < 31) {
                        telephonyManager.listen(eVar, 1);
                    } else {
                        telephonyManager.listen(eVar, 1048576);
                    }
                    telephonyManager.listen(eVar, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            v.this.a(iB);
        }
    }

    public class e extends PhoneStateListener {
        public e() {
        }

        @Override // android.telephony.PhoneStateListener
        @RequiresApi(31)
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            v.this.a(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(@Nullable ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            v.this.a(string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    public v(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    public static int b(Context context) {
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
                    if (type == 9) {
                        return 7;
                    }
                    if (type != 4 && type != 5) {
                        return type != 6 ? 8 : 5;
                    }
                }
                return a(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    public static synchronized v getInstance(Context context) {
        try {
            if (f74976e == null) {
                f74976e = new v(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f74976e;
    }

    @VisibleForTesting
    public static synchronized void resetForTests() {
        f74976e = null;
    }

    public int getNetworkType() {
        int i10;
        synchronized (this.f74979c) {
            i10 = this.f74980d;
        }
        return i10;
    }

    public void register(final c cVar) {
        a();
        this.f74978b.add(new WeakReference<>(cVar));
        this.f74977a.post(new Runnable() { // from class: zb.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f83642a.a(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar) {
        cVar.onNetworkTypeChanged(getNetworkType());
    }

    public final void a() {
        for (WeakReference<c> weakReference : this.f74978b) {
            if (weakReference.get() == null) {
                this.f74978b.remove(weakReference);
            }
        }
    }

    public final void a(int i10) {
        synchronized (this.f74979c) {
            try {
                if (this.f74980d == i10) {
                    return;
                }
                this.f74980d = i10;
                for (WeakReference<c> weakReference : this.f74978b) {
                    c cVar = weakReference.get();
                    if (cVar != null) {
                        cVar.onNetworkTypeChanged(i10);
                    } else {
                        this.f74978b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int a(NetworkInfo networkInfo) {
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
                return g0.f74881a >= 29 ? 9 : 0;
        }
    }
}
