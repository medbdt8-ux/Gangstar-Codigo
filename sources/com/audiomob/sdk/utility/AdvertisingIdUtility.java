package com.audiomob.sdk.utility;

import com.audiomob.sdk.data.requests.ThirdPartyDeviceID;
import com.audiomob.sdk.data.requests.ThirdPartyDeviceIDType;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility;
import com.audiomob.sdk.managers.AudiomobSettings;
import jc.c;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdvertisingIdUtility implements IAdvertisingIdUtility {

    @NotNull
    private final String ENCRYPTION_MD5;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final TrackingPreferencesUtility trackingPreferencesUtility;

    public AdvertisingIdUtility(@NotNull AudiomobSettings audiomobSettings, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.audiomobSettings = audiomobSettings;
        this.amDebug = amDebug;
        this.ENCRYPTION_MD5 = "md5";
        this.trackingPreferencesUtility = new TrackingPreferencesUtility();
    }

    @Override // com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility
    @Nullable
    public Object fetchAdvertisingId(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull c<? super ThirdPartyDeviceID> cVar) {
        AudiomobSettings audiomobSettings = this.audiomobSettings;
        audiomobSettings.setTrackingPreference(this.trackingPreferencesUtility.getTrackingPreferences(audiomobSettings.getOnlySendContextualSignals(), this.audiomobSettings.getSendAdvertisingId(), this.audiomobSettings.getSendAndroidIdAsFallback(), this.audiomobSettings.getDoNotSendAnyDeviceIdsForNonConsentedUsers()));
        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true)) || this.audiomobSettings.getOnlySendContextualSignals() || !this.audiomobSettings.getSendAdvertisingId()) {
            return null;
        }
        if (this.audiomobSettings.isAdvertisingIdValid(str)) {
            return new ThirdPartyDeviceID(ThirdPartyDeviceIDType.GAID, str);
        }
        if (str2 == null || !this.audiomobSettings.getSendAndroidIdAsFallback()) {
            return null;
        }
        return new ThirdPartyDeviceID(ThirdPartyDeviceIDType.ANDROID_ID_MD5, ApplicationUtility.Companion.hashString(this.ENCRYPTION_MD5, str2, this.amDebug));
    }
}
