package com.audiomob.sdk.services;

import android.content.Context;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.data.requests.AdRequestAdUnit;
import com.audiomob.sdk.data.requests.AdRequestSdk;
import com.audiomob.sdk.data.requests.AdRequestSettings;
import com.audiomob.sdk.data.requests.App;
import com.audiomob.sdk.data.requests.CompanionBanner;
import com.audiomob.sdk.data.requests.Creative;
import com.audiomob.sdk.data.requests.FrequencyCount;
import com.audiomob.sdk.data.requests.Impression;
import com.audiomob.sdk.data.requests.SdkName;
import com.audiomob.sdk.data.requests.Session;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility;
import com.audiomob.sdk.interfaces.utility.IDeviceUtility;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.utility.DeveloperUtility;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestBuilder {

    @NotNull
    private final IAdvertisingIdUtility advertisingIdUtility;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final DeveloperUtility developerUtility;

    @Nullable
    private final String deviceId;

    @NotNull
    private final IDeviceUtility deviceUtility;

    @NotNull
    private final FrequencyCapService frequencyCapService;

    @NotNull
    private final IRegulatoryService regulatoryService;

    @NotNull
    private final String sdkVersion;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final VolumeService volumeService;

    /* JADX INFO: renamed from: com.audiomob.sdk.services.AdRequestBuilder$buildAdRequest$1, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.AdRequestBuilder", f = "AdRequestBuilder.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {41, 48}, m = "buildAdRequest", n = {"this", "context", "adUnitId", "moment", "regs", "isTestAds", "isCached", "this", "adUnitId", "moment", "regs", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "sdk", "isTestAds", "isCached"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBuilder.this.buildAdRequest(null, null, false, false, null, null, this);
        }
    }

    public AdRequestBuilder(@NotNull String sdkVersion, @Nullable String str, @NotNull AudiomobSettings audiomobSettings, @NotNull IAdvertisingIdUtility advertisingIdUtility, @NotNull IDeviceUtility deviceUtility, @NotNull IRegulatoryService regulatoryService, @NotNull SessionRepository sessionRepository, @NotNull VolumeService volumeService, @NotNull FrequencyCapService frequencyCapService, @NotNull DeveloperUtility developerUtility) {
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(advertisingIdUtility, "advertisingIdUtility");
        Intrinsics.checkNotNullParameter(deviceUtility, "deviceUtility");
        Intrinsics.checkNotNullParameter(regulatoryService, "regulatoryService");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(volumeService, "volumeService");
        Intrinsics.checkNotNullParameter(frequencyCapService, "frequencyCapService");
        Intrinsics.checkNotNullParameter(developerUtility, "developerUtility");
        this.sdkVersion = sdkVersion;
        this.deviceId = str;
        this.audiomobSettings = audiomobSettings;
        this.advertisingIdUtility = advertisingIdUtility;
        this.deviceUtility = deviceUtility;
        this.regulatoryService = regulatoryService;
        this.sessionRepository = sessionRepository;
        this.volumeService = volumeService;
        this.frequencyCapService = frequencyCapService;
        this.developerUtility = developerUtility;
    }

    private final App buildAppInfo(Context context) {
        String str = "unknown";
        String bundleId = this.audiomobSettings.getBundleId();
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        try {
            String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        return new App(bundleId, packageName, str);
    }

    private final Impression buildImpressionInfo(boolean z10, boolean z11, String str, boolean z12, Moment moment) {
        return new Impression(z10, z11, this.regulatoryService.getContentRating(), new AdRequestAdUnit(str, new FrequencyCount(this.frequencyCapService.getAdCountForUnit(str))), new Creative(new CompanionBanner(z12)), getMomentsArray(moment));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.audiomob.sdk.data.requests.Regs buildRegulations() {
        /*
            r8 = this;
            com.audiomob.sdk.repositories.SessionRepository r0 = r8.sessionRepository
            java.lang.Boolean r0 = r0.getGdprApplies()
            if (r0 != 0) goto Le
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.Boolean r0 = r0.getGdprApplies()
        Le:
            r2 = r0
            com.audiomob.sdk.repositories.SessionRepository r0 = r8.sessionRepository
            boolean r0 = r0.getCoppaApplies()
            if (r0 != 0) goto L28
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.Boolean r0 = r0.getCoppaApplies()
            r1 = 0
            if (r0 == 0) goto L25
            boolean r0 = r0.booleanValue()
            goto L26
        L25:
            r0 = r1
        L26:
            if (r0 == 0) goto L29
        L28:
            r1 = 1
        L29:
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.String r4 = r0.getGppString()
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.String r6 = r0.getTcString()
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.String r7 = r0.getUsPrivacyString()
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r0 = r8.regulatoryService
            java.lang.String r5 = r0.GetGppSidString()
            com.audiomob.sdk.data.requests.Regs r0 = new com.audiomob.sdk.data.requests.Regs
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.services.AdRequestBuilder.buildRegulations():com.audiomob.sdk.data.requests.Regs");
    }

    private final AdRequestSdk buildSdkInfo() {
        return new AdRequestSdk(SdkName.ANDROID, this.sdkVersion, new AdRequestSettings(this.audiomobSettings.getBackgroundModeEnabled()));
    }

    private final Session buildSessionInfo() {
        return new Session(this.sessionRepository.getSessionId(), new FrequencyCount(this.frequencyCapService.getTotalAdCounts()));
    }

    private final List<Moment> getMomentsArray(Moment moment) {
        List<Moment> listListOf;
        return (moment == null || (listListOf = b0.listOf(new Moment(moment.getAmid(), moment.getCustomEventName()))) == null) ? b0.emptyList() : listListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildAdRequest(@org.jetbrains.annotations.NotNull android.content.Context r27, @org.jetbrains.annotations.NotNull java.lang.String r28, boolean r29, boolean r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.Nullable com.audiomob.sdk.data.models.Moment r32, @org.jetbrains.annotations.NotNull jc.c<? super com.audiomob.sdk.data.requests.AudiomobAdRequest> r33) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.services.AdRequestBuilder.buildAdRequest(android.content.Context, java.lang.String, boolean, boolean, java.lang.String, com.audiomob.sdk.data.models.Moment, jc.c):java.lang.Object");
    }
}
