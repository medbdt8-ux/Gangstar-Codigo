package com.moloco.sdk.publisher.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class InternalMolocoPrivacySettingsImpl implements InternalMolocoPrivacySettings {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public InternalMolocoPrivacySettingsImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final Boolean gdprApplies(Context context) {
        Boolean bool;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        if (!defaultSharedPreferences.contains(ConsentUtil.IABTCF_gdprApplies)) {
            return null;
        }
        try {
            int i10 = defaultSharedPreferences.getInt(ConsentUtil.IABTCF_gdprApplies, 0);
            if (i10 == 0) {
                bool = Boolean.FALSE;
            } else {
                if (i10 != 1) {
                    return null;
                }
                bool = Boolean.TRUE;
            }
            return bool;
        } catch (ClassCastException unused) {
            return Boolean.valueOf(defaultSharedPreferences.getBoolean(ConsentUtil.IABTCF_gdprApplies, false));
        }
    }

    private final String getTCFConsent(Context context) {
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
        if (string == null || j.isBlank(string)) {
            return null;
        }
        return string;
    }

    private final String getUSPrivacyConsentString(Context context, String str) {
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString("IABUSPrivacy_String", null);
        return (string == null || j.isBlank(string)) ? str : string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.moloco.sdk.publisher.privacy.InternalMolocoPrivacySettings
    @NotNull
    public MolocoPrivacy.PrivacySettings getUpdatedPrivacySettings(@NotNull MolocoPrivacy.PrivacySettings privacySettings) {
        Intrinsics.checkNotNullParameter(privacySettings, "privacySettings");
        Boolean boolGdprApplies = gdprApplies(this.context);
        if (boolGdprApplies == null) {
            boolGdprApplies = privacySettings.isUserConsent();
        }
        return new MolocoPrivacy.PrivacySettings(boolGdprApplies, privacySettings.isAgeRestrictedUser(), privacySettings.isDoNotSell(), getTCFConsent(this.context), getUSPrivacyConsentString(this.context, privacySettings.getUsPrivacy()));
    }
}
