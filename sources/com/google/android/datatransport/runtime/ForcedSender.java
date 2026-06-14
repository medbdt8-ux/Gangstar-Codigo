package com.google.android.datatransport.runtime;

import android.annotation.SuppressLint;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.logging.Logging;

/* JADX INFO: loaded from: classes5.dex */
public final class ForcedSender {
    @SuppressLint({"DiscouragedApi"})
    @WorkerThread
    public static void sendBlocking(y1.b bVar, Priority priority) {
        if (!(bVar instanceof l)) {
            Logging.w("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", bVar);
        } else {
            TransportRuntime.getInstance().getUploader().logAndUpdateState(((l) bVar).b().withPriority(priority), 1);
        }
    }
}
