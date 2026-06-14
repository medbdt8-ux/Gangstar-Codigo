package com.audiomob.sdk.data.enums;

import com.ironsource.mediationsdk.l;
import java.util.NoSuchElementException;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class BannerSize {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ BannerSize[] $VALUES;
    public static final BannerSize MEDIUM_RECTANGLE = new BannerSize(l.f38104g, 0);
    public static final BannerSize MOBILE_LEADERBOARD = new BannerSize("MOBILE_LEADERBOARD", 1);

    private static final /* synthetic */ BannerSize[] $values() {
        return new BannerSize[]{MEDIUM_RECTANGLE, MOBILE_LEADERBOARD};
    }

    static {
        BannerSize[] bannerSizeArr$values = $values();
        $VALUES = bannerSizeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerSizeArr$values);
    }

    private BannerSize(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static BannerSize valueOf(String str) {
        return (BannerSize) Enum.valueOf(BannerSize.class, str);
    }

    public static BannerSize[] values() {
        return (BannerSize[]) $VALUES.clone();
    }

    @NotNull
    public final InternalBannerSize toInternal$Audiomob_android_sdk_release() {
        for (InternalBannerSize internalBannerSize : InternalBannerSize.getEntries()) {
            if (internalBannerSize.getBannerSize() == this) {
                return internalBannerSize;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
