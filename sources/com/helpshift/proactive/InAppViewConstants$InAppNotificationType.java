package com.helpshift.proactive;

/* JADX INFO: loaded from: classes7.dex */
public enum InAppViewConstants$InAppNotificationType {
    MODAL("modal"),
    BANNER("banner"),
    CARD("card");

    private final String value;

    InAppViewConstants$InAppNotificationType(String str) {
        this.value = str;
    }

    public static InAppViewConstants$InAppNotificationType fromString(String str) {
        if (str == null) {
            return null;
        }
        for (InAppViewConstants$InAppNotificationType inAppViewConstants$InAppNotificationType : values()) {
            if (inAppViewConstants$InAppNotificationType.value.equalsIgnoreCase(str)) {
                return inAppViewConstants$InAppNotificationType;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
