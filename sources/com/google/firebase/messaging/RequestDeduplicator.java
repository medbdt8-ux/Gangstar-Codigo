package com.google.firebase.messaging;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
class RequestDeduplicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f29952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f29953b = new ArrayMap();

    interface GetTokenRequest {
        Task<String> start();
    }

    RequestDeduplicator(Executor executor) {
        this.f29952a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task c(String str, Task task) {
        synchronized (this) {
            this.f29953b.remove(str);
        }
        return task;
    }

    synchronized Task b(final String str, GetTokenRequest getTokenRequest) {
        Task task = (Task) this.f29953b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task<TContinuationResult> taskContinueWithTask = getTokenRequest.start().continueWithTask(this.f29952a, new Continuation() { // from class: com.google.firebase.messaging.g0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return this.f30031a.c(str, task2);
            }
        });
        this.f29953b.put(str, taskContinueWithTask);
        return taskContinueWithTask;
    }
}
