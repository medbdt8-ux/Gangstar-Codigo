package com.audiomob.sdk.utility;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.audiomob.sdk.data.requests.Bandwidth;
import com.audiomob.sdk.interfaces.utility.INetworkUtility;
import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkUtility implements INetworkUtility {

    @NotNull
    private final String unKnownValue = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;

    @NotNull
    private final String networkSubType3G = "3G";

    @NotNull
    private final String networkSubType4G = "4G";

    @NotNull
    private final String networkSubType5G = "5G";

    @NotNull
    private final String networkSubType5GNR = "5G (NR)";

    @NotNull
    private final String networkNRString = "NR";

    private final Bandwidth getNetworkTypeString(int i10) {
        switch (i10) {
            case 0:
            case 11:
            case 16:
            case 17:
            case 18:
            case 19:
            default:
                return null;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return Bandwidth._3G;
            case 13:
                return Bandwidth._4G;
            case 20:
                return Bandwidth._5G;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.INetworkUtility
    @SuppressLint({"MissingPermission"})
    @Nullable
    public Bandwidth getNetworkTypeName(@NotNull TelephonyManager telephonyManager) {
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        if (Build.VERSION.SDK_INT < 30) {
            return getNetworkTypeString(telephonyManager.getNetworkType());
        }
        String networkSpecifier = telephonyManager.getNetworkSpecifier();
        return (networkSpecifier == null || !j.contains$default((CharSequence) networkSpecifier, (CharSequence) this.networkNRString, false, 2, (Object) null)) ? getNetworkTypeString(telephonyManager.getDataNetworkType()) : Bandwidth._5G;
    }
}
