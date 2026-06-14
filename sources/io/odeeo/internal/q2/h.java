package io.odeeo.internal.q2;

/* JADX INFO: loaded from: classes10.dex */
public class h extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f74066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient r<?> f74067c;

    public h(r<?> rVar) {
        super(a(rVar));
        this.f74065a = rVar.code();
        this.f74066b = rVar.message();
        this.f74067c = rVar;
    }

    public static String a(r<?> rVar) {
        w.a(rVar, "response == null");
        return "HTTP " + rVar.code() + " " + rVar.message();
    }

    public int code() {
        return this.f74065a;
    }

    public String message() {
        return this.f74066b;
    }

    public r<?> response() {
        return this.f74067c;
    }
}
