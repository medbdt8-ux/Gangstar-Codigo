package io.odeeo.internal.l1;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import io.odeeo.internal.l1.d;
import io.odeeo.internal.l1.i;
import io.odeeo.internal.l1.u;
import io.odeeo.internal.t1.e;
import io.odeeo.internal.w1.a;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.advertisement.data.AdInfo;
import io.odeeo.sdk.callbackData.AdData;
import io.odeeo.sdk.callbackData.ImpressionData;
import io.odeeo.sdk.displaybanner.listener.DisplayCloseReason;
import io.odeeo.sdk.displaybanner.listener.DisplayListener;
import io.odeeo.sdk.displaybanner.listener.DisplayListenerStore;
import io.odeeo.sdk.displaybanner.listener.LoadFailReason;
import io.odeeo.sdk.displaybanner.listener.ShowFailReason;
import io.odeeo.sdk.domain.PlacementId;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements io.odeeo.internal.l1.k, e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.m1.a f73006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f73007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.u1.c f73008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b0 f73009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l1.a f73010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l1.d f73011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l1.m f73012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Mutex f73013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f73014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final DisplayListenerStore f73015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.r1.a f73016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.w1.a f73017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.x1.f f73018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.n1.a f73019n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.s1.b f73020o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l1.i f73021p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.t1.d f73022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final r f73023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.l1.h f73024s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.o1.a f73025t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.a f73026u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.e1.d f73027v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.j2.a f73028w;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73029a;

        static {
            int[] iArr = new int[io.odeeo.internal.q1.c.values().length];
            iArr[io.odeeo.internal.q1.c.NOT_CREATED.ordinal()] = 1;
            iArr[io.odeeo.internal.q1.c.DESTROYED.ordinal()] = 2;
            iArr[io.odeeo.internal.q1.c.HIDDEN.ordinal()] = 3;
            iArr[io.odeeo.internal.q1.c.VISIBLE.ordinal()] = 4;
            f73029a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$destroyAd$1", f = "DisplayBannerAdUnit.kt", i = {0, 1}, l = {724, 445}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73032c;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Mutex mutex;
            l lVar;
            l lVar2;
            Mutex mutex2;
            AdInfo adInfo;
            String trackingEventPayload$odeeoSdk_release;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73032c;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = l.this.f73013h;
                    lVar = l.this;
                    this.f73030a = mutex;
                    this.f73031b = lVar;
                    this.f73032c = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        lVar2 = (l) this.f73031b;
                        mutex2 = (Mutex) this.f73030a;
                        try {
                            ResultKt.throwOnFailure(obj);
                            lVar2.f73010e.clearActivity();
                            lVar2.f73021p.clear();
                            lVar2.f73012g.updateState(new io.odeeo.internal.q1.a(io.odeeo.internal.q1.b.IDLE, io.odeeo.internal.q1.c.DESTROYED));
                            kotlin.m mVar = kotlin.m.f77947a;
                            mutex2.unlock(null);
                            return kotlin.m.f77947a;
                        } catch (Throwable th) {
                            th = th;
                            mutex = mutex2;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    lVar = (l) this.f73031b;
                    Mutex mutex3 = (Mutex) this.f73030a;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                lVar.f73020o.cancelAll();
                io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(lVar.f73012g);
                if (aVar.getViewState() == io.odeeo.internal.q1.c.NOT_CREATED) {
                    a.C1045a.e$default(lVar.f73017l, "destroyAd() called before view creation - ignoring", (Throwable) null, 2, (Object) null);
                } else {
                    if (aVar.getViewState() != io.odeeo.internal.q1.c.DESTROYED) {
                        if (io.odeeo.internal.l1.p.get(lVar.f73012g).getViewState() == io.odeeo.internal.q1.c.VISIBLE) {
                            d.b adInfo2 = lVar.f73011f.getAdInfo();
                            if (adInfo2 == null || (adInfo = adInfo2.getAdInfo()) == null || (trackingEventPayload$odeeoSdk_release = adInfo.getTrackingEventPayload$odeeoSdk_release()) == null) {
                                trackingEventPayload$odeeoSdk_release = "";
                            }
                            lVar.f73023r.sendInternalCloseAdEvent(trackingEventPayload$odeeoSdk_release);
                        }
                        lVar.f73022q.stopTracking();
                        lVar.f73016k.stopAndClear();
                        lVar.g();
                        lVar.d();
                        lVar.f73008c.destroyAd();
                        io.odeeo.internal.l1.d dVar = lVar.f73011f;
                        this.f73030a = mutex;
                        this.f73031b = lVar;
                        this.f73032c = 2;
                        if (dVar.removeAdInfo(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lVar2 = lVar;
                        mutex2 = mutex;
                        lVar2.f73010e.clearActivity();
                        lVar2.f73021p.clear();
                        lVar2.f73012g.updateState(new io.odeeo.internal.q1.a(io.odeeo.internal.q1.b.IDLE, io.odeeo.internal.q1.c.DESTROYED));
                        kotlin.m mVar2 = kotlin.m.f77947a;
                        mutex2.unlock(null);
                        return kotlin.m.f77947a;
                    }
                    lVar.f73017l.d("destroyAd() - already destroyed");
                }
                mutex2 = mutex;
                kotlin.m mVar22 = kotlin.m.f77947a;
                mutex2.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th2) {
                th = th2;
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 0, 0}, l = {724}, m = "handleAdLoadSuccess", n = {"this", "adInfo", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f73036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f73037d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73039f;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73037d = obj;
            this.f73039f |= Integer.MIN_VALUE;
            return l.this.a((d.b) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 0}, l = {724}, m = "handleNetworkFailure", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f73042c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f73044e;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73042c = obj;
            this.f73044e |= Integer.MIN_VALUE;
            return l.this.a(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 0, 0}, l = {724}, m = "handleViewClicked", n = {"this", NotificationCompat.CATEGORY_EVENT, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f73047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f73048d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73050f;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73048d = obj;
            this.f73050f |= Integer.MIN_VALUE;
            return l.this.a((u.b) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 0, 0}, l = {724}, m = "handleViewError", n = {"this", "$this$withLock_u24default$iv", IronSourceConstants.EVENTS_ERROR_CODE}, s = {"L$0", "L$1", "I$0"})
    public static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f73054d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73056f;

        public f(jc.c<? super f> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73054d = obj;
            this.f73056f |= Integer.MIN_VALUE;
            return l.this.a(0, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$isAdAvailable$1", f = "DisplayBannerAdUnit.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73059c;

        public g(jc.c<? super g> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new g(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Mutex mutex;
            l lVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73059c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = l.this.f73013h;
                l lVar2 = l.this;
                this.f73057a = mutex;
                this.f73058b = lVar2;
                this.f73059c = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lVar = lVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (l) this.f73058b;
                mutex = (Mutex) this.f73057a;
                ResultKt.throwOnFailure(obj);
            }
            try {
                io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(lVar.f73012g);
                if (aVar.getViewState() != io.odeeo.internal.q1.c.DESTROYED && aVar.getNetworkState() == io.odeeo.internal.q1.b.CACHED) {
                    lVar.f73017l.d("Cache validation failed in isAdAvailable - updating state to FAILED");
                    lVar.a(io.odeeo.internal.q1.b.FAILED);
                }
                kotlin.m mVar = kotlin.m.f77947a;
                mutex.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$loadAd$1", f = "DisplayBannerAdUnit.kt", i = {}, l = {158, 161, 165, 167}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73061a;

        public h(jc.c<? super h> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new h(cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r6.f73061a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2c
                if (r1 == r5) goto L28
                if (r1 == r4) goto L24
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7c
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6a
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5c
            L28:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3a
            L2c:
                kotlin.ResultKt.throwOnFailure(r7)
                io.odeeo.internal.l1.l r7 = io.odeeo.internal.l1.l.this
                r6.f73061a = r5
                java.lang.Object r7 = io.odeeo.internal.l1.l.access$performInitialValidation(r7, r6)
                if (r7 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 != 0) goto L45
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            L45:
                io.odeeo.internal.l1.l r7 = io.odeeo.internal.l1.l.this
                io.odeeo.internal.x1.f r7 = io.odeeo.internal.l1.l.access$getNetworkChecker$p(r7)
                boolean r7 = r7.isConnected()
                if (r7 != 0) goto L5f
                io.odeeo.internal.l1.l r7 = io.odeeo.internal.l1.l.this
                r6.f73061a = r4
                java.lang.Object r7 = io.odeeo.internal.l1.l.access$handleNetworkFailure(r7, r6)
                if (r7 != r0) goto L5c
                return r0
            L5c:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            L5f:
                io.odeeo.internal.l1.l r7 = io.odeeo.internal.l1.l.this
                r6.f73061a = r3
                java.lang.Object r7 = io.odeeo.internal.l1.l.access$loadAdInfo(r7, r6)
                if (r7 != r0) goto L6a
                return r0
            L6a:
                io.odeeo.internal.l1.d$b r7 = (io.odeeo.internal.l1.d.b) r7
                if (r7 != 0) goto L71
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            L71:
                io.odeeo.internal.l1.l r1 = io.odeeo.internal.l1.l.this
                r6.f73061a = r2
                java.lang.Object r7 = io.odeeo.internal.l1.l.access$handleAdLoadSuccess(r1, r7, r6)
                if (r7 != r0) goto L7c
                return r0
            L7c:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 1, 1, 1}, l = {234, 724}, m = "loadAdInfo", n = {"this", "this", "reason", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f73065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f73066d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73068f;

        public i(jc.c<? super i> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73066d = obj;
            this.f73068f |= Integer.MIN_VALUE;
            return l.this.b(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit", f = "DisplayBannerAdUnit.kt", i = {0, 0, 0}, l = {724}, m = "performInitialValidation", n = {"this", "shouldAbort", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f73071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f73072d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73074f;

        public j(jc.c<? super j> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f73072d = obj;
            this.f73074f |= Integer.MIN_VALUE;
            return l.this.c(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$removeAd$1", f = "DisplayBannerAdUnit.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class k extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73077c;

        public k(jc.c<? super k> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new k(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Mutex mutex;
            l lVar;
            AdInfo adInfo;
            String trackingEventPayload$odeeoSdk_release;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73077c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = l.this.f73013h;
                l lVar2 = l.this;
                this.f73075a = mutex;
                this.f73076b = lVar2;
                this.f73077c = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lVar = lVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (l) this.f73076b;
                mutex = (Mutex) this.f73075a;
                ResultKt.throwOnFailure(obj);
            }
            try {
                io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(lVar.f73012g);
                if (aVar.getViewState() == io.odeeo.internal.q1.c.DESTROYED) {
                    a.C1045a.e$default(lVar.f73017l, "removeAd() called after destruction - ignoring", (Throwable) null, 2, (Object) null);
                } else if (aVar.getViewState() == io.odeeo.internal.q1.c.NOT_CREATED) {
                    lVar.f73017l.w("removeAd() called before view creation - ignoring");
                } else {
                    io.odeeo.internal.q1.c viewState = aVar.getViewState();
                    io.odeeo.internal.q1.c cVar = io.odeeo.internal.q1.c.VISIBLE;
                    if (viewState != cVar) {
                        lVar.f73017l.w("removeAd() called when banner not visible - ignoring");
                    } else {
                        lVar.f73022q.stopTracking();
                        lVar.f73016k.stopAndClear();
                        lVar.f73008c.removeAd();
                        if (io.odeeo.internal.l1.p.get(lVar.f73012g).getViewState() == cVar) {
                            d.b adInfo2 = lVar.f73011f.getAdInfo();
                            if (adInfo2 == null || (adInfo = adInfo2.getAdInfo()) == null || (trackingEventPayload$odeeoSdk_release = adInfo.getTrackingEventPayload$odeeoSdk_release()) == null) {
                                trackingEventPayload$odeeoSdk_release = "";
                            }
                            lVar.f73023r.sendInternalCloseAdEvent(trackingEventPayload$odeeoSdk_release);
                        }
                        lVar.f73012g.updateState(io.odeeo.internal.q1.a.copy$default(aVar, null, io.odeeo.internal.q1.c.HIDDEN, 1, null));
                        DisplayListener listener = lVar.f73015j.getListener();
                        if (listener != null) {
                            listener.onClose(DisplayCloseReason.AdRemovedByDev);
                        }
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
                mutex.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.l1.l$l, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$setCustomTag$1", f = "DisplayBannerAdUnit.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class C0984l extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f73081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73082d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f73084f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0984l(String str, jc.c<? super C0984l> cVar) {
            super(2, cVar);
            this.f73084f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new C0984l(this.f73084f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            l lVar;
            Mutex mutex;
            String str;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73082d;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = l.this.f73013h;
                lVar = l.this;
                String str2 = this.f73084f;
                this.f73079a = mutex2;
                this.f73080b = lVar;
                this.f73081c = str2;
                this.f73082d = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                str = str2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f73081c;
                lVar = (l) this.f73080b;
                mutex = (Mutex) this.f73079a;
                ResultKt.throwOnFailure(obj);
            }
            try {
                io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(lVar.f73012g);
                if (aVar.getViewState() == io.odeeo.internal.q1.c.DESTROYED) {
                    a.C1045a.e$default(lVar.f73017l, "setCustomTag() called after destruction - ignoring", (Throwable) null, 2, (Object) null);
                } else if (aVar.getViewState() == io.odeeo.internal.q1.c.NOT_CREATED) {
                    a.C1045a.e$default(lVar.f73017l, "setCustomTag() called before view creation - ignoring", (Throwable) null, 2, (Object) null);
                } else {
                    lVar.f73021p.setCustomTag(str);
                }
                kotlin.m mVar = kotlin.m.f77947a;
                mutex.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C0984l) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$setupEventCollector$1", f = "DisplayBannerAdUnit.kt", i = {}, l = {546, 547}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f73085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f73086b;

        public m(jc.c<? super m> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            m mVar = l.this.new m(cVar);
            mVar.f73086b = obj;
            return mVar;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull u uVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((m) create(uVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73085a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                u uVar = (u) this.f73086b;
                if (uVar instanceof u.b) {
                    this.f73085a = 1;
                    if (l.this.a((u.b) uVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (uVar instanceof u.c) {
                    l lVar = l.this;
                    int errorCode = ((u.c) uVar).getErrorCode();
                    this.f73085a = 2;
                    if (lVar.a(errorCode, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (uVar instanceof u.a) {
                    l.this.b();
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$showAd$1", f = "DisplayBannerAdUnit.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class n extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73090c;

        public n(jc.c<? super n> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new n(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Mutex mutex;
            l lVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73090c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ShowFailReason showFailReasonH = l.this.h();
                if (showFailReasonH != null) {
                    l.this.a(showFailReasonH);
                    return kotlin.m.f77947a;
                }
                mutex = l.this.f73013h;
                l lVar2 = l.this;
                this.f73088a = mutex;
                this.f73089b = lVar2;
                this.f73090c = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lVar = lVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (l) this.f73089b;
                mutex = (Mutex) this.f73088a;
                ResultKt.throwOnFailure(obj);
            }
            try {
                lVar.a();
                kotlin.m mVar = kotlin.m.f77947a;
                mutex.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((n) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class o extends Lambda implements oc.l {

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f73093a;

            static {
                int[] iArr = new int[io.odeeo.internal.e1.a.values().length];
                iArr[io.odeeo.internal.e1.a.BACKGROUND.ordinal()] = 1;
                iArr[io.odeeo.internal.e1.a.FOREGROUND.ordinal()] = 2;
                f73093a = iArr;
            }
        }

        public o() {
            super(1);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.odeeo.internal.e1.a) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull io.odeeo.internal.e1.a applicationState) {
            Intrinsics.checkNotNullParameter(applicationState, "applicationState");
            int i10 = a.f73093a[applicationState.ordinal()];
            if (i10 == 1) {
                l.this.f73017l.d("Application went to background - pausing viewability tracking");
                l.this.f73022q.pauseTracking();
            } else {
                if (i10 != 2) {
                    return;
                }
                l.this.f73017l.d("Application returned to foreground - resuming viewability tracking");
                l.this.f73022q.resumeTracking();
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.displaybanner.DisplayBannerAdUnit$triggerMultipleLoadAdCallsDuringHoldError$1", f = "DisplayBannerAdUnit.kt", i = {0}, l = {724}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class p extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f73094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f73095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73096c;

        public p(jc.c<? super p> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return l.this.new p(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Mutex mutex;
            l lVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f73096c;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = l.this.f73013h;
                l lVar2 = l.this;
                this.f73094a = mutex;
                this.f73095b = lVar2;
                this.f73096c = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lVar = lVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (l) this.f73095b;
                mutex = (Mutex) this.f73094a;
                ResultKt.throwOnFailure(obj);
            }
            try {
                DisplayListener listener = lVar.f73015j.getListener();
                if (listener != null) {
                    listener.onLoadFailed(LoadFailReason.LoadAlreadyInProgress);
                }
                kotlin.m mVar = kotlin.m.f77947a;
                mutex.unlock(null);
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((p) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public l(@NotNull io.odeeo.internal.m1.a displayBannerConfig, @NotNull String placementID, @NotNull io.odeeo.internal.u1.c displayBannerWrapper, @NotNull b0 urlLauncher, @NotNull io.odeeo.internal.l1.a activityProvider, @NotNull io.odeeo.internal.l1.d adInfoCacheProvider, @NotNull io.odeeo.internal.l1.m stateProvider, @NotNull Mutex mutex, @NotNull kotlinx.coroutines.s coroutineScope, @NotNull DisplayListenerStore displayListenerStore, @NotNull io.odeeo.internal.r1.a omSdkStorage, @NotNull io.odeeo.internal.w1.a logger, @NotNull io.odeeo.internal.x1.f networkChecker, @NotNull io.odeeo.internal.n1.a errorMapper, @NotNull io.odeeo.internal.s1.b jobRegistry, @NotNull io.odeeo.internal.l1.i customTagStorage, @NotNull io.odeeo.internal.t1.d viewabilityManager, @NotNull r eventTracker, @NotNull io.odeeo.internal.l1.h applicationStateProvider, @NotNull io.odeeo.internal.o1.a displayBannerTrackingMapper, @NotNull io.odeeo.internal.h1.a configManager, @NotNull io.odeeo.internal.e1.d sessionManager, @NotNull io.odeeo.internal.j2.a personalInfo) {
        Intrinsics.checkNotNullParameter(displayBannerConfig, "displayBannerConfig");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(displayBannerWrapper, "displayBannerWrapper");
        Intrinsics.checkNotNullParameter(urlLauncher, "urlLauncher");
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        Intrinsics.checkNotNullParameter(adInfoCacheProvider, "adInfoCacheProvider");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(displayListenerStore, "displayListenerStore");
        Intrinsics.checkNotNullParameter(omSdkStorage, "omSdkStorage");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(networkChecker, "networkChecker");
        Intrinsics.checkNotNullParameter(errorMapper, "errorMapper");
        Intrinsics.checkNotNullParameter(jobRegistry, "jobRegistry");
        Intrinsics.checkNotNullParameter(customTagStorage, "customTagStorage");
        Intrinsics.checkNotNullParameter(viewabilityManager, "viewabilityManager");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(applicationStateProvider, "applicationStateProvider");
        Intrinsics.checkNotNullParameter(displayBannerTrackingMapper, "displayBannerTrackingMapper");
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(personalInfo, "personalInfo");
        this.f73006a = displayBannerConfig;
        this.f73007b = placementID;
        this.f73008c = displayBannerWrapper;
        this.f73009d = urlLauncher;
        this.f73010e = activityProvider;
        this.f73011f = adInfoCacheProvider;
        this.f73012g = stateProvider;
        this.f73013h = mutex;
        this.f73014i = coroutineScope;
        this.f73015j = displayListenerStore;
        this.f73016k = omSdkStorage;
        this.f73017l = logger;
        this.f73018m = networkChecker;
        this.f73019n = errorMapper;
        this.f73020o = jobRegistry;
        this.f73021p = customTagStorage;
        this.f73022q = viewabilityManager;
        this.f73023r = eventTracker;
        this.f73024s = applicationStateProvider;
        this.f73025t = displayBannerTrackingMapper;
        this.f73026u = configManager;
        this.f73027v = sessionManager;
        this.f73028w = personalInfo;
        e();
        a(displayBannerWrapper);
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c<? super kotlin.m> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.odeeo.internal.l1.l.d
            if (r0 == 0) goto L13
            r0 = r6
            io.odeeo.internal.l1.l$d r0 = (io.odeeo.internal.l1.l.d) r0
            int r1 = r0.f73044e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f73044e = r1
            goto L18
        L13:
            io.odeeo.internal.l1.l$d r0 = new io.odeeo.internal.l1.l$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f73042c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f73044e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r1 = r0.f73041b
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r0.f73040a
            io.odeeo.internal.l1.l r0 = (io.odeeo.internal.l1.l) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            io.odeeo.internal.w1.a r6 = r5.f73017l
            java.lang.String r2 = "No internet connection - aborting loadAd"
            r6.w(r2)
            kotlinx.coroutines.sync.Mutex r6 = r5.f73013h
            r0.f73040a = r5
            r0.f73041b = r6
            r0.f73044e = r4
            java.lang.Object r0 = r6.lock(r3, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r0 = r5
            r1 = r6
        L55:
            io.odeeo.internal.q1.b r6 = io.odeeo.internal.q1.b.FAILED     // Catch: java.lang.Throwable -> L70
            r0.a(r6)     // Catch: java.lang.Throwable -> L70
            kotlin.m r6 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L70
            r1.unlock(r3)
            io.odeeo.sdk.displaybanner.listener.DisplayListenerStore r6 = r0.f73015j
            io.odeeo.sdk.displaybanner.listener.DisplayListener r6 = r6.getListener()
            if (r6 != 0) goto L68
            goto L6d
        L68:
            io.odeeo.sdk.displaybanner.listener.LoadFailReason r0 = io.odeeo.sdk.displaybanner.listener.LoadFailReason.InternetConnectionOff
            r6.onLoadFailed(r0)
        L6d:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L70:
            r6 = move-exception
            r1.unlock(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.a(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #0 {all -> 0x00ac, blocks: (B:26:0x008a, B:29:0x00a3), top: B:37:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(jc.c<? super io.odeeo.internal.l1.d.b> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.odeeo.internal.l1.l.i
            if (r0 == 0) goto L13
            r0 = r8
            io.odeeo.internal.l1.l$i r0 = (io.odeeo.internal.l1.l.i) r0
            int r1 = r0.f73068f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f73068f = r1
            goto L18
        L13:
            io.odeeo.internal.l1.l$i r0 = new io.odeeo.internal.l1.l$i
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f73066d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f73068f
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r3) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r1 = r0.f73065c
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r0.f73064b
            io.odeeo.sdk.displaybanner.listener.LoadFailReason r2 = (io.odeeo.sdk.displaybanner.listener.LoadFailReason) r2
            java.lang.Object r0 = r0.f73063a
            io.odeeo.internal.l1.l r0 = (io.odeeo.internal.l1.l) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8a
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L41:
            java.lang.Object r2 = r0.f73063a
            io.odeeo.internal.l1.l r2 = (io.odeeo.internal.l1.l) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            io.odeeo.internal.l1.d r8 = r7.f73011f
            java.lang.String r2 = r7.f73007b
            io.odeeo.internal.l1.i r6 = r7.f73021p
            java.lang.String r6 = r6.getCustomTag()
            r0.f73063a = r7
            r0.f73068f = r3
            java.lang.Object r8 = r8.loadAdInfo(r2, r6, r0)
            if (r8 != r1) goto L61
            return r1
        L61:
            r2 = r7
        L62:
            io.odeeo.internal.c.c r8 = (io.odeeo.internal.c.c) r8
            boolean r3 = r8 instanceof io.odeeo.internal.c.a
            if (r3 == 0) goto Lb1
            io.odeeo.internal.n1.a r3 = r2.f73019n
            io.odeeo.internal.c.a r8 = (io.odeeo.internal.c.a) r8
            java.lang.Object r8 = r8.getError()
            io.odeeo.internal.v1.a r8 = (io.odeeo.internal.v1.a) r8
            io.odeeo.sdk.displaybanner.listener.LoadFailReason r8 = r3.map(r8)
            kotlinx.coroutines.sync.Mutex r3 = r2.f73013h
            r0.f73063a = r2
            r0.f73064b = r8
            r0.f73065c = r3
            r0.f73068f = r4
            java.lang.Object r0 = r3.lock(r5, r0)
            if (r0 != r1) goto L87
            return r1
        L87:
            r0 = r2
            r1 = r3
            r2 = r8
        L8a:
            io.odeeo.internal.q1.b r8 = io.odeeo.internal.q1.b.FAILED     // Catch: java.lang.Throwable -> Lac
            r0.a(r8)     // Catch: java.lang.Throwable -> Lac
            io.odeeo.internal.w1.a r8 = r0.f73017l     // Catch: java.lang.Throwable -> Lac
            java.lang.String r3 = "Failed to load ad info: "
            java.lang.String r3 = kotlin.jvm.internal.Intrinsics.stringPlus(r3, r2)     // Catch: java.lang.Throwable -> Lac
            io.odeeo.internal.w1.a.C1045a.e$default(r8, r3, r5, r4, r5)     // Catch: java.lang.Throwable -> Lac
            io.odeeo.sdk.displaybanner.listener.DisplayListenerStore r8 = r0.f73015j     // Catch: java.lang.Throwable -> Lac
            io.odeeo.sdk.displaybanner.listener.DisplayListener r8 = r8.getListener()     // Catch: java.lang.Throwable -> Lac
            if (r8 != 0) goto La3
            goto La8
        La3:
            r8.onLoadFailed(r2)     // Catch: java.lang.Throwable -> Lac
            kotlin.m r8 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> Lac
        La8:
            r1.unlock(r5)
            return r5
        Lac:
            r8 = move-exception
            r1.unlock(r5)
            throw r8
        Lb1:
            io.odeeo.internal.c.b r8 = (io.odeeo.internal.c.b) r8
            java.lang.Object r8 = r8.getValue()
            io.odeeo.internal.l1.d$b r8 = (io.odeeo.internal.l1.d.b) r8
            io.odeeo.internal.w1.a r0 = r2.f73017l
            java.lang.String r1 = r2.f73007b
            java.lang.String r2 = "Bid response received successfully for placement: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.stringPlus(r2, r1)
            r0.d(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.b(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(jc.c<? super java.lang.Boolean> r9) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.c(jc.c):java.lang.Object");
    }

    @Override // io.odeeo.internal.l1.k
    @NotNull
    public View createDisplayBannerView() {
        io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(this.f73012g);
        int i10 = a.f73029a[aVar.getViewState().ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f73012g.updateState(io.odeeo.internal.q1.a.copy$default(aVar, null, io.odeeo.internal.q1.c.HIDDEN, 1, null));
        }
        return this.f73008c.getView();
    }

    public final void d() {
        View view = this.f73008c.getView();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    @Override // io.odeeo.internal.l1.k
    public void destroyAd() {
        BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new b(null), 3, null);
    }

    public final void e() {
        this.f73006a.applyParams(this.f73008c.getView());
    }

    public final void f() {
        this.f73024s.startTracking(this.f73014i, new o());
    }

    public final void g() {
        this.f73024s.stopTracking();
    }

    @Override // io.odeeo.internal.l1.k
    @Nullable
    public Activity getActivity() {
        return this.f73010e.getActivity();
    }

    @Override // io.odeeo.internal.l1.k
    @NotNull
    public View getExistingDisplayBannerView() {
        return this.f73008c.getView();
    }

    @Override // io.odeeo.internal.l1.k
    @NotNull
    public io.odeeo.internal.q1.a getState() {
        return io.odeeo.internal.l1.p.get(this.f73012g);
    }

    public final ShowFailReason h() {
        if (this.f73018m.isConnected()) {
            return null;
        }
        this.f73017l.w("No internet connection - aborting showAd");
        return ShowFailReason.InternetConnectionOff;
    }

    @Override // io.odeeo.internal.l1.k
    public boolean isAdAvailable() {
        if (io.odeeo.internal.l1.p.get(this.f73012g).getNetworkState() == io.odeeo.internal.q1.b.CACHED) {
            boolean zIsCacheValid = this.f73011f.isCacheValid();
            boolean zIsPayloadValid = this.f73011f.isPayloadValid();
            if (zIsCacheValid && zIsPayloadValid) {
                return true;
            }
            BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new g(null), 3, null);
        }
        return false;
    }

    @Override // io.odeeo.internal.l1.k
    public void loadAd() {
        this.f73020o.add(BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new h(null), 3, null));
    }

    @Override // io.odeeo.internal.t1.e.b
    public void onViewable(@NotNull io.odeeo.internal.p1.b trackingData) {
        String trackingEventPayload$odeeoSdk_release;
        AdInfo adInfo;
        Intrinsics.checkNotNullParameter(trackingData, "trackingData");
        io.odeeo.internal.d1.a aVar = this.f73016k.get();
        if (aVar != null) {
            aVar.impressionOccurredEvent();
        }
        ImpressionData impressionDataMapToImpressionData = this.f73025t.mapToImpressionData(trackingData);
        d.b adInfo2 = this.f73011f.getAdInfo();
        if (adInfo2 == null || (adInfo = adInfo2.getAdInfo()) == null || (trackingEventPayload$odeeoSdk_release = adInfo.getTrackingEventPayload$odeeoSdk_release()) == null) {
            trackingEventPayload$odeeoSdk_release = "";
        }
        this.f73023r.sendImpressionEvent(trackingEventPayload$odeeoSdk_release);
        DisplayListener listener = this.f73015j.getListener();
        if (listener == null) {
            return;
        }
        listener.onImpression(impressionDataMapToImpressionData);
    }

    @Override // io.odeeo.internal.l1.k
    public void removeAd() {
        BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new k(null), 3, null);
    }

    @Override // io.odeeo.internal.l1.k
    public void setAdapterInformation(@NotNull io.odeeo.internal.b1.a info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f73011f.setAdapterInformation(info);
    }

    @Override // io.odeeo.internal.l1.k
    public void setCustomTag(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new C0984l(tag, null), 3, null);
    }

    @Override // io.odeeo.internal.l1.k
    public void setListener(@Nullable DisplayListener displayListener) {
        this.f73015j.setListener(displayListener);
    }

    @Override // io.odeeo.internal.l1.k
    public void showAd() {
        BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new n(null), 3, null);
    }

    @Override // io.odeeo.internal.l1.k
    public void triggerMultipleLoadAdCallsDuringHoldError() {
        BuildersKt__Builders_commonKt.launch$default(this.f73014i, null, null, new p(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.odeeo.internal.l1.d.b r6, jc.c<? super kotlin.m> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.odeeo.internal.l1.l.c
            if (r0 == 0) goto L13
            r0 = r7
            io.odeeo.internal.l1.l$c r0 = (io.odeeo.internal.l1.l.c) r0
            int r1 = r0.f73039f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f73039f = r1
            goto L18
        L13:
            io.odeeo.internal.l1.l$c r0 = new io.odeeo.internal.l1.l$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f73037d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f73039f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.f73036c
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            java.lang.Object r1 = r0.f73035b
            io.odeeo.internal.l1.d$b r1 = (io.odeeo.internal.l1.d.b) r1
            java.lang.Object r0 = r0.f73034a
            io.odeeo.internal.l1.l r0 = (io.odeeo.internal.l1.l) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.Mutex r7 = r5.f73013h
            r0.f73034a = r5
            r0.f73035b = r6
            r0.f73036c = r7
            r0.f73039f = r3
            java.lang.Object r0 = r7.lock(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            io.odeeo.internal.l1.d r1 = r0.f73011f     // Catch: java.lang.Throwable -> L79
            boolean r1 = r1.isPayloadValid()     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L7b
            io.odeeo.internal.q1.b r6 = io.odeeo.internal.q1.b.FAILED     // Catch: java.lang.Throwable -> L79
            r0.a(r6)     // Catch: java.lang.Throwable -> L79
            io.odeeo.internal.w1.a r6 = r0.f73017l     // Catch: java.lang.Throwable -> L79
            java.lang.String r1 = "URL is null or empty - cannot load ad"
            r2 = 2
            io.odeeo.internal.w1.a.C1045a.e$default(r6, r1, r4, r2, r4)     // Catch: java.lang.Throwable -> L79
            io.odeeo.sdk.displaybanner.listener.DisplayListenerStore r6 = r0.f73015j     // Catch: java.lang.Throwable -> L79
            io.odeeo.sdk.displaybanner.listener.DisplayListener r6 = r6.getListener()     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L73
            goto Laf
        L73:
            io.odeeo.sdk.displaybanner.listener.LoadFailReason r0 = io.odeeo.sdk.displaybanner.listener.LoadFailReason.NoAvailableAd     // Catch: java.lang.Throwable -> L79
            r6.onLoadFailed(r0)     // Catch: java.lang.Throwable -> L79
            goto Laf
        L79:
            r6 = move-exception
            goto Lb7
        L7b:
            io.odeeo.internal.q1.b r1 = io.odeeo.internal.q1.b.CACHED     // Catch: java.lang.Throwable -> L79
            r0.a(r1)     // Catch: java.lang.Throwable -> L79
            io.odeeo.sdk.advertisement.data.AdInfo r6 = r6.getAdInfo()     // Catch: java.lang.Throwable -> L79
            double r1 = r6.getPricing$odeeoSdk_release()     // Catch: java.lang.Throwable -> L79
            io.odeeo.internal.l1.i r6 = r0.f73021p     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r6.getCustomTag()     // Catch: java.lang.Throwable -> L79
            if (r6 != 0) goto L92
            java.lang.String r6 = ""
        L92:
            io.odeeo.sdk.callbackData.AdData r6 = r0.a(r1, r6)     // Catch: java.lang.Throwable -> L79
            io.odeeo.internal.w1.a r1 = r0.f73017l     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = "Ad loaded successfully for placement: "
            java.lang.String r3 = r0.f73007b     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = kotlin.jvm.internal.Intrinsics.stringPlus(r2, r3)     // Catch: java.lang.Throwable -> L79
            r1.d(r2)     // Catch: java.lang.Throwable -> L79
            io.odeeo.sdk.displaybanner.listener.DisplayListenerStore r0 = r0.f73015j     // Catch: java.lang.Throwable -> L79
            io.odeeo.sdk.displaybanner.listener.DisplayListener r0 = r0.getListener()     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto Lac
            goto Laf
        Lac:
            r0.onLoad(r6)     // Catch: java.lang.Throwable -> L79
        Laf:
            kotlin.m r6 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L79
            r7.unlock(r4)
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        Lb7:
            r7.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.a(io.odeeo.internal.l1.d$b, jc.c):java.lang.Object");
    }

    public final ShowFailReason b(io.odeeo.internal.q1.a aVar) {
        if (aVar.getViewState() == io.odeeo.internal.q1.c.DESTROYED) {
            a.C1045a.e$default(this.f73017l, "showAd() called after destruction - ignoring", (Throwable) null, 2, (Object) null);
            return ShowFailReason.UnknownError;
        }
        if (aVar.getViewState() == io.odeeo.internal.q1.c.NOT_CREATED) {
            a.C1045a.e$default(this.f73017l, "showAd() called before view creation - ignoring", (Throwable) null, 2, (Object) null);
            return ShowFailReason.UnknownError;
        }
        if (aVar.getNetworkState() != io.odeeo.internal.q1.b.CACHED) {
            this.f73017l.w(Intrinsics.stringPlus("showAd() called while no ad cached yet - state: ", aVar));
            return ShowFailReason.AdNotReady;
        }
        if (this.f73011f.isCacheValid()) {
            return null;
        }
        this.f73017l.w("showAd() called but cached banner expired (TTL)");
        a(io.odeeo.internal.q1.b.FAILED);
        return ShowFailReason.AdExpired;
    }

    public /* synthetic */ l(io.odeeo.internal.m1.a aVar, String str, io.odeeo.internal.u1.c cVar, b0 b0Var, io.odeeo.internal.l1.a aVar2, io.odeeo.internal.l1.d dVar, io.odeeo.internal.l1.m mVar, Mutex mutex, kotlinx.coroutines.s sVar, DisplayListenerStore displayListenerStore, io.odeeo.internal.r1.a aVar3, io.odeeo.internal.w1.a aVar4, io.odeeo.internal.x1.f fVar, io.odeeo.internal.n1.a aVar5, io.odeeo.internal.s1.b bVar, io.odeeo.internal.l1.i iVar, io.odeeo.internal.t1.d dVar2, r rVar, io.odeeo.internal.l1.h hVar, io.odeeo.internal.o1.a aVar6, io.odeeo.internal.h1.a aVar7, io.odeeo.internal.e1.d dVar3, io.odeeo.internal.j2.a aVar8, int i10, kotlin.jvm.internal.l lVar) {
        this(aVar, str, cVar, b0Var, aVar2, dVar, mVar, (i10 & 128) != 0 ? MutexKt.Mutex$default(false, 1, null) : mutex, sVar, displayListenerStore, aVar3, aVar4, fVar, aVar5, bVar, (i10 & 32768) != 0 ? new i.a() : iVar, dVar2, rVar, hVar, aVar6, aVar7, dVar3, aVar8);
    }

    public final boolean c() {
        if (!this.f73011f.isCacheValid()) {
            this.f73017l.d("Cached ad expired - updating state to FAILED");
            a(io.odeeo.internal.q1.b.FAILED);
            return false;
        }
        this.f73017l.w("loadAd() called when banner already cached and valid - ignoring");
        DisplayListener listener = this.f73015j.getListener();
        if (listener != null) {
            listener.onLoadFailed(LoadFailReason.AdAlreadyLoaded);
        }
        return true;
    }

    public final void a() {
        io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(this.f73012g);
        ShowFailReason showFailReasonB = b(aVar);
        if (showFailReasonB != null) {
            a(showFailReasonB);
            return;
        }
        AdInfo adInfoA = a(aVar);
        if (adInfoA == null) {
            a(ShowFailReason.UnknownError);
        } else {
            a(adInfoA, aVar);
        }
    }

    public final void b() {
        String trackingEventPayload$odeeoSdk_release;
        AdInfo adInfo;
        AdInfo adInfo2;
        io.odeeo.internal.q1.a aVar = io.odeeo.internal.l1.p.get(this.f73012g);
        if (aVar.getViewState() != io.odeeo.internal.q1.c.VISIBLE) {
            this.f73017l.d(Intrinsics.stringPlus("AdShown event ignored - current viewState: ", aVar));
            return;
        }
        d.b adInfo3 = this.f73011f.getAdInfo();
        List<io.odeeo.internal.z1.a> verifications$odeeoSdk_release = (adInfo3 == null || (adInfo2 = adInfo3.getAdInfo()) == null) ? null : adInfo2.getVerifications$odeeoSdk_release();
        if (verifications$odeeoSdk_release == null) {
            verifications$odeeoSdk_release = kotlin.collections.b0.emptyList();
        }
        io.odeeo.internal.d1.a aVarCreateAndStore = this.f73016k.get();
        if (aVarCreateAndStore == null) {
            aVarCreateAndStore = this.f73016k.createAndStore();
        }
        if (aVarCreateAndStore != null) {
            aVarCreateAndStore.createAdSession(verifications$odeeoSdk_release);
            this.f73008c.registerAdView(aVarCreateAndStore);
            this.f73008c.addFriendlyObstruction(aVarCreateAndStore);
            aVarCreateAndStore.start();
            aVarCreateAndStore.loadedEvent();
        } else {
            a.C1045a.e$default(this.f73017l, "Failed to get or create OM SDK instance for AdShown event", (Throwable) null, 2, (Object) null);
        }
        d.b adInfo4 = this.f73011f.getAdInfo();
        if (adInfo4 == null || (adInfo = adInfo4.getAdInfo()) == null || (trackingEventPayload$odeeoSdk_release = adInfo.getTrackingEventPayload$odeeoSdk_release()) == null) {
            trackingEventPayload$odeeoSdk_release = "";
        }
        this.f73023r.sendInternalAdRenderedEvent(trackingEventPayload$odeeoSdk_release);
        DisplayListener listener = this.f73015j.getListener();
        if (listener != null) {
            listener.onShow();
        }
        this.f73022q.startSession();
    }

    public final AdInfo a(io.odeeo.internal.q1.a aVar) {
        d.b adInfo = this.f73011f.getAdInfo();
        AdInfo adInfo2 = adInfo == null ? null : adInfo.getAdInfo();
        if (adInfo2 == null) {
            this.f73017l.w(Intrinsics.stringPlus("showAd() called but banner not cached - state: ", aVar));
        }
        return adInfo2;
    }

    public final void a(AdInfo adInfo, io.odeeo.internal.q1.a aVar) {
        this.f73012g.updateState(aVar.copy(io.odeeo.internal.q1.b.IDLE, io.odeeo.internal.q1.c.VISIBLE));
        String customTag = this.f73021p.getCustomTag();
        if (customTag == null) {
            customTag = "";
        }
        io.odeeo.internal.p1.b bVar = new io.odeeo.internal.p1.b(adInfo, customTag, this.f73007b);
        io.odeeo.internal.p1.c cVar = new io.odeeo.internal.p1.c(adInfo.getAdm$odeeoSdk_release());
        this.f73016k.createAndStore();
        this.f73008c.showAd(cVar, bVar);
        this.f73022q.prepareTracking(this.f73008c.getView(), this, this.f73014i, bVar);
    }

    public final void a(ShowFailReason showFailReason) {
        DisplayListener listener = this.f73015j.getListener();
        if (listener == null) {
            return;
        }
        listener.onShowFailed(showFailReason);
    }

    public final void a(io.odeeo.internal.u1.c cVar) {
        FlowKt.launchIn(FlowKt.onEach(cVar.getEvents(), new m(null)), this.f73014i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.odeeo.internal.l1.u.b r6, jc.c<? super kotlin.m> r7) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.a(io.odeeo.internal.l1.u$b, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r7, jc.c<? super kotlin.m> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.odeeo.internal.l1.l.f
            if (r0 == 0) goto L13
            r0 = r8
            io.odeeo.internal.l1.l$f r0 = (io.odeeo.internal.l1.l.f) r0
            int r1 = r0.f73056f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f73056f = r1
            goto L18
        L13:
            io.odeeo.internal.l1.l$f r0 = new io.odeeo.internal.l1.l$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f73054d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f73056f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r7 = r0.f73053c
            java.lang.Object r1 = r0.f73052b
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r0 = r0.f73051a
            io.odeeo.internal.l1.l r0 = (io.odeeo.internal.l1.l) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.Mutex r8 = r6.f73013h
            r0.f73051a = r6
            r0.f73052b = r8
            r0.f73053c = r7
            r0.f73056f = r3
            java.lang.Object r0 = r8.lock(r4, r0)
            if (r0 != r1) goto L50
            return r1
        L50:
            r0 = r6
            r1 = r8
        L52:
            io.odeeo.internal.w1.a r8 = r0.f73017l     // Catch: java.lang.Throwable -> L93
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L93
            r2.<init>()     // Catch: java.lang.Throwable -> L93
            java.lang.String r5 = "WebView error "
            r2.append(r5)     // Catch: java.lang.Throwable -> L93
            r2.append(r7)     // Catch: java.lang.Throwable -> L93
            java.lang.String r7 = " - resetting to FAILED state"
            r2.append(r7)     // Catch: java.lang.Throwable -> L93
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L93
            r2 = 2
            io.odeeo.internal.w1.a.C1045a.e$default(r8, r7, r4, r2, r4)     // Catch: java.lang.Throwable -> L93
            io.odeeo.internal.t1.d r7 = r0.f73022q     // Catch: java.lang.Throwable -> L93
            r7.stopTracking()     // Catch: java.lang.Throwable -> L93
            io.odeeo.internal.l1.m r7 = r0.f73012g     // Catch: java.lang.Throwable -> L93
            io.odeeo.internal.q1.a r7 = io.odeeo.internal.l1.p.get(r7)     // Catch: java.lang.Throwable -> L93
            io.odeeo.internal.q1.c r7 = r7.getViewState()     // Catch: java.lang.Throwable -> L93
            io.odeeo.internal.q1.c r8 = io.odeeo.internal.q1.c.DESTROYED     // Catch: java.lang.Throwable -> L93
            if (r7 == r8) goto L95
            io.odeeo.internal.q1.b r7 = io.odeeo.internal.q1.b.FAILED     // Catch: java.lang.Throwable -> L93
            r0.a(r7)     // Catch: java.lang.Throwable -> L93
            io.odeeo.sdk.displaybanner.listener.DisplayListenerStore r7 = r0.f73015j     // Catch: java.lang.Throwable -> L93
            io.odeeo.sdk.displaybanner.listener.DisplayListener r7 = r7.getListener()     // Catch: java.lang.Throwable -> L93
            if (r7 != 0) goto L8f
            goto L95
        L8f:
            io.odeeo.sdk.displaybanner.listener.DisplayListener.DefaultImpls.onShowFailed$default(r7, r4, r3, r4)     // Catch: java.lang.Throwable -> L93
            goto L95
        L93:
            r7 = move-exception
            goto L9d
        L95:
            kotlin.m r7 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L93
            r1.unlock(r4)
            kotlin.m r7 = kotlin.m.f77947a
            return r7
        L9d:
            r1.unlock(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.l1.l.a(int, jc.c):java.lang.Object");
    }

    public final void a(io.odeeo.internal.q1.b bVar) {
        this.f73012g.updateState(io.odeeo.internal.q1.a.copy$default(io.odeeo.internal.l1.p.get(this.f73012g), bVar, null, 2, null));
    }

    public final AdData a(double d10, String str) {
        return new AdData(AdUnit.PlacementType.DisplayBannerAd, this.f73027v.getSessionID$odeeoSdk_release(), this.f73007b, this.f73028w.getCountry$odeeoSdk_release(), d10, io.odeeo.internal.h1.j.f72437a.m8191getPlacementConfig00XPtyU(PlacementId.m8222constructorimpl(this.f73007b)).getTransactionId(), str);
    }
}
