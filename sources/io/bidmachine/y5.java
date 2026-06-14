package io.bidmachine;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.RegsCcpaExtension;
import io.bidmachine.protobuf.sdk.User;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class y5 implements b9.m, b9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f65092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f65093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f65094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f65095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f65096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f65097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f65098g;

    y5() {
    }

    private String d() {
        v3 v3VarK = g2.e().k();
        return (String) Utils.oneOf(this.f65092a, v3VarK.getTcfTcString(), v3VarK.getGDPRConsentString());
    }

    private boolean e() {
        Boolean bool = this.f65095d;
        return bool != null && bool.booleanValue();
    }

    private boolean g() {
        v3 v3VarK = g2.e().k();
        Boolean bool = (Boolean) Utils.oneOf(this.f65093b, v3VarK.getTcfGdprApplies(), v3VarK.getSubjectToGDPR());
        return bool != null && bool.booleanValue();
    }

    void a(Context.Regs.Builder builder) {
        builder.setCoppa(e());
        builder.setGdpr(g());
        String uSPrivacyString = getUSPrivacyString();
        if (!TextUtils.isEmpty(uSPrivacyString)) {
            builder.addExtProto(Any.pack(RegsCcpaExtension.newBuilder().setUsPrivacy(uSPrivacyString).build()));
        }
        String gPPString = getGPPString();
        if (!TextUtils.isEmpty(gPPString)) {
            builder.setGpp(gPPString);
        }
        List<Integer> gPPIds = getGPPIds();
        if (Utils.isEmpty(gPPIds)) {
            return;
        }
        builder.addAllGppSid(gPPIds);
    }

    void b(Context.User.Builder builder) {
        builder.setConsent(getIABGDPRString());
    }

    void c(User.Builder builder) {
        builder.setCoppa(e());
        builder.setGdpr(g());
        builder.setConsent(getIABGDPRString());
        String uSPrivacyString = getUSPrivacyString();
        if (!TextUtils.isEmpty(uSPrivacyString)) {
            builder.setCcpa(uSPrivacyString);
        }
        String gPPString = getGPPString();
        if (!TextUtils.isEmpty(gPPString)) {
            builder.setGpp(gPPString);
        }
        List<Integer> gPPIds = getGPPIds();
        if (Utils.isEmpty(gPPIds)) {
            return;
        }
        builder.addAllGppSid(gPPIds);
    }

    @Override // b9.d
    public boolean canSendBmIfv() {
        return !e();
    }

    @Override // b9.d
    public boolean canSendDeviceInfo() {
        return !e();
    }

    @Override // b9.d
    public boolean canSendGeoPosition() {
        return (e() || isUserGdprProtected()) ? false : true;
    }

    @Override // b9.d
    public boolean canSendIfa() {
        return (e() || isUserGdprProtected()) ? false : true;
    }

    @Override // b9.d
    public boolean canSendUserInfo() {
        return (e() || isUserGdprProtected()) ? false : true;
    }

    boolean f() {
        return hasConsent() || !TextUtils.isEmpty(d());
    }

    @Override // b9.d
    @Nullable
    public List<Integer> getGPPIds() {
        return (List) Utils.oneOf(this.f65098g, g2.e().k().getGPPIds());
    }

    @Override // b9.d
    @Nullable
    public String getGPPString() {
        return (String) Utils.oneOf(this.f65097f, g2.e().k().getGPPString());
    }

    @Override // b9.d
    @NonNull
    public String getIABGDPRString() {
        String strD = d();
        return TextUtils.isEmpty(strD) ? hasConsent() ? "1" : "0" : strD;
    }

    @Override // b9.d
    @Nullable
    public String getUSPrivacyString() {
        return (String) Utils.oneOf(this.f65096e, g2.e().k().getUSPrivacyString());
    }

    @Override // b9.d
    public boolean hasConsent() {
        Boolean bool = this.f65094c;
        return bool != null && bool.booleanValue();
    }

    @Override // b9.d
    public boolean isUserAgeRestricted() {
        return e();
    }

    @Override // b9.d
    public boolean isUserGdprProtected() {
        return g() && !f();
    }

    @Override // b9.d
    public boolean isUserHasCcpaConsent() {
        String uSPrivacyString = getUSPrivacyString();
        if (uSPrivacyString != null && uSPrivacyString.length() == 4 && uSPrivacyString.charAt(0) == '1') {
            return uSPrivacyString.charAt(2) == 'N' || uSPrivacyString.charAt(2) == 'n';
        }
        return false;
    }

    @Override // b9.d
    public boolean isUserHasConsent() {
        return f();
    }

    @Override // b9.d
    public boolean isUserInCcpaScope() {
        String uSPrivacyString = getUSPrivacyString();
        return uSPrivacyString != null && uSPrivacyString.length() == 4 && uSPrivacyString.charAt(0) == '1' && !uSPrivacyString.contains("---");
    }

    @Override // b9.d
    public boolean isUserInGdprScope() {
        return g();
    }

    @Override // b9.m
    @NonNull
    public /* bridge */ /* synthetic */ Object setGPP(@Nullable String str, @Nullable List list) {
        return setGPP(str, (List<Integer>) list);
    }

    @Override // b9.m
    @NonNull
    public y5 setConsentConfig(boolean z10, @Nullable String str) {
        this.f65092a = str;
        this.f65094c = Boolean.valueOf(z10);
        return this;
    }

    @Override // b9.m
    @NonNull
    public y5 setCoppa(@Nullable Boolean bool) {
        this.f65095d = bool;
        return this;
    }

    @Override // b9.m
    @NonNull
    public y5 setGPP(@Nullable String str, @Nullable List<Integer> list) {
        this.f65097f = str;
        this.f65098g = list;
        return this;
    }

    @Override // b9.m
    @NonNull
    public y5 setSubjectToGDPR(@Nullable Boolean bool) {
        this.f65093b = bool;
        return this;
    }

    @Override // b9.m
    @NonNull
    public y5 setUSPrivacyString(@Nullable String str) {
        this.f65096e = str;
        return this;
    }
}
