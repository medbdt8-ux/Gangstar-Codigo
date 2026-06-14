package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f52285a = new b("DisplayStarted", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f52286b = new b("ClickThrough", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f52287c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kc.a f52288e;

    static {
        b[] bVarArrA = a();
        f52287c = bVarArrA;
        f52288e = EnumEntriesKt.enumEntries(bVarArrA);
    }

    public b(String str, int i10) {
    }

    public static final /* synthetic */ b[] a() {
        return new b[]{f52285a, f52286b};
    }

    @NotNull
    public static kc.a b() {
        return f52288e;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f52287c.clone();
    }
}
