package com.helpshift.proactive;

/* JADX INFO: loaded from: classes7.dex */
public enum InAppViewConstants$InAppViewType {
    LAYOUT("layout"),
    TEXT("text"),
    IMAGE("image"),
    BUTTON("button");

    private final String value;

    InAppViewConstants$InAppViewType(String str) {
        this.value = str;
    }

    public static InAppViewConstants$InAppViewType fromString(String str) {
        if (str == null) {
            return null;
        }
        for (InAppViewConstants$InAppViewType inAppViewConstants$InAppViewType : values()) {
            if (inAppViewConstants$InAppViewType.value.equalsIgnoreCase(str)) {
                return inAppViewConstants$InAppViewType;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
