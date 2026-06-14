package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class em {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final em f65649a = new em("Purpose", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final em f65650b = new em("Category", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final em f65651c = new em("PurposeConsent", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final em f65652d = new em("PurposeLI", 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ em[] f65653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f65654f;

    static {
        em[] emVarArrA = a();
        f65653e = emVarArrA;
        f65654f = EnumEntriesKt.enumEntries(emVarArrA);
    }

    private em(String str, int i10) {
    }

    private static final /* synthetic */ em[] a() {
        return new em[]{f65649a, f65650b, f65651c, f65652d};
    }

    @NotNull
    public static kc.a b() {
        return f65654f;
    }

    public static em valueOf(String str) {
        return (em) Enum.valueOf(em.class, str);
    }

    public static em[] values() {
        return (em[]) f65653e.clone();
    }
}
