package com.apm.insight.b;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile f f6196a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f6197c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6198b;

    private f(@NonNull Context context) {
        this.f6198b = new b(context);
        g gVar = new g();
        f6197c = gVar;
        gVar.a();
    }

    public static f a(Context context) {
        if (f6196a == null) {
            synchronized (f.class) {
                try {
                    if (f6196a == null) {
                        f6196a = new f(context);
                    }
                } finally {
                }
            }
        }
        return f6196a;
    }

    public static g b() {
        return f6197c;
    }

    public final void c() {
        this.f6198b.a();
    }

    public final void d() {
        this.f6198b.b();
    }

    public final b a() {
        return this.f6198b;
    }
}
