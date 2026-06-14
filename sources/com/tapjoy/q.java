package com.tapjoy;

import android.app.ProgressDialog;
import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f53519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f53521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53523f;

    public q(TJAdUnitJSBridge tJAdUnitJSBridge, boolean z10, Context context, String str, String str2, String str3) {
        this.f53523f = tJAdUnitJSBridge;
        this.f53518a = z10;
        this.f53519b = context;
        this.f53520c = str;
        this.f53521d = str2;
        this.f53522e = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53518a) {
            this.f53523f.f52979d = ProgressDialog.show(this.f53519b, this.f53520c, this.f53521d);
        } else {
            ProgressDialog progressDialog = this.f53523f.f52979d;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            this.f53523f.invokeJSCallback(this.f53522e, Boolean.TRUE);
        }
    }
}
