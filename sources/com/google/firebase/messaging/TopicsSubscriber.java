package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
class TopicsSubscriber {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f29983i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Metadata f29985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GmsRpc f29986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f29987d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f29989f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TopicsStore f29991h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f29988e = new ArrayMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29990g = false;

    private TopicsSubscriber(FirebaseMessaging firebaseMessaging, Metadata metadata, TopicsStore topicsStore, GmsRpc gmsRpc, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f29987d = firebaseMessaging;
        this.f29985b = metadata;
        this.f29991h = topicsStore;
        this.f29986c = gmsRpc;
        this.f29984a = context;
        this.f29989f = scheduledExecutorService;
    }

    private void b(TopicOperation topicOperation, TaskCompletionSource taskCompletionSource) {
        ArrayDeque arrayDeque;
        synchronized (this.f29988e) {
            try {
                String strSerialize = topicOperation.serialize();
                if (this.f29988e.containsKey(strSerialize)) {
                    arrayDeque = (ArrayDeque) this.f29988e.get(strSerialize);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f29988e.put(strSerialize, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(Task task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e = e10;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e12) {
            e = e12;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void d(String str) throws IOException {
        c(this.f29986c.n(this.f29987d.q(), str));
    }

    private void e(String str) throws IOException {
        c(this.f29986c.o(this.f29987d.q(), str));
    }

    static Task f(final FirebaseMessaging firebaseMessaging, final Metadata metadata, final GmsRpc gmsRpc, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TopicsSubscriber.j(context, scheduledExecutorService, firebaseMessaging, metadata, gmsRpc);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TopicsSubscriber j(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) {
        return new TopicsSubscriber(firebaseMessaging, metadata, TopicsStore.getInstance(context, scheduledExecutorService), gmsRpc, context, scheduledExecutorService);
    }

    private void k(TopicOperation topicOperation) {
        synchronized (this.f29988e) {
            try {
                String strSerialize = topicOperation.serialize();
                if (this.f29988e.containsKey(strSerialize)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f29988e.get(strSerialize);
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                    if (taskCompletionSource != null) {
                        taskCompletionSource.setResult(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f29988e.remove(strSerialize);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        if (i()) {
            return;
        }
        t(0L);
    }

    boolean g() {
        return this.f29991h.b() != null;
    }

    synchronized boolean i() {
        return this.f29990g;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean l(com.google.firebase.messaging.TopicOperation r7) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.l(com.google.firebase.messaging.TopicOperation):boolean");
    }

    void m(Runnable runnable, long j10) {
        this.f29989f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    Task n(TopicOperation topicOperation) {
        this.f29991h.a(topicOperation);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        b(topicOperation, taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    synchronized void o(boolean z10) {
        this.f29990g = z10;
    }

    void q() {
        if (g()) {
            p();
        }
    }

    Task r(String str) {
        Task taskN = n(TopicOperation.subscribe(str));
        q();
        return taskN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (h() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean s() {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.TopicsStore r0 = r2.f29991h     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.TopicOperation r0 = r0.b()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1c
            boolean r0 = h()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L2e
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            r0 = 1
            return r0
        L1c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            boolean r1 = r2.l(r0)
            if (r1 != 0) goto L25
            r0 = 0
            return r0
        L25:
            com.google.firebase.messaging.TopicsStore r1 = r2.f29991h
            r1.d(r0)
            r2.k(r0)
            goto L0
        L2e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.s():boolean");
    }

    void t(long j10) {
        m(new TopicsSyncTask(this, this.f29984a, this.f29985b, Math.min(Math.max(30L, 2 * j10), f29983i)), j10);
        o(true);
    }

    Task u(String str) {
        Task taskN = n(TopicOperation.unsubscribe(str));
        q();
        return taskN;
    }
}
