package com.moloco.sdk.internal.services.events;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.UserIntent;
import com.moloco.sdk.internal.services.E;
import com.moloco.sdk.internal.services.a;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.b0;
import com.moloco.sdk.internal.services.j;
import com.moloco.sdk.internal.services.j0;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.internal.services.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a implements com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f49307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.b f49308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f49309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f49310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.usertracker.e f49311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f49312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.proto.a f49313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b f49314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f49315i;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.events.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0, 0, 0, 0}, l = {67}, m = "userAdInteractionExt", n = {"this", "interaction", "$this$userAdInteractionExt_u24lambda_u240", "eventTimestamp"}, s = {"L$0", "L$1", "L$3", "J$0"})
    public static final class C0618a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f49318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f49319d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f49320e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f49321f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f49322g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f49324i;

        public C0618a(jc.c<? super C0618a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49322g = obj;
            this.f49324i |= Integer.MIN_VALUE;
            return a.this.a(0L, (a.AbstractC0733a) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0}, l = {52}, m = "userAdInteractionExtAsQueryParameter", n = {"url"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49326b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49328d;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49326b = obj;
            this.f49328d |= Integer.MIN_VALUE;
            return a.this.a(0L, (a.AbstractC0733a) null, (String) null, this);
        }
    }

    public a(@NotNull b0 appInfoService, @NotNull com.moloco.sdk.internal.services.b networkInfoService, @NotNull j0 deviceInfoService, @NotNull j screenInfoService, @NotNull com.moloco.sdk.internal.services.usertracker.e userIdentifierService, @NotNull r adDataService, @NotNull com.moloco.sdk.internal.services.proto.a encoderService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b userEventConfigService, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(appInfoService, "appInfoService");
        Intrinsics.checkNotNullParameter(networkInfoService, "networkInfoService");
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(screenInfoService, "screenInfoService");
        Intrinsics.checkNotNullParameter(userIdentifierService, "userIdentifierService");
        Intrinsics.checkNotNullParameter(adDataService, "adDataService");
        Intrinsics.checkNotNullParameter(encoderService, "encoderService");
        Intrinsics.checkNotNullParameter(userEventConfigService, "userEventConfigService");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.f49307a = appInfoService;
        this.f49308b = networkInfoService;
        this.f49309c = deviceInfoService;
        this.f49310d = screenInfoService;
        this.f49311e = userIdentifierService;
        this.f49312f = adDataService;
        this.f49313g = encoderService;
        this.f49314h = userEventConfigService;
        this.f49315i = sdkVersion;
    }

    @NotNull
    public final b0 b() {
        return this.f49307a;
    }

    @NotNull
    public final j0 c() {
        return this.f49309c;
    }

    @NotNull
    public final com.moloco.sdk.internal.services.proto.a d() {
        return this.f49313g;
    }

    @NotNull
    public final com.moloco.sdk.internal.services.b e() {
        return this.f49308b;
    }

    @NotNull
    public final j f() {
        return this.f49310d;
    }

    @NotNull
    public final String g() {
        return this.f49315i;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b h() {
        return this.f49314h;
    }

    @NotNull
    public final com.moloco.sdk.internal.services.usertracker.e i() {
        return this.f49311e;
    }

    @NotNull
    public final r a() {
        return this.f49312f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(long r11, @org.jetbrains.annotations.NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a.AbstractC0733a r13, @org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.String> r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.moloco.sdk.internal.services.events.a.b
            if (r0 == 0) goto L13
            r0 = r15
            com.moloco.sdk.internal.services.events.a$b r0 = (com.moloco.sdk.internal.services.events.a.b) r0
            int r1 = r0.f49328d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49328d = r1
            goto L18
        L13:
            com.moloco.sdk.internal.services.events.a$b r0 = new com.moloco.sdk.internal.services.events.a$b
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f49326b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f49328d
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.f49325a
            r14 = r11
            java.lang.String r14 = (java.lang.String) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L59
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            kotlin.ResultKt.throwOnFailure(r15)
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b r15 = r10.f49314h
            boolean r15 = r15.c()
            if (r15 != 0) goto L4e
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r8 = 4
            r9 = 0
            java.lang.String r5 = "CustomUserEventBuilderServiceImpl"
            java.lang.String r6 = "Event reporting config disabled, UserAdInteractionExt not reporting"
            r7 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r4, r5, r6, r7, r8, r9)
            return r14
        L4e:
            r0.f49325a = r14
            r0.f49328d = r3
            java.lang.Object r15 = r10.a(r11, r13, r0)
            if (r15 != r1) goto L59
            return r1
        L59:
            java.lang.String r15 = (java.lang.String) r15
            android.net.Uri r11 = android.net.Uri.parse(r14)
            android.net.Uri$Builder r11 = r11.buildUpon()
            java.lang.String r12 = "user_ad_interaction_ext"
            android.net.Uri$Builder r11 = r11.appendQueryParameter(r12, r15)
            android.net.Uri r11 = r11.build()
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.events.a.a(long, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a, java.lang.String, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a.AbstractC0733a r10, jc.c<? super java.lang.String> r11) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.events.a.a(long, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a, jc.c):java.lang.Object");
    }

    public final UserIntent.UserAdInteractionExt.c a(UserIntent.UserAdInteractionExt.c cVar) {
        UserIntent.UserAdInteractionExt.MolocoSDK.a aVarNewBuilder = UserIntent.UserAdInteractionExt.MolocoSDK.newBuilder();
        aVarNewBuilder.setCoreVer(this.f49315i);
        cVar.setSdk((UserIntent.UserAdInteractionExt.MolocoSDK) aVarNewBuilder.build());
        return cVar;
    }

    public final UserIntent.UserAdInteractionExt.c a(UserIntent.UserAdInteractionExt.c cVar, x xVar) {
        UserIntent.UserAdInteractionExt.Device.a aVarNewBuilder = UserIntent.UserAdInteractionExt.Device.newBuilder();
        aVarNewBuilder.setOsVer(xVar.x());
        aVarNewBuilder.setModel(xVar.v());
        aVarNewBuilder.setOs(UserIntent.UserAdInteractionExt.Device.OsType.ANDROID);
        aVarNewBuilder.setScreenScale(xVar.y());
        cVar.setDevice((UserIntent.UserAdInteractionExt.Device) aVarNewBuilder.build());
        return cVar;
    }

    public final UserIntent.UserAdInteractionExt.c a(UserIntent.UserAdInteractionExt.c cVar, com.moloco.sdk.internal.services.a aVar) {
        UserIntent.UserAdInteractionExt.Network.a aVarNewBuilder = UserIntent.UserAdInteractionExt.Network.newBuilder();
        if (aVar instanceof a.C0615a) {
            aVarNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.CELLULAR);
            aVarNewBuilder.setCarrier(((a.C0615a) aVar).a());
        } else if (Intrinsics.areEqual(aVar, a.b.f49049a)) {
            aVarNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.UNKNOWN);
        } else if (Intrinsics.areEqual(aVar, a.c.f49050a)) {
            aVarNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.WIFI);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        cVar.setNetwork((UserIntent.UserAdInteractionExt.Network) aVarNewBuilder.build());
        return cVar;
    }

    public final UserIntent.UserAdInteractionExt.c a(UserIntent.UserAdInteractionExt.c cVar, a0 a0Var) {
        UserIntent.UserAdInteractionExt.App.a aVarNewBuilder = UserIntent.UserAdInteractionExt.App.newBuilder();
        aVarNewBuilder.setId(a0Var.b());
        aVarNewBuilder.setVer(a0Var.c());
        cVar.setApp((UserIntent.UserAdInteractionExt.App) aVarNewBuilder.build());
        return cVar;
    }

    public final UserIntent.UserAdInteractionExt.c a(UserIntent.UserAdInteractionExt.c cVar, a.AbstractC0733a abstractC0733a, E e10) {
        if (abstractC0733a instanceof a.AbstractC0733a.e) {
            cVar.setImpInteraction((UserIntent.UserAdInteractionExt.ImpressionInteraction) UserIntent.UserAdInteractionExt.ImpressionInteraction.newBuilder().build());
        } else if (abstractC0733a instanceof a.AbstractC0733a.d) {
            UserIntent.UserAdInteractionExt.ClickInteraction.a aVarNewBuilder = UserIntent.UserAdInteractionExt.ClickInteraction.newBuilder();
            a.AbstractC0733a.d dVar = (a.AbstractC0733a.d) abstractC0733a;
            aVarNewBuilder.setClickPos(com.moloco.sdk.internal.services.events.b.a(dVar.b()));
            aVarNewBuilder.setScreenSize(com.moloco.sdk.internal.services.events.b.a(e10));
            a.AbstractC0733a.g gVarD = dVar.d();
            if (gVarD != null) {
                aVarNewBuilder.setViewSize(com.moloco.sdk.internal.services.events.b.a(gVarD));
            }
            a.AbstractC0733a.f fVarC = dVar.c();
            if (fVarC != null) {
                aVarNewBuilder.setViewPos(com.moloco.sdk.internal.services.events.b.a(fVarC));
            }
            List<a.AbstractC0733a.c> listA = dVar.a();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listA, 10));
            for (a.AbstractC0733a.c cVar2 : listA) {
                UserIntent.UserAdInteractionExt.Button.a aVarNewBuilder2 = UserIntent.UserAdInteractionExt.Button.newBuilder();
                aVarNewBuilder2.setType(com.moloco.sdk.internal.services.events.b.a(cVar2.d()));
                aVarNewBuilder2.setPos(com.moloco.sdk.internal.services.events.b.a(cVar2.e()));
                aVarNewBuilder2.setSize(com.moloco.sdk.internal.services.events.b.a(cVar2.f()));
                arrayList.add((UserIntent.UserAdInteractionExt.Button) aVarNewBuilder2.build());
            }
            aVarNewBuilder.addAllButtons(arrayList);
            cVar.setClickInteraction((UserIntent.UserAdInteractionExt.ClickInteraction) aVarNewBuilder.build());
        } else if (abstractC0733a instanceof a.AbstractC0733a.b) {
            UserIntent.UserAdInteractionExt.AppForegroundingInteraction.a aVarNewBuilder3 = UserIntent.UserAdInteractionExt.AppForegroundingInteraction.newBuilder();
            aVarNewBuilder3.setBgTsMs(((a.AbstractC0733a.b) abstractC0733a).b());
            cVar.setAppForegroundingInteraction((UserIntent.UserAdInteractionExt.AppForegroundingInteraction) aVarNewBuilder3.build());
        } else if (abstractC0733a instanceof a.AbstractC0733a.C0734a) {
            cVar.setAppBackgroundingInteraction((UserIntent.UserAdInteractionExt.AppBackgroundingInteraction) UserIntent.UserAdInteractionExt.AppBackgroundingInteraction.newBuilder().build());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return cVar;
    }
}
