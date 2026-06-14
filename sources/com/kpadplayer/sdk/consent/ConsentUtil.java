package com.kpadplayer.sdk.consent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.consent.iabtcf.decoder.DecoderOption;
import com.kpadplayer.sdk.consent.iabtcf.decoder.TCString;
import com.kpadplayer.sdk.utils.PreferenceUtils;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ConsentUtil {

    @NotNull
    public static final String IABTCF_gdprApplies = "IABTCF_gdprApplies";

    @NotNull
    private static final String KP_GDPR_APPLIES = "kpGdprApplies";

    @NotNull
    public static final ConsentUtil INSTANCE = new ConsentUtil();
    private static final String TAG = ConsentUtil.class.getSimpleName();

    private ConsentUtil() {
    }

    private final boolean hasGdprConsentForVendor(String str, int i10) {
        if (str == null || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        try {
            TCString tCStringDecode = TCString.decode(str, new DecoderOption[0]);
            KPLogger.d(TAG, "TCString version:: " + tCStringDecode.getVersion());
            if (!tCStringDecode.getVendorConsent().contains(i10)) {
                return false;
            }
            if (!tCStringDecode.getPurposesConsent().contains(1)) {
                if (!tCStringDecode.getPurposeOneTreatment()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            String str2 = TAG;
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to parse consent string";
            }
            KPLogger.e(str2, message);
            return false;
        }
    }

    public static final void setForceGdprApplies(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        PreferenceUtils.INSTANCE.setInt(context, KP_GDPR_APPLIES, i10);
    }

    private final SharedPreferences sharedPreferences(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(context)");
        return defaultSharedPreferences;
    }

    public final boolean gdprApplies(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getIABGdprApplies(context) == 1 || getForceGdprApplies(context) == 1;
    }

    public final int getForceGdprApplies(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PreferenceUtils.INSTANCE.getInt(context, KP_GDPR_APPLIES, 0);
    }

    @Nullable
    public final String getIABConsentString(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sharedPreferences(context).getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
    }

    public final int getIABGdprApplies(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sharedPreferences(context).getInt(IABTCF_gdprApplies, 0);
    }

    @NotNull
    public final String getIABGdprForServerRequest(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sharedPreferences(context).contains(IABTCF_gdprApplies) ? String.valueOf(getIABGdprApplies(context)) : "";
    }

    public final String getTAG() {
        return TAG;
    }

    public final boolean hasConsent(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        String iABConsentString = getIABConsentString(context);
        if (gdprApplies(context)) {
            return hasGdprConsentForVendor(iABConsentString, i10);
        }
        return true;
    }
}
