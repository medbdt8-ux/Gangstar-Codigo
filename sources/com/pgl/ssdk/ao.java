package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public class ao implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f52852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f52854c;

    public ao(Context context, int i10, Object[] objArr) {
        this.f52852a = context;
        this.f52853b = i10;
        this.f52854c = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f52853b == 222) {
                ak.a(this.f52852a).a();
            }
            byte[] bArr = (byte[]) com.pgl.ssdk.ces.a.meta(this.f52853b, this.f52852a, this.f52854c);
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            new ap(this.f52852a, this.f52853b).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
