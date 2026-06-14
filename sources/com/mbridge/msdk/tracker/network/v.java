package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.tracker.network.b;

/* JADX INFO: loaded from: classes8.dex */
public class v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f45856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f45857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f45858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45859d;

    public interface a {
        void a(b0 b0Var);
    }

    public interface b<T> {
        void a(T t10);
    }

    private v(T t10, b.a aVar) {
        this.f45859d = false;
        this.f45856a = t10;
        this.f45857b = aVar;
        this.f45858c = null;
    }

    public static <T> v<T> a(T t10, b.a aVar) {
        return new v<>(t10, aVar);
    }

    public static <T> v<T> a(b0 b0Var) {
        return new v<>(b0Var);
    }

    public boolean a() {
        return this.f45858c == null;
    }

    private v(b0 b0Var) {
        this.f45859d = false;
        this.f45856a = null;
        this.f45857b = null;
        this.f45858c = b0Var;
    }
}
