package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements n {
    public static final E BEFORE_ROC;
    public static final E ROC;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ E[] f76988a;

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f76988a.clone();
    }

    static {
        E e10 = new E("BEFORE_ROC", 0);
        BEFORE_ROC = e10;
        E e11 = new E("ROC", 1);
        ROC = e11;
        f76988a = new E[]{e10, e11};
    }

    @Override // j$.time.chrono.n
    public final int p() {
        return ordinal();
    }
}
