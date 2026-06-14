package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.util.SharedPreferenceUtilsKt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class w3 implements v3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f65061b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f65062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f65063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f65064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f65065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f65066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f65067h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f65068i;

    class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            w3.this.f(sharedPreferences, str);
        }
    }

    w3() {
    }

    private void b(SharedPreferences sharedPreferences) {
        this.f65064e = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "IABConsent_ConsentString", null);
    }

    private void c(SharedPreferences sharedPreferences) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "IABConsent_SubjectToGDPR", null);
        this.f65062c = strOptStringOrNull != null ? Boolean.valueOf(strOptStringOrNull.equals("1")) : null;
    }

    private void d(SharedPreferences sharedPreferences) {
        String strOptStringOrNull = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "IABGPP_GppSID", null);
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            this.f65068i = null;
            return;
        }
        try {
            String[] strArrSplit = strOptStringOrNull.split("_");
            if (strArrSplit.length == 0) {
                this.f65068i = null;
                return;
            }
            this.f65068i = new ArrayList();
            for (String str : strArrSplit) {
                Integer intOrDefault = Utils.parseIntOrDefault(str, (Integer) null);
                if (intOrDefault != null) {
                    this.f65068i.add(intOrDefault);
                }
            }
        } catch (Throwable th) {
            Logger.w(th);
            this.f65068i = null;
        }
    }

    private void e(SharedPreferences sharedPreferences) {
        this.f65067h = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "IABGPP_HDR_GppString", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(SharedPreferences sharedPreferences, String str) {
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "IABTCF_gdprApplies":
                g(sharedPreferences);
                break;
            case "IABGPP_GppSID":
                d(sharedPreferences);
                break;
            case "IABUSPrivacy_String":
                i(sharedPreferences);
                break;
            case "IABConsent_ConsentString":
                b(sharedPreferences);
                break;
            case "IABTCF_TCString":
                h(sharedPreferences);
                break;
            case "IABConsent_SubjectToGDPR":
                c(sharedPreferences);
                break;
            case "IABGPP_HDR_GppString":
                e(sharedPreferences);
                break;
        }
    }

    private void g(SharedPreferences sharedPreferences) {
        int iOptInt = SharedPreferenceUtilsKt.optInt(sharedPreferences, ConsentUtil.IABTCF_gdprApplies, -1);
        if (iOptInt == 1) {
            this.f65063d = Boolean.TRUE;
        } else if (iOptInt == 0) {
            this.f65063d = Boolean.FALSE;
        } else {
            this.f65063d = null;
        }
    }

    private void h(SharedPreferences sharedPreferences) {
        this.f65065f = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
    }

    private void i(SharedPreferences sharedPreferences) {
        this.f65066g = SharedPreferenceUtilsKt.optStringOrNull(sharedPreferences, "IABUSPrivacy_String", null);
    }

    @Override // io.bidmachine.v3
    @Nullable
    public String getGDPRConsentString() {
        return this.f65064e;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public List<Integer> getGPPIds() {
        return this.f65068i;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public String getGPPString() {
        return this.f65067h;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public Boolean getSubjectToGDPR() {
        return this.f65062c;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public Boolean getTcfGdprApplies() {
        return this.f65063d;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public String getTcfTcString() {
        return this.f65065f;
    }

    @Override // io.bidmachine.v3
    @Nullable
    public String getUSPrivacyString() {
        return this.f65066g;
    }

    @Override // io.bidmachine.v3
    public void initialize(@NonNull Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this.f65061b);
        for (String str : v3.f65054a) {
            f(defaultSharedPreferences, str);
        }
    }
}
