package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import androidx.webkit.Profile;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f50360b = new t("Loading", 0, "loading");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f50361c = new t(Profile.DEFAULT_PROFILE_NAME, 1, BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f50362e = new t("Resized", 2, "resized");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f50363f = new t("Expanded", 3, "expanded");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f50364g = new t("Hidden", 4, TJAdUnitConstants.String.HIDDEN);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t[] f50365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50366i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f50367a;

    static {
        t[] tVarArrA = a();
        f50365h = tVarArrA;
        f50366i = EnumEntriesKt.enumEntries(tVarArrA);
    }

    public t(String str, int i10, String str2) {
        this.f50367a = str2;
    }

    public static final /* synthetic */ t[] a() {
        return new t[]{f50360b, f50361c, f50362e, f50363f, f50364g};
    }

    @NotNull
    public static kc.a b() {
        return f50366i;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f50365h.clone();
    }

    @NotNull
    public final String c() {
        return this.f50367a;
    }
}
