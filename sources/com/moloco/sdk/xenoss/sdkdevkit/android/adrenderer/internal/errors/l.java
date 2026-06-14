package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f50045a = new l("VAST_AD_EXOPLAYER_VIDEO_LAYER_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f50046b = new l("VAST_AD_EXOPLAYER_STYLED_PLAYER_VIEW_INFLATE_EXCEPTION_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f50047c = new l("VAST_AD_EXOPLAYER_SET_MEDIA_ITEM_EXCEPTION_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f50048e = new l("VAST_AD_EXOPLAYER_SET_MEDIA_FILE_NOT_EXISTS_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f50049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f50050g;

    static {
        l[] lVarArrB = b();
        f50049f = lVarArrB;
        f50050g = EnumEntriesKt.enumEntries(lVarArrB);
    }

    public l(String str, int i10) {
    }

    public static final /* synthetic */ l[] b() {
        return new l[]{f50045a, f50046b, f50047c, f50048e};
    }

    @NotNull
    public static kc.a c() {
        return f50050g;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f50049f.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
