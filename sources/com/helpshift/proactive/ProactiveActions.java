package com.helpshift.proactive;

/* JADX INFO: loaded from: classes7.dex */
public enum ProactiveActions {
    DISMISS("dismiss", false),
    CHAT("chat", true),
    FAQS("faqs", true),
    FAQ_SECTION("faqSection", true),
    SINGLE_FAQ("singleFaq", true),
    DEEPLINK("deeplink", false),
    UNKNOWN("unknown", true),
    OPEN_APP("openApp", false);

    public final boolean isSupportAction;
    public final String value;

    ProactiveActions(String str, boolean z10) {
        this.value = str;
        this.isSupportAction = z10;
    }

    public static ProactiveActions fromValue(String str) {
        for (ProactiveActions proactiveActions : values()) {
            if (proactiveActions.value.equalsIgnoreCase(str)) {
                return proactiveActions;
            }
        }
        return CHAT;
    }
}
