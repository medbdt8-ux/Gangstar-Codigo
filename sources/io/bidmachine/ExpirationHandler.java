package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.core.Utils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class ExpirationHandler {
    private final long expirationTimeMs;

    @NonNull
    private final c expiredTask;

    @NonNull
    private final AtomicBoolean isExpireTrackerSubscribed;

    @NonNull
    private final TaskScheduler taskScheduler;

    public interface Listener {
        void onExpired();
    }

    public interface TaskScheduler {
        void cancelTask(@NonNull ia.b bVar);

        void scheduleTask(@NonNull ia.b bVar, long j10);
    }

    private static class b implements TaskScheduler {
        private b() {
        }

        @Override // io.bidmachine.ExpirationHandler.TaskScheduler
        public void cancelTask(@NonNull ia.b bVar) {
            bVar.setCancel(true);
            Utils.cancelBackgroundThreadTask(bVar);
        }

        @Override // io.bidmachine.ExpirationHandler.TaskScheduler
        public void scheduleTask(@NonNull ia.b bVar, long j10) {
            bVar.setCancel(false);
            Utils.onBackgroundThread(bVar, j10);
        }
    }

    private static class c extends ia.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f55420b;

        public c(@NonNull Listener listener) {
            this.f55420b = new WeakReference(listener);
        }

        @Override // ia.b
        public void runTask() {
            Listener listener = (Listener) this.f55420b.get();
            if (listener != null) {
                listener.onExpired();
            }
        }
    }

    public ExpirationHandler(long j10, @NonNull Listener listener) {
        this(j10, listener, new b());
    }

    @NonNull
    TaskScheduler getTaskScheduler() {
        return this.taskScheduler;
    }

    public void start() {
        if (this.expirationTimeMs <= 0 || !this.isExpireTrackerSubscribed.compareAndSet(false, true)) {
            return;
        }
        this.taskScheduler.scheduleTask(this.expiredTask, this.expirationTimeMs);
    }

    public void stop() {
        this.isExpireTrackerSubscribed.set(false);
        this.taskScheduler.cancelTask(this.expiredTask);
    }

    public ExpirationHandler(long j10, @NonNull Listener listener, @NonNull TaskScheduler taskScheduler) {
        this.expiredTask = new c(listener);
        this.expirationTimeMs = j10;
        this.taskScheduler = taskScheduler;
        this.isExpireTrackerSubscribed = new AtomicBoolean(false);
    }
}
