package com.audiomob.sdk.utility;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import com.audiomob.sdk.R;
import com.audiomob.sdk.data.requests.Bandwidth;
import com.audiomob.sdk.data.requests.Orientation;
import com.audiomob.sdk.interfaces.utility.DeviceInformationCollector;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AndroidDeviceInformationCollector implements DeviceInformationCollector {

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final Context context;
    private boolean isConnectionWiFi;

    @NotNull
    private final NetworkUtility networkUtility;

    @NotNull
    private final String unKnownValue;

    public AndroidDeviceInformationCollector(@NotNull Context context, @NotNull IAMDebug amDebug, @NotNull NetworkUtility networkUtility) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(networkUtility, "networkUtility");
        this.context = context;
        this.amDebug = amDebug;
        this.networkUtility = networkUtility;
        this.unKnownValue = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    @Override // com.audiomob.sdk.interfaces.utility.DeviceInformationCollector
    @Nullable
    public String getCarrierName() {
        try {
            if (this.isConnectionWiFi) {
                return null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                Intrinsics.checkNotNull(networkOperatorName);
                if (networkOperatorName.length() > 0) {
                    return networkOperatorName;
                }
            }
            return this.unKnownValue;
        } catch (Exception e10) {
            this.amDebug.log("Failed to retrieve the carrier name: " + e10.getMessage());
            return this.unKnownValue;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.DeviceInformationCollector
    @NotNull
    public String getDeviceModel() {
        try {
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            return MODEL;
        } catch (Exception e10) {
            this.amDebug.log("Failed to retrieve the device model: " + e10.getMessage());
            return this.unKnownValue;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.DeviceInformationCollector
    @NotNull
    public Orientation getDeviceOrientation() {
        try {
            return this.context.getResources().getBoolean(R.bool.is_landscape) ? Orientation.LANDSCAPE : Orientation.PORTRAIT;
        } catch (Exception e10) {
            this.amDebug.log("Failed to retrieve the device orientation: " + e10.getMessage());
            return Orientation.PORTRAIT;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.DeviceInformationCollector
    @SuppressLint({"MissingPermission"})
    @Nullable
    public Bandwidth getNetworkType() {
        NetworkCapabilities networkCapabilities;
        TelephonyManager telephonyManager;
        try {
            Object systemService = this.context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
            Object systemService2 = this.context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            telephonyManager = (TelephonyManager) systemService2;
        } catch (Exception e10) {
            this.amDebug.log("Failed to retrieve the carrier name: " + e10.getMessage());
        }
        if (networkCapabilities == null) {
            return null;
        }
        if (networkCapabilities.hasTransport(1)) {
            return Bandwidth.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return this.networkUtility.getNetworkTypeName(telephonyManager);
        }
        return null;
    }
}
