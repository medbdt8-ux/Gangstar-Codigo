package com.unity3d.services.core.configuration;

/* JADX INFO: loaded from: classes8.dex */
public enum PrivacyConfigStatus {
    UNKNOWN,
    ALLOWED,
    DENIED;

    public String toLowerCase() {
        return name().toLowerCase();
    }
}
