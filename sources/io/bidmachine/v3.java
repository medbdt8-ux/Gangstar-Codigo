package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
interface v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f65054a = {"IABConsent_SubjectToGDPR", ConsentUtil.IABTCF_gdprApplies, "IABConsent_ConsentString", AndroidTcfDataSource.TCF_TCSTRING_KEY, "IABUSPrivacy_String", "IABGPP_HDR_GppString", "IABGPP_GppSID"};

    @Nullable
    String getGDPRConsentString();

    @Nullable
    List<Integer> getGPPIds();

    @Nullable
    String getGPPString();

    @Nullable
    Boolean getSubjectToGDPR();

    @Nullable
    Boolean getTcfGdprApplies();

    @Nullable
    String getTcfTcString();

    @Nullable
    String getUSPrivacyString();

    void initialize(@NonNull Context context);
}
