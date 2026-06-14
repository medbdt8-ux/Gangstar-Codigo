package com.kpadplayer.general.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KPAsyncTask<Result> {
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private Handler handler;

    protected KPAsyncTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$1() {
        final Result resultDoInBackground = doInBackground();
        getHandler().post(new Runnable() { // from class: com.kpadplayer.general.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f40041a.lambda$execute$0(resultDoInBackground);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$execute$2() {
        onPreExecute();
        this.executor.execute(new Runnable() { // from class: com.kpadplayer.general.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f40040a.lambda$execute$1();
            }
        });
    }

    public void cancel() {
        ExecutorService executorService = this.executor;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    protected abstract Result doInBackground();

    public void execute() {
        getHandler().post(new Runnable() { // from class: com.kpadplayer.general.utils.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f40043a.lambda$execute$2();
            }
        });
    }

    public Handler getHandler() {
        if (this.handler == null) {
            synchronized (KPAsyncTask.class) {
                this.handler = new Handler(Looper.getMainLooper());
            }
        }
        return this.handler;
    }

    public boolean isCancelled() {
        ExecutorService executorService = this.executor;
        return executorService == null || executorService.isTerminated() || this.executor.isShutdown();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: onPostExecute, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$execute$0(Result result);

    protected void onPreExecute() {
    }
}
