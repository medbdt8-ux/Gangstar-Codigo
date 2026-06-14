package io.odeeo.internal.j1;

import io.odeeo.sdk.consent.ConsentType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f72699a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static String f72700b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f72701c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static a f72702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static a f72703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public static ConsentType f72704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f72705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static String f72706h;

    public enum a {
        TrueInt,
        FalseInt,
        Default
    }

    static {
        a aVar = a.Default;
        f72702d = aVar;
        f72703e = aVar;
        f72706h = "";
    }

    public static /* synthetic */ void setDoNotSell$default(d dVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        dVar.setDoNotSell(z10, str);
    }

    public final void a() {
        f72700b = "";
        f72701c = "";
        a aVar = a.Default;
        f72702d = aVar;
        f72703e = aVar;
        clearForceRegulationType();
    }

    public final void clearForceRegulationType() {
        f72704f = null;
    }

    public final void forceRegulationType(@NotNull ConsentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        f72704f = type;
    }

    @NotNull
    public final a getCcpaConsent() {
        return f72703e;
    }

    @Nullable
    public final String getConsentStr() {
        return f72700b;
    }

    @Nullable
    public final ConsentType getForceRegulationType() {
        return f72704f;
    }

    @NotNull
    public final a getGdprConsent() {
        return f72702d;
    }

    @Nullable
    public final String getPrivacyStr() {
        return f72701c;
    }

    @NotNull
    public final String getPublisherUserID() {
        return f72706h;
    }

    public final boolean isChildDirected() {
        return f72705g;
    }

    public final void processDefaultValues(@NotNull io.odeeo.internal.j2.a mPersonalInfo) {
        Intrinsics.checkNotNullParameter(mPersonalInfo, "mPersonalInfo");
        String str = f72700b;
        if (str != null && str.length() > 0) {
            mPersonalInfo.setGdprConsentString$odeeoSdk_release(f72700b);
        }
        String str2 = f72701c;
        if (str2 != null && str2.length() > 0) {
            mPersonalInfo.setPrivacyStr$odeeoSdk_release(f72701c);
        }
        if (f72706h.length() > 0) {
            mPersonalInfo.setPublisherUserID$odeeoSdk_release(f72706h);
        }
        if (f72703e != a.Default) {
            mPersonalInfo.setDoNotSell$odeeoSdk_release(f72703e == a.TrueInt, f72701c);
        }
        ConsentType consentType = f72704f;
        if (consentType != null) {
            mPersonalInfo.forceRegulationType$odeeoSdk_release(consentType);
        }
        boolean z10 = f72705g;
        if (z10) {
            mPersonalInfo.setChildDirected$odeeoSdk_release(z10);
        }
        a();
    }

    public final void setCcpaConsent(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f72703e = aVar;
    }

    public final void setChildDirected(boolean z10) {
        f72705g = z10;
    }

    public final void setConsentStr(@Nullable String str) {
        f72700b = str;
    }

    public final void setDoNotSell(boolean z10, @Nullable String str) {
        f72701c = str;
        f72703e = z10 ? a.TrueInt : a.FalseInt;
    }

    public final void setForceRegulationType(@Nullable ConsentType consentType) {
        f72704f = consentType;
    }

    public final void setGdprConsent(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        f72702d = aVar;
    }

    public final void setPrivacyStr(@Nullable String str) {
        f72701c = str;
    }

    public final void setPublisherUserID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f72706h = str;
    }
}
