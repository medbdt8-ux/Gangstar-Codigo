package com.audiomob.sdk.data.enums;

import com.kpadplayer.sdk.consent.ConsentUtil;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class RegulatoryKeys {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ RegulatoryKeys[] $VALUES;

    @NotNull
    private final String key;
    public static final RegulatoryKeys GppString = new RegulatoryKeys("GppString", 0, "IABGPP_HDR_GppString");
    public static final RegulatoryKeys GppSidString = new RegulatoryKeys("GppSidString", 1, "IABGPP_GppSID");
    public static final RegulatoryKeys TcString = new RegulatoryKeys("TcString", 2, AndroidTcfDataSource.TCF_TCSTRING_KEY);
    public static final RegulatoryKeys GdprApplies = new RegulatoryKeys("GdprApplies", 3, ConsentUtil.IABTCF_gdprApplies);
    public static final RegulatoryKeys UsPrivacyString = new RegulatoryKeys("UsPrivacyString", 4, "IABUSPrivacy_String");
    public static final RegulatoryKeys CoppaApplies = new RegulatoryKeys("CoppaApplies", 5, "AUDIOMOB_coppaApplies");
    public static final RegulatoryKeys ContentRating = new RegulatoryKeys("ContentRating", 6, "AUDIOMOB_contentRating");

    private static final /* synthetic */ RegulatoryKeys[] $values() {
        return new RegulatoryKeys[]{GppString, GppSidString, TcString, GdprApplies, UsPrivacyString, CoppaApplies, ContentRating};
    }

    static {
        RegulatoryKeys[] regulatoryKeysArr$values = $values();
        $VALUES = regulatoryKeysArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(regulatoryKeysArr$values);
    }

    private RegulatoryKeys(String str, int i10, String str2) {
        this.key = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static RegulatoryKeys valueOf(String str) {
        return (RegulatoryKeys) Enum.valueOf(RegulatoryKeys.class, str);
    }

    public static RegulatoryKeys[] values() {
        return (RegulatoryKeys[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
