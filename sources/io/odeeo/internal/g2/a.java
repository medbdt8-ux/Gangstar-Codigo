package io.odeeo.internal.g2;

import android.content.Context;
import io.odeeo.internal.j1.f;
import io.odeeo.sdk.consent.ConsentStringSource;
import io.odeeo.sdk.consent.ConsentType;
import java.util.Locale;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends io.odeeo.internal.d2.b<io.odeeo.internal.j1.c, Throwable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f72174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f72175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f72176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull io.odeeo.internal.j2.a personalInfo, @NotNull io.odeeo.internal.e1.d sessionManager) {
        super(Dispatchers.getIO());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        this.f72174b = context;
        this.f72175c = personalInfo;
        this.f72176d = sessionManager;
    }

    @Override // io.odeeo.internal.d2.b
    @Nullable
    public Object a(@NotNull jc.c<? super io.odeeo.internal.c.c<io.odeeo.internal.j1.c, ? extends Throwable>> cVar) {
        String str;
        String str2;
        Boolean boolBoxBoolean;
        String value;
        f iabTcfMetadata$odeeoSdk_release = getPersonalInfo().getConsentDataManager$odeeoSdk_release().getIabTcfMetadata$odeeoSdk_release();
        ConsentStringSource privacyStrSource$odeeoSdk_release = getPersonalInfo().getConsentDataManager$odeeoSdk_release().getPrivacyStrSource$odeeoSdk_release();
        if (privacyStrSource$odeeoSdk_release == ConsentStringSource.None) {
            str = null;
        } else {
            String lowerCase = privacyStrSource$odeeoSdk_release.getValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            str = lowerCase;
        }
        String odeeoSDKIdentifier$odeeoSdk_release = getSessionManager().getInfoManager$odeeoSdk_release().getOdeeoSDKIdentifier$odeeoSdk_release();
        String sessionID$odeeoSdk_release = getSessionManager().getSessionID$odeeoSdk_release();
        io.odeeo.internal.h1.f fVar = io.odeeo.internal.h1.f.f72415a;
        String engineVersion = fVar.getEngineVersion();
        String engineName = fVar.getEngineName();
        ConsentType forceRegulationType$odeeoSdk_release = getPersonalInfo().getForceRegulationType$odeeoSdk_release();
        if (forceRegulationType$odeeoSdk_release == null || (value = forceRegulationType$odeeoSdk_release.getValue()) == null) {
            str2 = null;
        } else {
            String upperCase = value.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            str2 = upperCase;
        }
        boolean zIsLimitAdTrackingEnabled$odeeoSdk_release = getPersonalInfo().isLimitAdTrackingEnabled$odeeoSdk_release();
        boolean zIsChildDirected$odeeoSdk_release = getPersonalInfo().isChildDirected$odeeoSdk_release();
        Integer cmpSdkId = iabTcfMetadata$odeeoSdk_release.getCmpSdkId();
        String string = cmpSdkId == null ? null : cmpSdkId.toString();
        Integer cmpSdkVersion = iabTcfMetadata$odeeoSdk_release.getCmpSdkVersion();
        String string2 = cmpSdkVersion == null ? null : cmpSdkVersion.toString();
        Integer cmpGdprApplied = iabTcfMetadata$odeeoSdk_release.getCmpGdprApplied();
        if (cmpGdprApplied == null) {
            boolBoxBoolean = null;
        } else {
            boolBoxBoolean = Boxing.boxBoolean(cmpGdprApplied.intValue() == 1);
        }
        return new io.odeeo.internal.c.b(new io.odeeo.internal.j1.c(odeeoSDKIdentifier$odeeoSdk_release, engineVersion, engineName, sessionID$odeeoSdk_release, str2, zIsLimitAdTrackingEnabled$odeeoSdk_release, zIsChildDirected$odeeoSdk_release, string, string2, boolBoxBoolean, getPersonalInfo().getGdprConsentString$odeeoSdk_release(), getPersonalInfo().getPrivacyStr$odeeoSdk_release(), str, getPersonalInfo().getConsentDataManager$odeeoSdk_release().getCcpaConsent$odeeoSdk_release() != null ? Boxing.boxBoolean(!r0.booleanValue()) : null, Boxing.boxBoolean(getPersonalInfo().getConsentDataManager$odeeoSdk_release().hasAdidPermission(getContext()))));
    }

    @NotNull
    public final Context getContext() {
        return this.f72174b;
    }

    @NotNull
    public final io.odeeo.internal.j2.a getPersonalInfo() {
        return this.f72175c;
    }

    @NotNull
    public final io.odeeo.internal.e1.d getSessionManager() {
        return this.f72176d;
    }
}
