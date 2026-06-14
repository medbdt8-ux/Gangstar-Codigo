package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class G {
    public static final G ALWAYS;
    public static final G EXCEEDS_PAD;
    public static final G NEVER;
    public static final G NORMAL;
    public static final G NOT_NEGATIVE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ G[] f77070a;

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f77070a.clone();
    }

    static {
        G g10 = new G("NORMAL", 0);
        NORMAL = g10;
        G g11 = new G("ALWAYS", 1);
        ALWAYS = g11;
        G g12 = new G("NEVER", 2);
        NEVER = g12;
        G g13 = new G("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = g13;
        G g14 = new G("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = g14;
        f77070a = new G[]{g10, g11, g12, g13, g14};
    }

    final boolean p(boolean z10, boolean z11, boolean z12) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return (z10 && z11) ? false : true;
        }
        if (iOrdinal == 1 || iOrdinal == 4) {
            return true;
        }
        return (z11 || z12) ? false : true;
    }
}
