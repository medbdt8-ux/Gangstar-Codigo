package kotlin;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class RequiresOptIn$Level {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RequiresOptIn$Level f77509a = new RequiresOptIn$Level("WARNING", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RequiresOptIn$Level f77510b = new RequiresOptIn$Level("ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ RequiresOptIn$Level[] f77511c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77512e;

    static {
        RequiresOptIn$Level[] requiresOptIn$LevelArrD = d();
        f77511c = requiresOptIn$LevelArrD;
        f77512e = EnumEntriesKt.enumEntries(requiresOptIn$LevelArrD);
    }

    private RequiresOptIn$Level(String str, int i10) {
    }

    private static final /* synthetic */ RequiresOptIn$Level[] d() {
        return new RequiresOptIn$Level[]{f77509a, f77510b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77512e;
    }

    public static RequiresOptIn$Level valueOf(String str) {
        return (RequiresOptIn$Level) Enum.valueOf(RequiresOptIn$Level.class, str);
    }

    public static RequiresOptIn$Level[] values() {
        return (RequiresOptIn$Level[]) f77511c.clone();
    }
}
