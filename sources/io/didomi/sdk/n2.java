package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n2 f66887a = new n2("Mobile", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n2 f66888b = new n2("ConnectedTv", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ n2[] f66889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ kc.a f66890d;

    static {
        n2[] n2VarArrA = a();
        f66889c = n2VarArrA;
        f66890d = EnumEntriesKt.enumEntries(n2VarArrA);
    }

    private n2(String str, int i10) {
    }

    private static final /* synthetic */ n2[] a() {
        return new n2[]{f66887a, f66888b};
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f66889c.clone();
    }
}
