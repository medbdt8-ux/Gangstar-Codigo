package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class g9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g9 f65855a = new g9("InvalidCode", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g9 f65856b = new g9("NotEnabled", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g9 f65857c = new g9("Success", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ g9[] f65858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f65859e;

    static {
        g9[] g9VarArrA = a();
        f65858d = g9VarArrA;
        f65859e = EnumEntriesKt.enumEntries(g9VarArrA);
    }

    private g9(String str, int i10) {
    }

    private static final /* synthetic */ g9[] a() {
        return new g9[]{f65855a, f65856b, f65857c};
    }

    public static g9 valueOf(String str) {
        return (g9) Enum.valueOf(g9.class, str);
    }

    public static g9[] values() {
        return (g9[]) f65858d.clone();
    }
}
