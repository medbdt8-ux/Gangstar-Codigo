package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f51744b = new x("XmlParsing", 0, 100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f51745c = new x("Wrapper", 1, 300);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f51746e = new x("WrapperTimeout", 2, 301);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f51747f = new x("WrapperLimit", 3, 302);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f51748g = new x("WrapperNoAds", 4, 303);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f51749h = new x("Linear", 5, 400);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f51750i = new x("LinearFileNotFound", 6, 401);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f51751j = new x("LinearNotSupportedMedia", 7, 403);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f51752k = new x("Companion", 8, 600);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f51753l = new x("Undefined", 9, TypedValues.Custom.TYPE_INT);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ x[] f51754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ kc.a f51755n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f51756a;

    static {
        x[] xVarArrA = a();
        f51754m = xVarArrA;
        f51755n = EnumEntriesKt.enumEntries(xVarArrA);
    }

    public x(String str, int i10, int i11) {
        this.f51756a = i11;
    }

    public static final /* synthetic */ x[] a() {
        return new x[]{f51744b, f51745c, f51746e, f51747f, f51748g, f51749h, f51750i, f51751j, f51752k, f51753l};
    }

    @NotNull
    public static kc.a b() {
        return f51755n;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f51754m.clone();
    }

    public final int c() {
        return this.f51756a;
    }
}
