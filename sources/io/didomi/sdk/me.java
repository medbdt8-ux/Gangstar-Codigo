package io.didomi.sdk;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.vungle.ads.internal.protos.Sdk;
import io.didomi.sdk.config.app.SyncConfiguration;
import io.didomi.sdk.consent.model.ConsentChoices;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.events.SyncDoneEvent;
import io.didomi.sdk.events.SyncReadyEvent;
import io.didomi.sdk.qe;
import io.didomi.sdk.te;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f66585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final b1 f66586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final r1 f66587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final ja f66588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final qe f66589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final rk f66590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final wk f66591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final il f66592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final g1 f66593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final d7 f66594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.b f66595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f66596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private Job f66597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66598n;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66599a;

        static {
            int[] iArr = new int[qe.a.values().length];
            try {
                iArr[qe.a.f67391c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qe.a.f67392d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qe.a.f67393e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[qe.a.f67394f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[qe.a.f67395g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[qe.a.f67396h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f66599a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.SyncManager$blockingSync$1", f = "SyncManager.kt", i = {}, l = {112, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66600a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.l f66602c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(oc.l lVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f66602c = lVar;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return me.this.new b(this.f66602c, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
        
            if (r6.c(r5) != r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r5.f66600a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r6)
                goto L63
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L54
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L25:
                kotlin.ResultKt.throwOnFailure(r6)
                io.didomi.sdk.me r6 = io.didomi.sdk.me.this
                kotlinx.coroutines.Job r6 = io.didomi.sdk.me.e(r6)
                if (r6 == 0) goto L34
                r1 = 0
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r6, r1, r4, r1)
            L34:
                io.didomi.sdk.me r6 = io.didomi.sdk.me.this
                io.didomi.sdk.b1 r6 = io.didomi.sdk.me.c(r6)
                r5.f66600a = r4
                java.lang.Object r6 = r6.c(r5)
                if (r6 != r0) goto L43
                goto L62
            L43:
                io.didomi.sdk.me r6 = io.didomi.sdk.me.this
                io.didomi.sdk.oe r1 = io.didomi.sdk.me.f(r6)
                oc.l r4 = r5.f66602c
                r5.f66600a = r3
                java.lang.Object r6 = r6.a(r1, r4, r5)
                if (r6 != r0) goto L54
                goto L62
            L54:
                io.didomi.sdk.me r6 = io.didomi.sdk.me.this
                io.didomi.sdk.b1 r6 = io.didomi.sdk.me.c(r6)
                r5.f66600a = r2
                java.lang.Object r6 = r6.c(r5)
                if (r6 != r0) goto L63
            L62:
                return r0
            L63:
                kotlin.m r6 = kotlin.m.f77947a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.me.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.SyncManager", f = "SyncManager.kt", i = {0, 0, 0}, l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE}, m = "doSync", n = {"this", DynamicLink.Builder.KEY_DYNAMIC_LINK_PARAMETERS, "callback"}, s = {"L$0", "L$1", "L$2"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f66603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f66604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f66605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f66606d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f66608f;

        c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f66606d = obj;
            this.f66608f |= Integer.MIN_VALUE;
            return me.this.a((oe) null, (oc.l) null, this);
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f66609a = new d();

        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            Log.d$default("Sync not enabled or not required. `sync.acknowledged` API event will not be triggered.", null, 2, null);
            return Boolean.FALSE;
        }
    }

    static final class e extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f66610a = new e();

        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            Log.d$default("New sync user. `sync.acknowledged` API event will not be triggered.", null, 2, null);
            return Boolean.FALSE;
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f66611a = new f();

        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            Log.d$default("User status already up-to-date. `sync.acknowledged` API event will not be triggered.", null, 2, null);
            return Boolean.FALSE;
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f66612a = new g();

        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            Log.d$default("Remote user status was expired. `sync.acknowledged` API event will not be triggered.", null, 2, null);
            return Boolean.FALSE;
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(me.this.f66595k.i());
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.SyncManager$nonBlockingSync$1", f = "SyncManager.kt", i = {}, l = {129, 130}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66614a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.l f66616c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(oc.l lVar, jc.c<? super i> cVar) {
            super(2, cVar);
            this.f66616c = lVar;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return me.this.new i(this.f66616c, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r5.a(r1, r3, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r4.f66614a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                io.didomi.sdk.me r5 = io.didomi.sdk.me.this
                io.didomi.sdk.b1 r5 = io.didomi.sdk.me.c(r5)
                r4.f66614a = r3
                java.lang.Object r5 = r5.c(r4)
                if (r5 != r0) goto L30
                goto L40
            L30:
                io.didomi.sdk.me r5 = io.didomi.sdk.me.this
                io.didomi.sdk.oe r1 = io.didomi.sdk.me.f(r5)
                oc.l r3 = r4.f66616c
                r4.f66614a = r2
                java.lang.Object r5 = r5.a(r1, r3, r4)
                if (r5 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.m r5 = kotlin.m.f77947a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.me.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SyncConfiguration invoke() {
            return me.this.f66585a.b().h();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.SyncManager$updateConsent$1", f = "SyncManager.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66618a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oe f66620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ oc.l f66621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ te.b f66622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ SyncReadyEvent f66623f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(oe oeVar, oc.l lVar, te.b bVar, SyncReadyEvent syncReadyEvent, jc.c<? super k> cVar) {
            super(2, cVar);
            this.f66620c = oeVar;
            this.f66621d = lVar;
            this.f66622e = bVar;
            this.f66623f = syncReadyEvent;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return me.this.new k(this.f66620c, this.f66621d, this.f66622e, this.f66623f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f66618a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                b1 b1Var = me.this.f66586b;
                this.f66618a = 1;
                if (b1Var.c(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            me meVar = me.this;
            oe oeVar = this.f66620c;
            te.a aVarA = meVar.a(oeVar.a((1769471 & 1) != 0 ? oeVar.f67062a : null, (1769471 & 2) != 0 ? oeVar.f67063b : null, (1769471 & 4) != 0 ? oeVar.f67064c : null, (1769471 & 8) != 0 ? oeVar.f67065d : null, (1769471 & 16) != 0 ? oeVar.f67066e : null, (1769471 & 32) != 0 ? oeVar.f67067f : null, (1769471 & 64) != 0 ? oeVar.f67068g : null, (1769471 & 128) != 0 ? oeVar.f67069h : null, (1769471 & 256) != 0 ? oeVar.f67070i : null, (1769471 & 512) != 0 ? oeVar.f67071j : null, (1769471 & 1024) != 0 ? oeVar.f67072k : null, (1769471 & 2048) != 0 ? oeVar.f67073l : null, (1769471 & 4096) != 0 ? oeVar.f67074m : null, (1769471 & 8192) != 0 ? oeVar.f67075n : null, (1769471 & 16384) != 0 ? oeVar.f67076o : null, (1769471 & 32768) != 0 ? oeVar.f67077p : null, (1769471 & 65536) != 0 ? oeVar.f67078q : meVar.f66587c.g(), (1769471 & 131072) != 0 ? oeVar.f67079r : null, (1769471 & 262144) != 0 ? oeVar.f67080s : me.this.f66587c.d(), (1769471 & 524288) != 0 ? oeVar.f67081t : null, (1769471 & 1048576) != 0 ? oeVar.f67082u : null));
            oc.l lVar = this.f66621d;
            if (lVar != null) {
                lVar.invoke(new te(aVarA, this.f66622e));
            }
            me.this.b(this.f66623f);
            return kotlin.m.f77947a;
        }
    }

    public me(@NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull r1 dcsRepository, @NotNull ja organizationUserRepository, @NotNull qe syncRepository, @NotNull rk tokenRepository, @NotNull wk userAgentRepository, @NotNull il userRepository, @NotNull g1 contextHelper, @NotNull d7 eventsRepository, @NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(syncRepository, "syncRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f66585a = configurationRepository;
        this.f66586b = consentRepository;
        this.f66587c = dcsRepository;
        this.f66588d = organizationUserRepository;
        this.f66589e = syncRepository;
        this.f66590f = tokenRepository;
        this.f66591g = userAgentRepository;
        this.f66592h = userRepository;
        this.f66593i = contextHelper;
        this.f66594j = eventsRepository;
        this.f66595k = apiEventsRepository;
        this.f66596l = coroutineDispatcher;
        this.f66598n = kotlin.g.lazy(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final oe b() {
        ConsentToken consentTokenA = this.f66590f.a();
        return new oe(consentTokenA.getCreated(), consentTokenA.getUpdated(), consentTokenA.getLastSyncDate(), Intrinsics.areEqual(this.f66588d.d(), Boolean.FALSE) ? Boolean.TRUE : null, this.f66591g.a(), this.f66592h.b(), this.f66593i.f(), this.f66593i.d(), this.f66588d.f(), this.f66588d.e(), this.f66585a.a(), this.f66593i.b(), new ConsentChoices(f1.o(consentTokenA), f1.g(consentTokenA)), new ConsentChoices(f1.k(consentTokenA), f1.c(consentTokenA)), new ConsentChoices(f1.q(consentTokenA), f1.i(consentTokenA)), new ConsentChoices(f1.m(consentTokenA), f1.e(consentTokenA)), this.f66587c.g(), this.f66588d.c(), this.f66587c.d(), this.f66586b.a(), this.f66586b.c());
    }

    private final SyncConfiguration a() {
        return (SyncConfiguration) this.f66598n.getValue();
    }

    public static /* synthetic */ void a(me meVar, oc.l lVar, int i10, Object obj) throws InterruptedException {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        meVar.a(lVar);
    }

    public final void a(@Nullable oc.l lVar) throws InterruptedException {
        BuildersKt.runBlocking(this.f66596l, new b(lVar, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @androidx.annotation.VisibleForTesting
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull io.didomi.sdk.oe r7, @org.jetbrains.annotations.Nullable oc.l r8, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.me.a(io.didomi.sdk.oe, oc.l, jc.c):java.lang.Object");
    }

    public static /* synthetic */ void b(me meVar, oc.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        meVar.b(lVar);
    }

    public final void b(@Nullable oc.l lVar) {
        Job job = this.f66597m;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f66597m = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f66596l), null, null, new i(lVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(SyncReadyEvent syncReadyEvent) {
        qk.f67414a.a("Syncing done");
        a(syncReadyEvent.getOrganizationUserId());
        a(syncReadyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final te.a a(oe oeVar) {
        if (oeVar.h() != null && oeVar.g()) {
            String strI = oeVar.i();
            if (strI != null && !kotlin.text.j.isBlank(strI)) {
                return this.f66587c.a(oeVar.i(), zk.a(oeVar.h()));
            }
            Log.w$default("DCS value is empty, aborting DCS signature request.", null, 2, null);
            return te.a.f67864b;
        }
        return te.a.f67867e;
    }

    private final void a(oe oeVar, SyncReadyEvent syncReadyEvent, oc.l lVar) {
        te.a aVarA = a(oeVar);
        if (lVar != null) {
            lVar.invoke(new te(aVarA, te.b.f67874d));
        }
        b(syncReadyEvent);
    }

    private final void a(String str) {
        this.f66594j.c(new SyncDoneEvent(str));
    }

    private final void a(SyncReadyEvent syncReadyEvent) {
        this.f66594j.c(syncReadyEvent);
    }

    private final void a(oe oeVar, SyncReadyEvent syncReadyEvent, te.b bVar, oc.l lVar) {
        if (bVar != te.b.f67878h) {
            this.f66590f.j();
            b1.a(this.f66586b, (String) null, false, 3, (Object) null);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f66596l), null, null, new k(oeVar, lVar, bVar, syncReadyEvent, null), 3, null);
    }
}
