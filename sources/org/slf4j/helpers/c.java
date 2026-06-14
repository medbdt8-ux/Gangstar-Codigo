package org.slf4j.helpers;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f81490d = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f81492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f81493c;

    public c(String str) {
        this(str, null, null);
    }

    public Object[] getArgArray() {
        return this.f81493c;
    }

    public String getMessage() {
        return this.f81491a;
    }

    public Throwable getThrowable() {
        return this.f81492b;
    }

    public c(String str, Object[] objArr, Throwable th) {
        this.f81491a = str;
        this.f81492b = th;
        this.f81493c = objArr;
    }
}
