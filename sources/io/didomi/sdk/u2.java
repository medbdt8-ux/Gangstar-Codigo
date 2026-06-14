package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u2 f67942a = new u2("NOTICE_DESCRIPTION", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u2 f67943b = new u2("NOTICE_TITLE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u2 f67944c = new u2("PREFERENCES_DESCRIPTION", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u2 f67945d = new u2("PREFERENCES_TITLE", 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u2 f67946e = new u2("PRIMARY", 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u2 f67947f = new u2("SECONDARY", 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ u2[] f67948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ kc.a f67949h;

    static {
        u2[] u2VarArrA = a();
        f67948g = u2VarArrA;
        f67949h = EnumEntriesKt.enumEntries(u2VarArrA);
    }

    private u2(String str, int i10) {
    }

    private static final /* synthetic */ u2[] a() {
        return new u2[]{f67942a, f67943b, f67944c, f67945d, f67946e, f67947f};
    }

    public static u2 valueOf(String str) {
        return (u2) Enum.valueOf(u2.class, str);
    }

    public static u2[] values() {
        return (u2[]) f67948g.clone();
    }
}
