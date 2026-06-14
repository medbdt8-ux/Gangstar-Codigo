package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.os.Bundle;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19516a = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f19517a;

        a(Integer num) {
            this.f19517a = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (AsyncTask.this.f19516a) {
                    AsyncTask.this.c();
                } else {
                    AsyncTask.this.d(this.f19517a);
                }
            } catch (Exception unused) {
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f19519a;

        b(Bundle bundle) {
            this.f19519a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            Integer numA = AsyncTask.this.a(this.f19519a);
            numA.intValue();
            AsyncTask.this.b(numA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Integer num) {
        SUtils.runOnUiThread(new a(num));
    }

    protected abstract Integer a(Bundle bundle);

    protected void c() {
    }

    public final void cancel(boolean z10) {
        this.f19516a = z10;
    }

    protected void d(Integer num) {
    }

    protected void e() {
    }

    public final void execute(Bundle bundle) {
        e();
        new Thread(new b(bundle)).start();
    }

    public final boolean isCancelled() {
        return this.f19516a;
    }
}
