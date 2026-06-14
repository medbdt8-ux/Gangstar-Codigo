package com.tapjoy.internal;

import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.TJStatus;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f53315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f53316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53318d;

    public g1() {
        Boolean bool;
        String uSPrivacy = null;
        this.f53315a = null;
        this.f53316b = null;
        this.f53317c = null;
        this.f53318d = null;
        TJPrivacyPolicy tJPrivacyPolicy = TJPrivacyPolicy.getInstance();
        TJStatus belowConsentAge = tJPrivacyPolicy.getBelowConsentAge();
        this.f53315a = belowConsentAge != null ? belowConsentAge.getBoolean() : null;
        TJStatus subjectToGDPR = tJPrivacyPolicy.getSubjectToGDPR();
        this.f53316b = subjectToGDPR != null ? subjectToGDPR.getBoolean() : null;
        TJStatus userConsent = tJPrivacyPolicy.getUserConsent();
        this.f53317c = (userConsent == null || (bool = userConsent.getBoolean()) == null) ? null : bool.booleanValue() ? "1" : "0";
        String uSPrivacy2 = tJPrivacyPolicy.getUSPrivacy();
        if (uSPrivacy2 != null && uSPrivacy2.length() != 0) {
            uSPrivacy = tJPrivacyPolicy.getUSPrivacy();
        }
        this.f53318d = uSPrivacy;
    }
}
