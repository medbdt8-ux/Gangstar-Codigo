package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class FcmBroadcastProcessor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f29877c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WithinAppServiceConnection f29878d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f29880b;

    public FcmBroadcastProcessor(Context context) {
        this.f29879a = context;
        this.f29880b = new androidx.media3.exoplayer.offline.a();
    }

    private static Task e(Context context, Intent intent, boolean z10) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        WithinAppServiceConnection withinAppServiceConnectionF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return withinAppServiceConnectionF.p(intent).continueWith(new androidx.media3.exoplayer.offline.a(), new Continuation() { // from class: com.google.firebase.messaging.g
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return FcmBroadcastProcessor.g(task);
                }
            });
        }
        if (ServiceStarter.b().e(context)) {
            WakeLockHolder.f(context, withinAppServiceConnectionF, intent);
        } else {
            withinAppServiceConnectionF.p(intent);
        }
        return Tasks.forResult(-1);
    }

    private static WithinAppServiceConnection f(Context context, String str) {
        WithinAppServiceConnection withinAppServiceConnection;
        synchronized (f29877c) {
            try {
                if (f29878d == null) {
                    f29878d = new WithinAppServiceConnection(context, str);
                }
                withinAppServiceConnection = f29878d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return withinAppServiceConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer g(Task task) {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer h(Context context, Intent intent) {
        return Integer.valueOf(ServiceStarter.b().startMessagingService(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer i(Task task) {
        return 403;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task j(Context context, Intent intent, boolean z10, Task task) {
        return (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) ? e(context, intent, z10).continueWith(new androidx.media3.exoplayer.offline.a(), new Continuation() { // from class: com.google.firebase.messaging.f
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return FcmBroadcastProcessor.i(task2);
            }
        }) : task;
    }

    @VisibleForTesting
    public static void reset() {
        synchronized (f29877c) {
            f29878d = null;
        }
    }

    @VisibleForTesting
    public static void setServiceConnection(WithinAppServiceConnection withinAppServiceConnection) {
        synchronized (f29877c) {
            f29878d = withinAppServiceConnection;
        }
    }

    @KeepForSdk
    public Task<Integer> process(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return startMessagingService(this.f29879a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> startMessagingService(final Context context, final Intent intent) {
        boolean z10 = PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? Tasks.call(this.f29880b, new Callable() { // from class: com.google.firebase.messaging.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FcmBroadcastProcessor.h(context, intent);
            }
        }).continueWithTask(this.f29880b, new Continuation() { // from class: com.google.firebase.messaging.e
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return FcmBroadcastProcessor.j(context, intent, z11, task);
            }
        }) : e(context, intent, z11);
    }

    public FcmBroadcastProcessor(Context context, ExecutorService executorService) {
        this.f29879a = context;
        this.f29880b = executorService;
    }
}
