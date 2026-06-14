package kotlin;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class DeprecationLevel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DeprecationLevel f77498a = new DeprecationLevel("WARNING", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DeprecationLevel f77499b = new DeprecationLevel("ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DeprecationLevel f77500c = new DeprecationLevel("HIDDEN", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ DeprecationLevel[] f77501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77502f;

    static {
        DeprecationLevel[] deprecationLevelArrD = d();
        f77501e = deprecationLevelArrD;
        f77502f = EnumEntriesKt.enumEntries(deprecationLevelArrD);
    }

    private DeprecationLevel(String str, int i10) {
    }

    private static final /* synthetic */ DeprecationLevel[] d() {
        return new DeprecationLevel[]{f77498a, f77499b, f77500c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77502f;
    }

    public static DeprecationLevel valueOf(String str) {
        return (DeprecationLevel) Enum.valueOf(DeprecationLevel.class, str);
    }

    public static DeprecationLevel[] values() {
        return (DeprecationLevel[]) f77501e.clone();
    }
}
