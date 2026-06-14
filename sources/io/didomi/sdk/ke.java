package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ke {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ke f66331a = new ke("Vendors", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ke f66332b = new ke("None", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ke[] f66333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ kc.a f66334d;

    static {
        ke[] keVarArrA = a();
        f66333c = keVarArrA;
        f66334d = EnumEntriesKt.enumEntries(keVarArrA);
    }

    private ke(String str, int i10) {
    }

    private static final /* synthetic */ ke[] a() {
        return new ke[]{f66331a, f66332b};
    }

    public static ke valueOf(String str) {
        return (ke) Enum.valueOf(ke.class, str);
    }

    public static ke[] values() {
        return (ke[]) f66333c.clone();
    }
}
