package com.audiomob.sdk.data.enums;

import com.ironsource.mediationsdk.l;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalBannerSize {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InternalBannerSize[] $VALUES;

    @Nullable
    private final BannerSize bannerSize;
    public static final InternalBannerSize NO_BANNER = new InternalBannerSize("NO_BANNER", 0, null);
    public static final InternalBannerSize MEDIUM_RECTANGLE = new InternalBannerSize(l.f38104g, 1, BannerSize.MEDIUM_RECTANGLE);
    public static final InternalBannerSize MOBILE_LEADERBOARD = new InternalBannerSize("MOBILE_LEADERBOARD", 2, BannerSize.MOBILE_LEADERBOARD);

    private static final /* synthetic */ InternalBannerSize[] $values() {
        return new InternalBannerSize[]{NO_BANNER, MEDIUM_RECTANGLE, MOBILE_LEADERBOARD};
    }

    static {
        InternalBannerSize[] internalBannerSizeArr$values = $values();
        $VALUES = internalBannerSizeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(internalBannerSizeArr$values);
    }

    private InternalBannerSize(String str, int i10, BannerSize bannerSize) {
        this.bannerSize = bannerSize;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static InternalBannerSize valueOf(String str) {
        return (InternalBannerSize) Enum.valueOf(InternalBannerSize.class, str);
    }

    public static InternalBannerSize[] values() {
        return (InternalBannerSize[]) $VALUES.clone();
    }

    @Nullable
    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }
}
