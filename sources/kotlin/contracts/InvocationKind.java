package kotlin.contracts;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class InvocationKind {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InvocationKind f77707a = new InvocationKind("AT_MOST_ONCE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final InvocationKind f77708b = new InvocationKind("AT_LEAST_ONCE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InvocationKind f77709c = new InvocationKind("EXACTLY_ONCE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final InvocationKind f77710e = new InvocationKind("UNKNOWN", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ InvocationKind[] f77711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a f77712g;

    static {
        InvocationKind[] invocationKindArrD = d();
        f77711f = invocationKindArrD;
        f77712g = EnumEntriesKt.enumEntries(invocationKindArrD);
    }

    private InvocationKind(String str, int i10) {
    }

    private static final /* synthetic */ InvocationKind[] d() {
        return new InvocationKind[]{f77707a, f77708b, f77709c, f77710e};
    }

    @NotNull
    public static a getEntries() {
        return f77712g;
    }

    public static InvocationKind valueOf(String str) {
        return (InvocationKind) Enum.valueOf(InvocationKind.class, str);
    }

    public static InvocationKind[] values() {
        return (InvocationKind[]) f77711f.clone();
    }
}
