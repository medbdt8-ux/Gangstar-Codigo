package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
final class TopicsStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference f29979d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f29980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferencesQueue f29981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f29982c;

    private TopicsStore(SharedPreferences sharedPreferences, Executor executor) {
        this.f29982c = executor;
        this.f29980a = sharedPreferences;
    }

    private synchronized void c() {
        this.f29981b = SharedPreferencesQueue.d(this.f29980a, "topic_operation_queue", ",", this.f29982c);
    }

    @WorkerThread
    public static synchronized TopicsStore getInstance(Context context, Executor executor) {
        TopicsStore topicsStore;
        try {
            WeakReference weakReference = f29979d;
            topicsStore = weakReference != null ? (TopicsStore) weakReference.get() : null;
            if (topicsStore == null) {
                topicsStore = new TopicsStore(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                topicsStore.c();
                f29979d = new WeakReference(topicsStore);
            }
        } catch (Throwable th) {
            throw th;
        }
        return topicsStore;
    }

    synchronized boolean a(TopicOperation topicOperation) {
        return this.f29981b.add(topicOperation.serialize());
    }

    synchronized TopicOperation b() {
        return TopicOperation.a(this.f29981b.peek());
    }

    synchronized boolean d(TopicOperation topicOperation) {
        return this.f29981b.remove(topicOperation.serialize());
    }
}
