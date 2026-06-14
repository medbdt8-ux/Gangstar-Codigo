package com.singular.sdk.internal;

/* JADX INFO: loaded from: classes8.dex */
public class SingularGlobalProperty {
    public static final int GLOBAL_PROPERTIES_LIMIT = 5;
    private static final int GLOBAL_PROPERTY_MAX_LENGTH = 200;
    private String key;
    private boolean overrideExisting;
    private String value;

    public SingularGlobalProperty(String str, String str2, boolean z10) {
        this.key = str;
        this.value = str2;
        this.overrideExisting = z10;
        if (str.length() > 200) {
            this.key = this.key.substring(0, 200);
        }
        if (this.value.length() > 200) {
            this.value = this.value.substring(0, 200);
        }
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isOverrideExisting() {
        return this.overrideExisting;
    }
}
