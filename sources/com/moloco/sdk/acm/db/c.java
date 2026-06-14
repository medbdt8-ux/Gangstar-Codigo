package com.moloco.sdk.acm.db;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f47716a = new c("TIMER", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f47717b = new c("COUNT", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f47718c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f47719e;

    static {
        c[] cVarArrA = a();
        f47718c = cVarArrA;
        f47719e = EnumEntriesKt.enumEntries(cVarArrA);
    }

    public c(String str, int i10) {
    }

    public static final /* synthetic */ c[] a() {
        return new c[]{f47716a, f47717b};
    }

    @NotNull
    public static kc.a b() {
        return f47719e;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f47718c.clone();
    }
}
