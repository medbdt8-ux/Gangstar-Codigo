package com.tapjoy;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class TJPrivacyPolicy {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static TJPrivacyPolicy f53077f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJStatus f53078a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJStatus f53079b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJStatus f53080c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53081d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f53082e;

    public static TJPrivacyPolicy getInstance() {
        if (f53077f == null) {
            f53077f = new TJPrivacyPolicy();
        }
        return f53077f;
    }

    public final synchronized void a(Context context) {
        String str;
        TJStatus tJStatus;
        TJStatus tJStatus2;
        if (context != null) {
            try {
                if (this.f53082e == null) {
                    this.f53082e = context;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        TJPrivacyPolicy tJPrivacyPolicy = getInstance();
        Context context2 = tJPrivacyPolicy.f53082e;
        if (context2 != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context2, TapjoyConstants.TJC_PREFERENCE);
            if (tJPrivacyPolicy.f53078a == null && tJKeyValueStorage.contains(TapjoyConstants.PREF_SUBJECT_TO_GDPR)) {
                if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_SUBJECT_TO_GDPR) == Boolean.class) {
                    tJPrivacyPolicy.f53078a = tJKeyValueStorage.getBoolean(TapjoyConstants.PREF_SUBJECT_TO_GDPR, false) ? TJStatus.TRUE : TJStatus.FALSE;
                } else if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_SUBJECT_TO_GDPR) == Integer.class) {
                    tJPrivacyPolicy.f53078a = TJStatus.valueOf(tJKeyValueStorage.getInt(TapjoyConstants.PREF_SUBJECT_TO_GDPR, TJStatus.UNKNOWN.getValue()));
                }
            }
            if (tJPrivacyPolicy.f53079b == null && tJKeyValueStorage.contains(TapjoyConstants.PREF_USER_CONSENT)) {
                if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_USER_CONSENT) == String.class) {
                    tJPrivacyPolicy.f53079b = Objects.equals(tJKeyValueStorage.getString(TapjoyConstants.PREF_USER_CONSENT, ""), "1") ? TJStatus.TRUE : TJStatus.FALSE;
                } else if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_USER_CONSENT) == Integer.class) {
                    tJPrivacyPolicy.f53079b = TJStatus.valueOf(tJKeyValueStorage.getInt(TapjoyConstants.PREF_USER_CONSENT, TJStatus.UNKNOWN.getValue()));
                }
            }
            if (tJPrivacyPolicy.f53080c == null && tJKeyValueStorage.contains(TapjoyConstants.PREF_BELOW_CONSENT_AGE)) {
                if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_BELOW_CONSENT_AGE) == Boolean.class) {
                    tJPrivacyPolicy.f53080c = tJKeyValueStorage.getBoolean(TapjoyConstants.PREF_BELOW_CONSENT_AGE, false) ? TJStatus.TRUE : TJStatus.FALSE;
                } else if (tJKeyValueStorage.getValueType(TapjoyConstants.PREF_BELOW_CONSENT_AGE) == Integer.class) {
                    tJPrivacyPolicy.f53080c = TJStatus.valueOf(tJKeyValueStorage.getInt(TapjoyConstants.PREF_BELOW_CONSENT_AGE, TJStatus.UNKNOWN.getValue()));
                }
            }
            if (tJPrivacyPolicy.f53081d == null) {
                tJPrivacyPolicy.f53081d = tJKeyValueStorage.getString(TapjoyConstants.PREF_US_PRIVACY, "");
            }
        }
        TJPrivacyPolicy tJPrivacyPolicy2 = getInstance();
        Context context3 = tJPrivacyPolicy2.f53082e;
        if (context3 != null) {
            TJStatus tJStatus3 = tJPrivacyPolicy2.f53078a;
            if (tJStatus3 != null) {
                if (tJStatus3 == TJStatus.UNKNOWN) {
                    new TJKeyValueStorage(context3, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_SUBJECT_TO_GDPR);
                } else {
                    new TJKeyValueStorage(context3, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_SUBJECT_TO_GDPR, Integer.valueOf(tJPrivacyPolicy2.f53078a.getValue()));
                }
            }
            Context context4 = tJPrivacyPolicy2.f53082e;
            if (context4 != null && (tJStatus2 = tJPrivacyPolicy2.f53079b) != null) {
                if (tJStatus2 == TJStatus.UNKNOWN) {
                    new TJKeyValueStorage(context4, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_USER_CONSENT);
                } else {
                    new TJKeyValueStorage(context4, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_USER_CONSENT, Integer.valueOf(tJPrivacyPolicy2.f53079b.getValue()));
                }
            }
            Context context5 = tJPrivacyPolicy2.f53082e;
            if (context5 != null && (tJStatus = tJPrivacyPolicy2.f53080c) != null) {
                if (tJStatus == TJStatus.UNKNOWN) {
                    new TJKeyValueStorage(context5, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_BELOW_CONSENT_AGE);
                } else {
                    new TJKeyValueStorage(context5, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_BELOW_CONSENT_AGE, Integer.valueOf(tJPrivacyPolicy2.f53080c.getValue()));
                }
            }
            if (tJPrivacyPolicy2.f53082e != null && (str = tJPrivacyPolicy2.f53081d) != null) {
                if (str.isEmpty()) {
                    new TJKeyValueStorage(tJPrivacyPolicy2.f53082e, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_US_PRIVACY);
                } else {
                    new TJKeyValueStorage(tJPrivacyPolicy2.f53082e, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_US_PRIVACY, tJPrivacyPolicy2.f53081d);
                }
            }
        }
    }

    public TJStatus getBelowConsentAge() {
        return this.f53080c;
    }

    public TJStatus getSubjectToGDPR() {
        return this.f53078a;
    }

    public String getUSPrivacy() {
        return this.f53081d;
    }

    public TJStatus getUserConsent() {
        return this.f53079b;
    }

    public void setBelowConsentAge(TJStatus tJStatus) {
        this.f53080c = tJStatus;
        Context context = this.f53082e;
        if (context == null || tJStatus == null) {
            return;
        }
        if (tJStatus == TJStatus.UNKNOWN) {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_BELOW_CONSENT_AGE);
        } else {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_BELOW_CONSENT_AGE, Integer.valueOf(this.f53080c.getValue()));
        }
    }

    public void setSubjectToGDPR(TJStatus tJStatus) {
        this.f53078a = tJStatus;
        Context context = this.f53082e;
        if (context == null || tJStatus == null) {
            return;
        }
        if (tJStatus == TJStatus.UNKNOWN) {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_SUBJECT_TO_GDPR);
        } else {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_SUBJECT_TO_GDPR, Integer.valueOf(this.f53078a.getValue()));
        }
    }

    public void setUSPrivacy(String str) {
        this.f53081d = str;
        if (this.f53082e == null || str == null) {
            return;
        }
        if (str.isEmpty()) {
            new TJKeyValueStorage(this.f53082e, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_US_PRIVACY);
        } else {
            new TJKeyValueStorage(this.f53082e, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_US_PRIVACY, this.f53081d);
        }
    }

    public void setUserConsent(TJStatus tJStatus) {
        this.f53079b = tJStatus;
        Context context = this.f53082e;
        if (context == null || tJStatus == null) {
            return;
        }
        if (tJStatus == TJStatus.UNKNOWN) {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).remove(TapjoyConstants.PREF_USER_CONSENT);
        } else {
            new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE).setValue(TapjoyConstants.PREF_USER_CONSENT, Integer.valueOf(this.f53079b.getValue()));
        }
    }
}
