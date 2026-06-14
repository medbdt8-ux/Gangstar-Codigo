package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
class WithinAppServiceConnection implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f30007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f30008c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue f30009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WithinAppServiceBinder f30010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30011g;

    static class BindRequest {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f30012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskCompletionSource f30013b = new TaskCompletionSource();

        BindRequest(Intent intent) {
            this.f30012a = intent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + this.f30012a.getAction() + " finishing.");
            d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30049a.f();
                }
            }, 20L, TimeUnit.SECONDS);
            e().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.m0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f30013b.trySetResult(null);
        }

        Task e() {
            return this.f30013b.getTask();
        }
    }

    WithinAppServiceConnection(Context context, String str) {
        this(context, str, m());
    }

    private static ScheduledThreadPoolExecutor m() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    private void n() {
        while (!this.f30009e.isEmpty()) {
            ((BindRequest) this.f30009e.poll()).d();
        }
    }

    private synchronized void o() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f30009e.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                WithinAppServiceBinder withinAppServiceBinder = this.f30010f;
                if (withinAppServiceBinder == null || !withinAppServiceBinder.isBinderAlive()) {
                    q();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f30010f.c((BindRequest) this.f30009e.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void q() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f30011g);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f30011g) {
            return;
        }
        this.f30011g = true;
        try {
            if (ConnectionTracker.getInstance().bindService(this.f30006a, this.f30007b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f30011g = false;
        n();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f30011g = false;
            if (iBinder instanceof WithinAppServiceBinder) {
                this.f30010f = (WithinAppServiceBinder) iBinder;
                o();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            n();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        o();
    }

    synchronized Task p(Intent intent) {
        BindRequest bindRequest;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            bindRequest = new BindRequest(intent);
            bindRequest.c(this.f30008c);
            this.f30009e.add(bindRequest);
            o();
        } catch (Throwable th) {
            throw th;
        }
        return bindRequest.e();
    }

    WithinAppServiceConnection(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f30009e = new ArrayDeque();
        this.f30011g = false;
        Context applicationContext = context.getApplicationContext();
        this.f30006a = applicationContext;
        this.f30007b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f30008c = scheduledExecutorService;
    }
}
