package com.google.firebase.crashlytics.internal.concurrency;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsWorker implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f28940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f28941b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Task f28942c = Tasks.forResult(null);

    CrashlyticsWorker(ExecutorService executorService) {
        this.f28940a = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task i(Callable callable, Task task) {
        return Tasks.forResult(callable.call());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task j(Runnable runnable, Task task) {
        runnable.run();
        return Tasks.forResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task k(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task l(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task m(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task n(SuccessContinuation successContinuation, Task task) {
        return task.isSuccessful() ? successContinuation.then(task.getResult()) : task.getException() != null ? Tasks.forException(task.getException()) : Tasks.forCanceled();
    }

    @VisibleForTesting
    public void await() throws ExecutionException, InterruptedException, TimeoutException {
        Tasks.await(submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.concurrency.d
            @Override // java.lang.Runnable
            public final void run() {
                CrashlyticsWorker.h();
            }
        }), 30L, TimeUnit.SECONDS);
        Thread.sleep(1L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f28940a.execute(runnable);
    }

    public ExecutorService getExecutor() {
        return this.f28940a;
    }

    public <T> Task<T> submit(final Callable<T> callable) {
        Task<T> taskContinueWithTask;
        synchronized (this.f28941b) {
            taskContinueWithTask = this.f28942c.continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.c
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.i(callable, task);
                }
            });
            this.f28942c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public <T> Task<T> submitTask(final Callable<Task<T>> callable) {
        Task<T> taskContinueWithTask;
        synchronized (this.f28941b) {
            taskContinueWithTask = this.f28942c.continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.e
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.k(callable, task);
                }
            });
            this.f28942c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public <T, R> Task<R> submitTaskOnSuccess(final Callable<Task<T>> callable, final SuccessContinuation<T, R> successContinuation) {
        Task<R> taskContinueWithTask;
        synchronized (this.f28941b) {
            taskContinueWithTask = this.f28942c.continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.g
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.m(callable, task);
                }
            }).continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.h
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.n(successContinuation, task);
                }
            });
            this.f28942c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public Task<Void> submit(final Runnable runnable) {
        Task<Void> taskContinueWithTask;
        synchronized (this.f28941b) {
            taskContinueWithTask = this.f28942c.continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.b
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.j(runnable, task);
                }
            });
            this.f28942c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public <T, R> Task<R> submitTask(final Callable<Task<T>> callable, Continuation<T, Task<R>> continuation) {
        Task<R> taskContinueWithTask;
        synchronized (this.f28941b) {
            taskContinueWithTask = this.f28942c.continueWithTask(this.f28940a, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.f
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.l(callable, task);
                }
            }).continueWithTask(this.f28940a, continuation);
            this.f28942c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }
}
