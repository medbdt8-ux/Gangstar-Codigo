package io.odeeo.internal.v0;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g {
    public static g compile(String str) {
        return t.a(str);
    }

    public static boolean isPcreLike() {
        return t.b();
    }

    public abstract int flags();

    public abstract f matcher(CharSequence charSequence);

    public abstract String pattern();

    public abstract String toString();
}
