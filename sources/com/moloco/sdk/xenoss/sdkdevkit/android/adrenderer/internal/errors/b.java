package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f49974a = new b("FULLSCREEN_AD_SHOW_FAILED_NO_SUPPORTED_TYPE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ b[] f49975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ kc.a f49976c;

    static {
        b[] bVarArrB = b();
        f49975b = bVarArrB;
        f49976c = EnumEntriesKt.enumEntries(bVarArrB);
    }

    public b(String str, int i10) {
    }

    public static final /* synthetic */ b[] b() {
        return new b[]{f49974a};
    }

    @NotNull
    public static kc.a c() {
        return f49976c;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f49975b.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
