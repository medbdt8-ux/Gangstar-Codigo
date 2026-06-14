package kotlin.internal;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class RequireKotlinVersionKind {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RequireKotlinVersionKind f77740a = new RequireKotlinVersionKind("LANGUAGE_VERSION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RequireKotlinVersionKind f77741b = new RequireKotlinVersionKind("COMPILER_VERSION", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RequireKotlinVersionKind f77742c = new RequireKotlinVersionKind("API_VERSION", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ RequireKotlinVersionKind[] f77743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ a f77744f;

    static {
        RequireKotlinVersionKind[] requireKotlinVersionKindArrD = d();
        f77743e = requireKotlinVersionKindArrD;
        f77744f = EnumEntriesKt.enumEntries(requireKotlinVersionKindArrD);
    }

    private RequireKotlinVersionKind(String str, int i10) {
    }

    private static final /* synthetic */ RequireKotlinVersionKind[] d() {
        return new RequireKotlinVersionKind[]{f77740a, f77741b, f77742c};
    }

    @NotNull
    public static a getEntries() {
        return f77744f;
    }

    public static RequireKotlinVersionKind valueOf(String str) {
        return (RequireKotlinVersionKind) Enum.valueOf(RequireKotlinVersionKind.class, str);
    }

    public static RequireKotlinVersionKind[] values() {
        return (RequireKotlinVersionKind[]) f77743e.clone();
    }
}
