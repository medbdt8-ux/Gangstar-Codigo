package com.facebook.appevents.cloudbridge;

import com.ironsource.D5;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public enum SettingsAPIFields {
    URL(D5.f34585r),
    ENABLED("is_enabled"),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");


    @NotNull
    private final String rawValue;

    SettingsAPIFields(String str) {
        this.rawValue = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static SettingsAPIFields[] valuesCustom() {
        SettingsAPIFields[] settingsAPIFieldsArrValuesCustom = values();
        return (SettingsAPIFields[]) Arrays.copyOf(settingsAPIFieldsArrValuesCustom, settingsAPIFieldsArrValuesCustom.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
