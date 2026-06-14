package com.moloco.sdk.acm;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f47804a = new f("INITIALIZED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f47805b = new f("INITIALIZING", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f47806c = new f("UNINITIALIZED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f47807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kc.a f47808f;

    static {
        f[] fVarArrA = a();
        f47807e = fVarArrA;
        f47808f = EnumEntriesKt.enumEntries(fVarArrA);
    }

    public f(String str, int i10) {
    }

    public static final /* synthetic */ f[] a() {
        return new f[]{f47804a, f47805b, f47806c};
    }

    @NotNull
    public static kc.a b() {
        return f47808f;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f47807e.clone();
    }
}
