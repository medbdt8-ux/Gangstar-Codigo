package j$.time;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f76960a;

    static {
        int[] iArr = new int[j$.time.temporal.a.values().length];
        f76960a = iArr;
        try {
            iArr[j$.time.temporal.a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f76960a[j$.time.temporal.a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
