package kotlinx.coroutines.selects;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class TrySelectDetailedResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TrySelectDetailedResult f79079a = new TrySelectDetailedResult("SUCCESSFUL", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TrySelectDetailedResult f79080b = new TrySelectDetailedResult("REREGISTER", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TrySelectDetailedResult f79081c = new TrySelectDetailedResult("CANCELLED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TrySelectDetailedResult f79082e = new TrySelectDetailedResult("ALREADY_SELECTED", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ TrySelectDetailedResult[] f79083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kc.a f79084g;

    static {
        TrySelectDetailedResult[] trySelectDetailedResultArrD = d();
        f79083f = trySelectDetailedResultArrD;
        f79084g = EnumEntriesKt.enumEntries(trySelectDetailedResultArrD);
    }

    private TrySelectDetailedResult(String str, int i10) {
    }

    private static final /* synthetic */ TrySelectDetailedResult[] d() {
        return new TrySelectDetailedResult[]{f79079a, f79080b, f79081c, f79082e};
    }

    @NotNull
    public static kc.a getEntries() {
        return f79084g;
    }

    public static TrySelectDetailedResult valueOf(String str) {
        return (TrySelectDetailedResult) Enum.valueOf(TrySelectDetailedResult.class, str);
    }

    public static TrySelectDetailedResult[] values() {
        return (TrySelectDetailedResult[]) f79083f.clone();
    }
}
