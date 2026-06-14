package io.odeeo.internal.h1;

import android.content.Context;
import com.iab.omid.library.odeeoio.Omid;
import io.odeeo.sdk.y;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.x1.h f72419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f72420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f72421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f72422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Context f72423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final y f72424f;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.OdeeoSDKParameters", f = "OdeeoSDKParameters.kt", i = {0, 1}, l = {28, 32}, m = "initParameters", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f72426b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72428d;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72426b = obj;
            this.f72428d |= Integer.MIN_VALUE;
            return h.this.initParameters(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.config.OdeeoSDKParameters$initParameters$2", f = "OdeeoSDKParameters.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72429a;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return h.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f72429a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h hVar = h.this;
            hVar.initOmid$odeeoSdk_release(hVar.getContext());
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public h(@NotNull io.odeeo.internal.x1.h networkManager, @NotNull io.odeeo.internal.j2.a personalInfo, @NotNull io.odeeo.internal.e1.d sessionManager, @NotNull io.odeeo.internal.h1.a configManager, @NotNull Context context, @NotNull y volumeChangeNotifier) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(volumeChangeNotifier, "volumeChangeNotifier");
        this.f72419a = networkManager;
        this.f72420b = personalInfo;
        this.f72421c = sessionManager;
        this.f72422d = configManager;
        this.f72423e = context;
        this.f72424f = volumeChangeNotifier;
    }

    @NotNull
    public final io.odeeo.internal.h1.a getConfigManager() {
        return this.f72422d;
    }

    @NotNull
    public final Context getContext() {
        return this.f72423e;
    }

    @NotNull
    public final io.odeeo.internal.x1.h getNetworkManager() {
        return this.f72419a;
    }

    @NotNull
    public final io.odeeo.internal.j2.a getPersonalInfo() {
        return this.f72420b;
    }

    @NotNull
    public final io.odeeo.internal.e1.d getSessionManager() {
        return this.f72421c;
    }

    @NotNull
    public final y getVolumeChangeNotifier() {
        return this.f72424f;
    }

    public final void initOmid$odeeoSdk_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Omid.isActive()) {
            return;
        }
        Omid.activate(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initParameters(@org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<kotlin.m, ? extends java.lang.Throwable>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.odeeo.internal.h1.h.a
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.internal.h1.h$a r0 = (io.odeeo.internal.h1.h.a) r0
            int r1 = r0.f72428d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f72428d = r1
            goto L18
        L13:
            io.odeeo.internal.h1.h$a r0 = new io.odeeo.internal.h1.h$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f72426b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f72428d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.f72425a
            io.odeeo.internal.h1.h r0 = (io.odeeo.internal.h1.h) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            java.lang.Object r2 = r0.f72425a
            io.odeeo.internal.h1.h r2 = (io.odeeo.internal.h1.h) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5b
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            io.odeeo.sdk.OdeeoSDK r7 = io.odeeo.sdk.OdeeoSDK.INSTANCE
            kotlinx.coroutines.r0 r7 = r7.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()
            io.odeeo.internal.h1.h$b r2 = new io.odeeo.internal.h1.h$b
            r2.<init>(r3)
            r0.f72425a = r6
            r0.f72428d = r5
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L5a
            return r1
        L5a:
            r2 = r6
        L5b:
            io.odeeo.internal.h1.a r7 = r2.getConfigManager()
            r0.f72425a = r2
            r0.f72428d = r4
            r4 = 0
            java.lang.Object r7 = io.odeeo.internal.h1.a.fetchGlobalConfig$default(r7, r4, r0, r5, r3)
            if (r7 != r1) goto L6b
            return r1
        L6b:
            r0 = r2
        L6c:
            io.odeeo.internal.c.c r7 = (io.odeeo.internal.c.c) r7
            boolean r1 = r7 instanceof io.odeeo.internal.c.b
            if (r1 == 0) goto L8d
            io.odeeo.internal.c.b r7 = (io.odeeo.internal.c.b) r7
            java.lang.Object r7 = r7.getValue()
            io.odeeo.internal.i1.b r7 = (io.odeeo.internal.i1.b) r7
            io.odeeo.internal.e1.d r0 = r0.getSessionManager()
            java.lang.String r7 = r7.getTrackingSessionEventApi()
            r0.setTrackingEventURL(r7)
            io.odeeo.internal.c.b r7 = new io.odeeo.internal.c.b
            kotlin.m r0 = kotlin.m.f77947a
            r7.<init>(r0)
            goto L91
        L8d:
            boolean r0 = r7 instanceof io.odeeo.internal.c.a
            if (r0 == 0) goto L92
        L91:
            return r7
        L92:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.h1.h.initParameters(jc.c):java.lang.Object");
    }
}
