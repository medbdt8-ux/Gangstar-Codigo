package com.moloco.sdk.internal;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class o implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f48201a = new o("AD_LOAD_LIMIT_REACHED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f48202b = new o("BID_LOAD_ERROR_CANNOT_PROCESS_BID_RESPONSE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f48203c = new o("BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f48204e = new o("AD_SHOW_ERROR_NOT_LOADED", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f48205f = new o("AD_SHOW_ERROR_ALREADY_DISPLAYING", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o[] f48206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ kc.a f48207h;

    static {
        o[] oVarArrB = b();
        f48206g = oVarArrB;
        f48207h = EnumEntriesKt.enumEntries(oVarArrB);
    }

    public o(String str, int i10) {
    }

    public static final /* synthetic */ o[] b() {
        return new o[]{f48201a, f48202b, f48203c, f48204e, f48205f};
    }

    @NotNull
    public static kc.a c() {
        return f48207h;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f48206g.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
