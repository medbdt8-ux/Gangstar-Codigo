package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
class SyncTask implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f29970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f29971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseMessaging f29972c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ExecutorService f29973e = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"));

    @VisibleForTesting
    static class ConnectivityChangeReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SyncTask f29974a;

        public ConnectivityChangeReceiver(SyncTask syncTask) {
            this.f29974a = syncTask;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SyncTask syncTask = this.f29974a;
            if (syncTask != null && syncTask.d()) {
                if (SyncTask.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f29974a.f29972c.r(this.f29974a, 0L);
                this.f29974a.b().unregisterReceiver(this);
                this.f29974a = null;
            }
        }

        public void registerReceiver() {
            if (SyncTask.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.f29974a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    @VisibleForTesting
    public SyncTask(FirebaseMessaging firebaseMessaging, long j10) {
        this.f29972c = firebaseMessaging;
        this.f29970a = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f29971b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.f29972c.s();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.f29972c.q() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e10) {
            if (!GmsRpc.i(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (ServiceStarter.b().e(b())) {
            this.f29971b.acquire();
        }
        try {
            try {
                this.f29972c.O(true);
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
                this.f29972c.O(false);
                if (!ServiceStarter.b().e(b())) {
                    return;
                }
            }
            if (!this.f29972c.z()) {
                this.f29972c.O(false);
                if (ServiceStarter.b().e(b())) {
                    this.f29971b.release();
                    return;
                }
                return;
            }
            if (ServiceStarter.b().d(b()) && !d()) {
                new ConnectivityChangeReceiver(this).registerReceiver();
                if (ServiceStarter.b().e(b())) {
                    this.f29971b.release();
                    return;
                }
                return;
            }
            if (e()) {
                this.f29972c.O(false);
            } else {
                this.f29972c.S(this.f29970a);
            }
            if (!ServiceStarter.b().e(b())) {
                return;
            }
            this.f29971b.release();
        } catch (Throwable th) {
            if (ServiceStarter.b().e(b())) {
                this.f29971b.release();
            }
            throw th;
        }
    }
}
