package kotlin.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f78302a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f78303b;

    static {
        String property = System.getProperty("line.separator");
        Intrinsics.checkNotNull(property);
        f78303b = property;
    }

    private y() {
    }
}
