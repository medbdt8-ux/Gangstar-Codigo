package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ie f66101a = new ie("NONE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ie f66102b = new ie("UPPER_CASE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ie f66103c = new ie("LOWER_CASE", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ie[] f66104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f66105e;

    static {
        ie[] ieVarArrA = a();
        f66104d = ieVarArrA;
        f66105e = EnumEntriesKt.enumEntries(ieVarArrA);
    }

    private ie(String str, int i10) {
    }

    private static final /* synthetic */ ie[] a() {
        return new ie[]{f66101a, f66102b, f66103c};
    }

    public static ie valueOf(String str) {
        return (ie) Enum.valueOf(ie.class, str);
    }

    public static ie[] values() {
        return (ie[]) f66104d.clone();
    }
}
