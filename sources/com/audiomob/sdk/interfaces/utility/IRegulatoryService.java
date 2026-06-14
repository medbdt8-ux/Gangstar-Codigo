package com.audiomob.sdk.interfaces.utility;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IRegulatoryService {
    @Nullable
    String GetGppSidString();

    @Nullable
    String getContentRating();

    @Nullable
    Boolean getCoppaApplies();

    @Nullable
    Boolean getGdprApplies();

    @Nullable
    String getGppString();

    boolean getSendConsentStrings();

    @Nullable
    String getTcString();

    @Nullable
    String getUsPrivacyString();

    void setSendConsentStrings(boolean z10);
}
