package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class F {
    public static final F LENIENT;
    public static final F SMART;
    public static final F STRICT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ F[] f77069a;

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) f77069a.clone();
    }

    static {
        F f10 = new F("STRICT", 0);
        STRICT = f10;
        F f11 = new F(com.ironsource.mediationsdk.l.f38102e, 1);
        SMART = f11;
        F f12 = new F("LENIENT", 2);
        LENIENT = f12;
        f77069a = new F[]{f10, f11, f12};
    }
}
