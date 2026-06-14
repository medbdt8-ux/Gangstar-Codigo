package io.odeeo.internal.d;

/* JADX INFO: loaded from: classes10.dex */
public final class s extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71236a;

    public s(int i10) {
        super(a(i10));
        this.f71236a = i10;
    }

    public static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
