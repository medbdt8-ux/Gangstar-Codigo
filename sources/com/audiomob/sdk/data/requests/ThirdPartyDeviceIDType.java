package com.audiomob.sdk.data.requests;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ThirdPartyDeviceIDType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ThirdPartyDeviceIDType[] $VALUES;
    public static final ThirdPartyDeviceIDType GAID = new ThirdPartyDeviceIDType(IronSourceConstants.TYPE_GAID, 0);
    public static final ThirdPartyDeviceIDType ANDROID_ID_MD5 = new ThirdPartyDeviceIDType("ANDROID_ID_MD5", 1);

    private static final /* synthetic */ ThirdPartyDeviceIDType[] $values() {
        return new ThirdPartyDeviceIDType[]{GAID, ANDROID_ID_MD5};
    }

    static {
        ThirdPartyDeviceIDType[] thirdPartyDeviceIDTypeArr$values = $values();
        $VALUES = thirdPartyDeviceIDTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(thirdPartyDeviceIDTypeArr$values);
    }

    private ThirdPartyDeviceIDType(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static ThirdPartyDeviceIDType valueOf(String str) {
        return (ThirdPartyDeviceIDType) Enum.valueOf(ThirdPartyDeviceIDType.class, str);
    }

    public static ThirdPartyDeviceIDType[] values() {
        return (ThirdPartyDeviceIDType[]) $VALUES.clone();
    }
}
