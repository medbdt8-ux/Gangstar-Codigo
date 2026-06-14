package kotlin.io.path;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class OnErrorResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OnErrorResult f77836a = new OnErrorResult("SKIP_SUBTREE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OnErrorResult f77837b = new OnErrorResult("TERMINATE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ OnErrorResult[] f77838c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77839e;

    static {
        OnErrorResult[] onErrorResultArrD = d();
        f77838c = onErrorResultArrD;
        f77839e = EnumEntriesKt.enumEntries(onErrorResultArrD);
    }

    private OnErrorResult(String str, int i10) {
    }

    private static final /* synthetic */ OnErrorResult[] d() {
        return new OnErrorResult[]{f77836a, f77837b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77839e;
    }

    public static OnErrorResult valueOf(String str) {
        return (OnErrorResult) Enum.valueOf(OnErrorResult.class, str);
    }

    public static OnErrorResult[] values() {
        return (OnErrorResult[]) f77838c.clone();
    }
}
