package io.odeeo.internal.j2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.ads.AdError;
import io.odeeo.internal.a2.e;
import io.odeeo.sdk.consent.ConsentStringSource;
import io.odeeo.sdk.consent.ConsentType;
import java.lang.ref.WeakReference;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f72715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f72716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f72717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f72718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> f72719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public String f72720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public e f72721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public WeakReference<Context> f72722h;

    /* JADX INFO: renamed from: io.odeeo.internal.j2.a$a, reason: collision with other inner class name */
    public static final class C0979a extends Lambda implements oc.a {
        public C0979a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final String invoke() {
            Context context;
            String strA;
            WeakReference<Context> appContext$odeeoSdk_release = a.this.getAppContext$odeeoSdk_release();
            return (appContext$odeeoSdk_release == null || (context = appContext$odeeoSdk_release.get()) == null || (strA = a.this.a(context)) == null) ? "0.0.0" : strA;
        }
    }

    public static final class b extends Lambda implements oc.a {
        public b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final String invoke() {
            Context context;
            String packageName;
            WeakReference<Context> appContext$odeeoSdk_release = a.this.getAppContext$odeeoSdk_release();
            return (appContext$odeeoSdk_release == null || (context = appContext$odeeoSdk_release.get()) == null || (packageName = context.getPackageName()) == null) ? "com.unknown" : packageName;
        }
    }

    public a(@NotNull Context context, @NotNull io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> consentDataManager, @NotNull e sdkIdentifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentDataManager, "consentDataManager");
        Intrinsics.checkNotNullParameter(sdkIdentifier, "sdkIdentifier");
        this.f72715a = g.lazy(new b());
        this.f72716b = g.lazy(new C0979a());
        this.f72717c = "unknown";
        this.f72720f = "";
        this.f72721g = sdkIdentifier;
        this.f72719e = consentDataManager;
        this.f72722h = new WeakReference<>(context);
    }

    public final String a(Context context) {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                Intrinsics.checkNotNullExpressionValue(packageInfo, "context.packageManager.g…s.of(0)\n                )");
                str = packageInfo.versionName + '_' + packageInfo.getLongVersionCode();
            } else {
                PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                str = packageInfo2.versionName + '_' + packageInfo2.versionCode;
            }
            return str;
        } catch (Exception unused) {
            io.odeeo.internal.w1.b.f76269a.i("Error to get app version info. Returning \"undefined\"");
            return AdError.UNDEFINED_DOMAIN;
        }
    }

    public final boolean canCollectPersonalInformation$odeeoSdk_release() {
        return getConsentDataManager$odeeoSdk_release().isCanCollectPersonalInfo$odeeoSdk_release();
    }

    public final void clearForceRegulationType$odeeoSdk_release() {
        a().clearForceRegulationType();
    }

    public final void forceRegulationType$odeeoSdk_release(@Nullable ConsentType consentType) {
        io.odeeo.internal.j1.a aVarA = a();
        Intrinsics.checkNotNull(consentType);
        aVarA.forceRegulationType(consentType);
    }

    @NotNull
    public final String getAdvertiserIdentifier$odeeoSdk_release() {
        String advertiserIdentifier;
        return (!canCollectPersonalInformation$odeeoSdk_release() || (advertiserIdentifier = this.f72721g.getAdvertisingInfo().getAdvertiserIdentifier()) == null) ? "00000000-0000-0000-0000-000000000000" : advertiserIdentifier;
    }

    @Nullable
    public final WeakReference<Context> getAppContext$odeeoSdk_release() {
        return this.f72722h;
    }

    @NotNull
    public final String getAppVersion$odeeoSdk_release() {
        return (String) this.f72716b.getValue();
    }

    @NotNull
    public final String getApplicationID$odeeoSdk_release() {
        return (String) this.f72715a.getValue();
    }

    @Nullable
    public final Boolean getCcpaConsent$odeeoSdk_release() {
        return a().getCcpaConsent$odeeoSdk_release();
    }

    @NotNull
    public final io.odeeo.internal.j1.a getConsentDataManager$odeeoSdk_release() {
        io.odeeo.internal.j1.a aVar = this.f72719e.get();
        Intrinsics.checkNotNullExpressionValue(aVar, "consentDataManagerProvider.get()");
        return aVar;
    }

    @NotNull
    public final String getCountry$odeeoSdk_release() {
        return this.f72717c;
    }

    @Nullable
    public final ConsentType getForceRegulationType$odeeoSdk_release() {
        return a().getForceRegulationType$odeeoSdk_release();
    }

    @Nullable
    public final Boolean getGdprConsent$odeeoSdk_release() {
        return a().getGdprConsent$odeeoSdk_release();
    }

    @Nullable
    public final String getGdprConsentString$odeeoSdk_release() {
        return a().getGdprConsentString$odeeoSdk_release();
    }

    @NotNull
    public final ConsentStringSource getGdprConsentStringSource$odeeoSdk_release() {
        return a().getGdprConsentStrSource$odeeoSdk_release();
    }

    @NotNull
    public final String getOdeeoSDKIdentifier$odeeoSdk_release() {
        io.odeeo.internal.a2.a advertisingInfo;
        String odeeoSDKIdentifier;
        e eVar = this.f72721g;
        return (eVar == null || (advertisingInfo = eVar.getAdvertisingInfo()) == null || (odeeoSDKIdentifier = advertisingInfo.getOdeeoSDKIdentifier()) == null) ? "00000000-0000-0000-0000-000000000000" : odeeoSDKIdentifier;
    }

    @Nullable
    public final String getPrivacyStr$odeeoSdk_release() {
        return a().getPrivacyString$odeeoSdk_release();
    }

    @NotNull
    public final ConsentStringSource getPrivacyStringSource$odeeoSdk_release() {
        return a().getPrivacyStrSource$odeeoSdk_release();
    }

    @NotNull
    public final String getPublisherUserID$odeeoSdk_release() {
        return this.f72720f;
    }

    @NotNull
    public final e getSdkIdentifier$odeeoSdk_release() {
        return this.f72721g;
    }

    public final boolean isChildDirected$odeeoSdk_release() {
        return this.f72718d;
    }

    public final boolean isLimitAdTrackingEnabled$odeeoSdk_release() {
        io.odeeo.internal.a2.a advertisingInfo;
        e eVar = this.f72721g;
        return (eVar == null || (advertisingInfo = eVar.getAdvertisingInfo()) == null || !advertisingInfo.isDoNotTrack()) ? false : true;
    }

    public final void setAppContext$odeeoSdk_release(@Nullable WeakReference<Context> weakReference) {
        this.f72722h = weakReference;
    }

    public final void setChildDirected$odeeoSdk_release(boolean z10) {
        this.f72718d = z10;
    }

    public final void setCountry$odeeoSdk_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f72717c = str;
    }

    public final void setDoNotSell$odeeoSdk_release(boolean z10, @Nullable String str) {
        a().setDoNotSell$odeeoSdk_release(z10, str);
    }

    public final void setGdprConsentString$odeeoSdk_release(@Nullable String str) {
        a().setGdprConsentString$odeeoSdk_release(str);
    }

    public final void setPrivacyStr$odeeoSdk_release(@Nullable String str) {
        a().setDoNotSell$odeeoSdk_release(str);
    }

    public final void setPublisherUserID$odeeoSdk_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f72720f = str;
    }

    public final void setSdkIdentifier$odeeoSdk_release(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.f72721g = eVar;
    }

    public final io.odeeo.internal.j1.a a() {
        return getConsentDataManager$odeeoSdk_release();
    }
}
