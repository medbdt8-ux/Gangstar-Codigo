package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public abstract class IABAsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f19817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Bundle f19818c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f19819a;

        a(Integer num) {
            this.f19819a = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (IABAsyncTask.this.f19816a) {
                    IABAsyncTask.this.c();
                } else {
                    IABAsyncTask.this.d(this.f19819a);
                }
            } catch (Exception e10) {
                IABAsyncTask.dbg_exception(e10);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f19821a;

        b(Bundle bundle) {
            this.f19821a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            Integer numA = IABAsyncTask.this.a(this.f19821a);
            numA.intValue();
            IABAsyncTask.this.b(numA);
        }
    }

    public IABAsyncTask() {
        this.f19817b = null;
        this.f19818c = null;
        this.f19816a = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Integer num) {
        Context context = this.f19817b;
        if (context == null) {
            return;
        }
        ((Activity) context).runOnUiThread(new a(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dbg_exception(Exception exc) {
    }

    protected abstract Integer a(Bundle bundle);

    protected void c() {
    }

    public final void cancel(boolean z10) {
        this.f19816a = z10;
    }

    protected void d(Integer num) {
    }

    protected void e() {
    }

    public final void execute(Bundle bundle, Context context) {
        this.f19817b = context;
        this.f19818c = bundle;
        e();
        new Thread(new b(bundle)).start();
    }

    public final boolean isCancelled() {
        return this.f19816a;
    }

    public IABAsyncTask(Bundle bundle) {
        this.f19817b = null;
        try {
            this.f19816a = false;
            this.f19818c = bundle;
        } catch (Exception e10) {
            dbg_exception(e10);
        }
    }

    public final void execute(Context context) {
        execute(new Bundle(this.f19818c), context);
    }
}
