package io.bidmachine.media3.common.util;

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
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkTypeObserver {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static NetworkTypeObserver f58011f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f58012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f58013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f58014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f58016e;

    @RequiresApi(31)
    private static final class Api31 {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final NetworkTypeObserver f58017a;

            public a(NetworkTypeObserver networkTypeObserver) {
                this.f58017a = networkTypeObserver;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f58017a.k(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void disambiguate4gAnd5gNsa(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) Assertions.checkNotNull((TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE));
                a aVar = new a(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(networkTypeObserver.f58012a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                networkTypeObserver.k(5);
            }
        }
    }

    public interface b {
        void onNetworkTypeChanged(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f58018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f58019b;

        public c(b bVar, Executor executor) {
            this.f58018a = new WeakReference(bVar);
            this.f58019b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            b bVar = (b) this.f58018a.get();
            if (bVar != null) {
                bVar.onNetworkTypeChanged(NetworkTypeObserver.this.getNetworkType());
            }
        }

        public void callOnNetworkTypeChanged() {
            this.f58019b.execute(new Runnable() { // from class: io.bidmachine.media3.common.util.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58117a.b();
                }
            });
        }

        public boolean canBeRemoved() {
            return this.f58018a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d extends BroadcastReceiver {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Context context) {
            NetworkTypeObserver.this.g(context);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            NetworkTypeObserver.this.f58012a.execute(new Runnable() { // from class: io.bidmachine.media3.common.util.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58118a.b(context);
                }
            });
        }
    }

    private NetworkTypeObserver(final Context context) {
        Executor executor = BackgroundExecutor.get();
        this.f58012a = executor;
        this.f58013b = new CopyOnWriteArrayList();
        this.f58014c = new Object();
        this.f58015d = 0;
        executor.execute(new Runnable() { // from class: io.bidmachine.media3.common.util.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f58115a.i(context);
            }
        });
    }

    private static int e(NetworkInfo networkInfo) {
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
                return Util.f58026a >= 29 ? 9 : 0;
        }
    }

    private static int f(Context context) {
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
                return e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context) {
        int iF = f(context);
        if (Util.f58026a < 31 || iF != 5) {
            k(iF);
        } else {
            Api31.disambiguate4gAnd5gNsa(context, this);
        }
    }

    public static synchronized NetworkTypeObserver getInstance(Context context) {
        try {
            if (f58011f == null) {
                f58011f = new NetworkTypeObserver(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f58011f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void i(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    private void j() {
        for (c cVar : this.f58013b) {
            if (cVar.canBeRemoved()) {
                this.f58013b.remove(cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i10) {
        j();
        synchronized (this.f58014c) {
            try {
                if (this.f58016e && this.f58015d == i10) {
                    return;
                }
                this.f58016e = true;
                this.f58015d = i10;
                Iterator it = this.f58013b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).callOnNetworkTypeChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public static synchronized void resetForTests() {
        f58011f = null;
    }

    public int getNetworkType() {
        int i10;
        synchronized (this.f58014c) {
            i10 = this.f58015d;
        }
        return i10;
    }

    @Deprecated
    public void register(b bVar) {
        register(bVar, new androidx.emoji2.text.a(new Handler(Looper.getMainLooper())));
    }

    public void register(b bVar, Executor executor) {
        boolean z10;
        j();
        c cVar = new c(bVar, executor);
        synchronized (this.f58014c) {
            this.f58013b.add(cVar);
            z10 = this.f58016e;
        }
        if (z10) {
            cVar.callOnNetworkTypeChanged();
        }
    }
}
