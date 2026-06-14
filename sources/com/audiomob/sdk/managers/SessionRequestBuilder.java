package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.requests.Regs;
import com.audiomob.sdk.data.requests.Sdk;
import com.audiomob.sdk.data.requests.SdkName;
import com.audiomob.sdk.data.requests.Settings;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdClientCallback;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility;
import com.audiomob.sdk.interfaces.utility.IDeviceUtility;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import com.audiomob.sdk.services.VolumeService;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionRequestBuilder implements ISessionRequestBuilder, IAdvertisingIdClientCallback {

    @NotNull
    private String advertisingId;

    @NotNull
    private final IAdvertisingIdUtility advertisingIdUtility;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @Nullable
    private Context context;

    @NotNull
    private final s coroutineScope;

    @NotNull
    private final String deviceId;

    @NotNull
    private final IDeviceUtility deviceUtility;

    @NotNull
    private final IRegulatoryService regulatoryService;

    @NotNull
    private final String sdkVersion;

    @Nullable
    private SessionManager sessionManager;
    private boolean sessionRequested;

    @NotNull
    private final VolumeService volumeService;

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.SessionRequestBuilder$createDevice$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.SessionRequestBuilder", f = "SessionManager.kt", i = {0, 0}, l = {157, 158}, m = "createDevice", n = {"this", "context"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return SessionRequestBuilder.this.createDevice(null, this);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.SessionRequestBuilder$createSessionRequest$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.SessionRequestBuilder", f = "SessionManager.kt", i = {0, 0, 0}, l = {138}, m = "createSessionRequest", n = {MBridgeConstans.DYNAMIC_VIEW_WX_APP, "sdk", "regs"}, s = {"L$0", "L$1", "L$2"})
    static final class C14661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14661(jc.c<? super C14661> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionRequestBuilder.this.createSessionRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.SessionRequestBuilder$onAdvertisingIdRetrieve$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.SessionRequestBuilder$onAdvertisingIdRetrieve$1", f = "SessionManager.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class C14671 extends SuspendLambda implements p {
        final /* synthetic */ String $advertisingId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14671(String str, jc.c<? super C14671> cVar) {
            super(2, cVar);
            this.$advertisingId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return SessionRequestBuilder.this.new C14671(this.$advertisingId, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IAdvertisingIdUtility iAdvertisingIdUtility = SessionRequestBuilder.this.advertisingIdUtility;
                String str = this.$advertisingId;
                String str2 = SessionRequestBuilder.this.deviceId;
                Boolean coppaApplies = SessionRequestBuilder.this.regulatoryService.getCoppaApplies();
                this.label = 1;
                if (iAdvertisingIdUtility.fetchAdvertisingId(str, str2, coppaApplies, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C14671) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public SessionRequestBuilder(@NotNull IDeviceUtility deviceUtility, @NotNull IRegulatoryService regulatoryService, @NotNull AudiomobSettings audiomobSettings, @NotNull String sdkVersion, @NotNull IAdvertisingIdUtility advertisingIdUtility, @NotNull VolumeService volumeService, @NotNull String deviceId, @NotNull s coroutineScope) {
        Intrinsics.checkNotNullParameter(deviceUtility, "deviceUtility");
        Intrinsics.checkNotNullParameter(regulatoryService, "regulatoryService");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(advertisingIdUtility, "advertisingIdUtility");
        Intrinsics.checkNotNullParameter(volumeService, "volumeService");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.deviceUtility = deviceUtility;
        this.regulatoryService = regulatoryService;
        this.audiomobSettings = audiomobSettings;
        this.sdkVersion = sdkVersion;
        this.advertisingIdUtility = advertisingIdUtility;
        this.volumeService = volumeService;
        this.deviceId = deviceId;
        this.coroutineScope = coroutineScope;
        this.advertisingId = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createDevice(android.content.Context r9, jc.c<? super com.audiomob.sdk.data.requests.Device> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.audiomob.sdk.managers.SessionRequestBuilder.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            com.audiomob.sdk.managers.SessionRequestBuilder$createDevice$1 r0 = (com.audiomob.sdk.managers.SessionRequestBuilder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.audiomob.sdk.managers.SessionRequestBuilder$createDevice$1 r0 = new com.audiomob.sdk.managers.SessionRequestBuilder$createDevice$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto L82
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r7.L$1
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Object r1 = r7.L$0
            com.audiomob.sdk.managers.SessionRequestBuilder r1 = (com.audiomob.sdk.managers.SessionRequestBuilder) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5f
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility r10 = r8.advertisingIdUtility
            java.lang.String r1 = r8.advertisingId
            java.lang.String r4 = r8.deviceId
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r5 = r8.regulatoryService
            java.lang.Boolean r5 = r5.getCoppaApplies()
            r7.L$0 = r8
            r7.L$1 = r9
            r7.label = r3
            java.lang.Object r10 = r10.fetchAdvertisingId(r1, r4, r5, r7)
            if (r10 != r0) goto L5e
            return r0
        L5e:
            r1 = r8
        L5f:
            r3 = r10
            com.audiomob.sdk.data.requests.ThirdPartyDeviceID r3 = (com.audiomob.sdk.data.requests.ThirdPartyDeviceID) r3
            com.audiomob.sdk.interfaces.utility.IDeviceUtility r10 = r1.deviceUtility
            java.lang.String r4 = r1.deviceId
            com.audiomob.sdk.services.VolumeService r5 = r1.volumeService
            float r5 = r5.getCurrentVolume()
            com.audiomob.sdk.interfaces.utility.IRegulatoryService r1 = r1.regulatoryService
            java.lang.Boolean r6 = r1.getCoppaApplies()
            r1 = 0
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r2
            r1 = r10
            r2 = r9
            java.lang.Object r10 = r1.createDevice(r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L82
            return r0
        L82:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.managers.SessionRequestBuilder.createDevice(android.content.Context, jc.c):java.lang.Object");
    }

    private final Regs createRegs() {
        return new Regs(this.regulatoryService.getGdprApplies(), this.regulatoryService.getCoppaApplies(), this.regulatoryService.getGppString(), this.regulatoryService.GetGppSidString(), this.regulatoryService.getTcString(), this.regulatoryService.getUsPrivacyString());
    }

    private final Sdk createSdk() {
        return new Sdk(SdkName.ANDROID, this.sdkVersion, new Settings(this.audiomobSettings.getBackgroundModeEnabled(), this.audiomobSettings.getSendGeoLocation(), this.regulatoryService.getSendConsentStrings(), this.audiomobSettings.getTrackingPreference()));
    }

    public final void close() {
        CoroutineScopeKt.cancel$default(this.coroutineScope, null, 1, null);
        this.context = null;
        this.sessionManager = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.audiomob.sdk.managers.ISessionRequestBuilder
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createSessionRequest(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull jc.c<? super com.audiomob.sdk.data.requests.AudiomobSessionRequest> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.audiomob.sdk.managers.SessionRequestBuilder.C14661
            if (r0 == 0) goto L13
            r0 = r10
            com.audiomob.sdk.managers.SessionRequestBuilder$createSessionRequest$1 r0 = (com.audiomob.sdk.managers.SessionRequestBuilder.C14661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.audiomob.sdk.managers.SessionRequestBuilder$createSessionRequest$1 r0 = new com.audiomob.sdk.managers.SessionRequestBuilder$createSessionRequest$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r9 = r0.L$2
            com.audiomob.sdk.data.requests.Regs r9 = (com.audiomob.sdk.data.requests.Regs) r9
            java.lang.Object r1 = r0.L$1
            com.audiomob.sdk.data.requests.Sdk r1 = (com.audiomob.sdk.data.requests.Sdk) r1
            java.lang.Object r0 = r0.L$0
            com.audiomob.sdk.data.requests.App r0 = (com.audiomob.sdk.data.requests.App) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L82
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            com.audiomob.sdk.data.requests.App r10 = new com.audiomob.sdk.data.requests.App
            com.audiomob.sdk.managers.AudiomobSettings r2 = r8.audiomobSettings
            java.lang.String r2 = r2.getBundleId()
            java.lang.String r4 = r9.getPackageName()
            java.lang.String r5 = "getPackageName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.content.pm.PackageManager r5 = r9.getPackageManager()
            java.lang.String r6 = r9.getPackageName()
            r7 = 0
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r7)
            java.lang.String r5 = r5.versionName
            if (r5 != 0) goto L64
            java.lang.String r5 = "unknown"
        L64:
            r10.<init>(r2, r4, r5)
            com.audiomob.sdk.data.requests.Sdk r2 = r8.createSdk()
            com.audiomob.sdk.data.requests.Regs r4 = r8.createRegs()
            r0.L$0 = r10
            r0.L$1 = r2
            r0.L$2 = r4
            r0.label = r3
            java.lang.Object r9 = r8.createDevice(r9, r0)
            if (r9 != r1) goto L7e
            return r1
        L7e:
            r0 = r10
            r1 = r2
            r10 = r9
            r9 = r4
        L82:
            com.audiomob.sdk.data.requests.Device r10 = (com.audiomob.sdk.data.requests.Device) r10
            com.audiomob.sdk.data.requests.AudiomobSessionRequest r2 = new com.audiomob.sdk.data.requests.AudiomobSessionRequest
            r2.<init>(r0, r10, r1, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.managers.SessionRequestBuilder.createSessionRequest(android.content.Context, jc.c):java.lang.Object");
    }

    @Override // com.audiomob.sdk.interfaces.utility.IAdvertisingIdClientCallback
    public void onAdvertisingIdRetrieve(@NotNull String advertisingId) {
        Context context;
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        this.advertisingId = advertisingId;
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C14671(advertisingId, null), 3, null);
        if (this.sessionRequested || (context = this.context) == null) {
            return;
        }
        this.sessionRequested = true;
        SessionManager sessionManager = this.sessionManager;
        if (sessionManager != null) {
            sessionManager.requestSession(context);
        }
    }

    public final void setSessionManager(@NotNull SessionManager sessionManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.sessionManager = sessionManager;
        this.context = context;
    }

    public /* synthetic */ SessionRequestBuilder(IDeviceUtility iDeviceUtility, IRegulatoryService iRegulatoryService, AudiomobSettings audiomobSettings, String str, IAdvertisingIdUtility iAdvertisingIdUtility, VolumeService volumeService, String str2, s sVar, int i10, kotlin.jvm.internal.l lVar) {
        this(iDeviceUtility, iRegulatoryService, audiomobSettings, str, iAdvertisingIdUtility, volumeService, str2, (i10 & 128) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}
