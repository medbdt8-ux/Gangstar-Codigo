package kotlin.io.path;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CopyActionResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyActionResult f77831a = new CopyActionResult("CONTINUE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyActionResult f77832b = new CopyActionResult("SKIP_SUBTREE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyActionResult f77833c = new CopyActionResult("TERMINATE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ CopyActionResult[] f77834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77835f;

    static {
        CopyActionResult[] copyActionResultArrD = d();
        f77834e = copyActionResultArrD;
        f77835f = EnumEntriesKt.enumEntries(copyActionResultArrD);
    }

    private CopyActionResult(String str, int i10) {
    }

    private static final /* synthetic */ CopyActionResult[] d() {
        return new CopyActionResult[]{f77831a, f77832b, f77833c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77835f;
    }

    public static CopyActionResult valueOf(String str) {
        return (CopyActionResult) Enum.valueOf(CopyActionResult.class, str);
    }

    public static CopyActionResult[] values() {
        return (CopyActionResult[]) f77834e.clone();
    }
}
