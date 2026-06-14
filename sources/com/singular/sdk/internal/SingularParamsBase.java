package com.singular.sdk.internal;

import com.singular.sdk.internal.Constants;
import com.singular.sdk.internal.DeviceIDManager;

/* JADX INFO: loaded from: classes8.dex */
public class SingularParamsBase extends SingularMap {
    protected SingularParamsBase() {
    }

    private void putAsidOrAifaIfNotNull(DeviceInfo deviceInfo) {
        if (!Utils.isEmptyOrNull(deviceInfo.aifa)) {
            put(Constants.DeviceIdentifierKeyspaceKeys.AIFA_KEYSPACE_KEY, deviceInfo.aifa);
        } else {
            if (Utils.isEmptyOrNull(deviceInfo.asid)) {
                return;
            }
            put("asid", deviceInfo.asid);
        }
    }

    protected SingularParamsBase withDeviceInfo(SingularInstance singularInstance) {
        DeviceInfo deviceInfo = singularInstance.getDeviceInfo();
        put("i", deviceInfo.packageName);
        put("p", deviceInfo.platform);
        DeviceIDManager.SdidModel actualSdid = DeviceIDManager.getInstance().getActualSdid(ConfigManager.getInstance(), singularInstance.getContext());
        if (DeviceIDManager.getInstance().wasCustomSdidProvided() && !ConfigManager.getInstance().isSetSdidEnabled()) {
            put(Constants.DID_SET_CUSTOM_SDID_KEY, "0");
        }
        if (actualSdid != null && !Utils.isEmptyOrNull(actualSdid.getValue())) {
            if (DeviceIDManager.getInstance().wasCustomSdidProvided() && actualSdid.getSource() == DeviceIDManager.SdidModel.SdidSource.custom) {
                put(Constants.DID_SET_CUSTOM_SDID_KEY, "1");
            }
            put("k", Constants.UPPERCASE_SDID_KEY);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, actualSdid.getValue());
            putAsidOrAifaIfNotNull(deviceInfo);
        } else if (!Utils.isEmptyOrNull(deviceInfo.amid)) {
            put(Constants.DeviceIdentifierKeyspaceKeys.AMID_KEYSPACE_KEY, deviceInfo.amid);
            put("k", Constants.DeviceIdentifierKeyspaceValues.AMID_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.amid);
            putAsidOrAifaIfNotNull(deviceInfo);
        } else if (!Utils.isEmptyOrNull(deviceInfo.aifa)) {
            put(Constants.DeviceIdentifierKeyspaceKeys.AIFA_KEYSPACE_KEY, deviceInfo.aifa);
            put("k", Constants.DeviceIdentifierKeyspaceValues.AIFA_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.aifa);
        } else if (!Utils.isEmptyOrNull(deviceInfo.oaid)) {
            put("k", Constants.DeviceIdentifierKeyspaceValues.OAID_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.oaid);
            put(Constants.DeviceIdentifierKeyspaceKeys.OAID_KEYSPACE_KEY, deviceInfo.oaid);
            if (!Utils.isEmptyOrNull(deviceInfo.asid)) {
                put("asid", deviceInfo.asid);
            }
        } else if (!Utils.isEmptyOrNull(deviceInfo.imei)) {
            put(Constants.DeviceIdentifierKeyspaceKeys.IMEI_KEYSPACE_KEY, deviceInfo.imei);
            put("k", Constants.DeviceIdentifierKeyspaceValues.IMEI_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.imei);
        } else if (!Utils.isEmptyOrNull(deviceInfo.asid)) {
            put("k", Constants.DeviceIdentifierKeyspaceValues.ASID_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.asid);
            put("asid", deviceInfo.asid);
        } else if (!Utils.isEmptyOrNull(deviceInfo.andi)) {
            put("k", Constants.DeviceIdentifierKeyspaceValues.ANDI_KEYSPACE_VALUE);
            put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, deviceInfo.andi);
            put(Constants.DeviceIdentifierKeyspaceKeys.ANDI_KEYSPACE_KEY, deviceInfo.andi);
        }
        return this;
    }
}
