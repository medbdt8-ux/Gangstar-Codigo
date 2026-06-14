package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;

/* JADX INFO: loaded from: classes5.dex */
class WithinAppServiceBinder extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntentHandler f30005a;

    interface IntentHandler {
        Task<Void> handle(Intent intent);
    }

    WithinAppServiceBinder(IntentHandler intentHandler) {
        this.f30005a = intentHandler;
    }

    void c(final WithinAppServiceConnection.BindRequest bindRequest) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f30005a.handle(bindRequest.f30012a).addOnCompleteListener(new androidx.media3.exoplayer.offline.a(), new OnCompleteListener() { // from class: com.google.firebase.messaging.k0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                bindRequest.d();
            }
        });
    }
}
