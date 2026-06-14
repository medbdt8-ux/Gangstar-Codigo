package io.didomi.sdk;

import android.content.SharedPreferences;
import io.didomi.sdk.consent.model.ConsentStatus;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.events.ConsentChangedEvent;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a f65296q = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.b f65297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final n0 f65298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final r1 f65299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final d7 f65300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final m7 f65301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final p7 f65302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final h8 f65303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final dc f65304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final rk f65305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final ll f65306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final wl f65307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final h9 f65308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f65309m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f65310n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private Job f65311o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65312p;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.ConsentRepository$onConsentTokenReset$1", f = "ConsentRepository.kt", i = {}, l = {100, 101}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65313a;

        b(jc.c<? super b> cVar) {
            super(2, cVar);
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
            return b1.this.new b(cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.b(r4) == r0) goto L15;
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
                int r1 = r4.f65313a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                io.didomi.sdk.b1 r5 = io.didomi.sdk.b1.this
                r4.f65313a = r3
                java.lang.Object r5 = io.didomi.sdk.b1.a(r5, r4)
                if (r5 != r0) goto L2c
                goto L36
            L2c:
                io.didomi.sdk.b1 r5 = io.didomi.sdk.b1.this
                r4.f65313a = r2
                java.lang.Object r5 = io.didomi.sdk.b1.b(r5, r4)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.m r5 = kotlin.m.f77947a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.b1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.ConsentRepository$setUserConsentStatus$1", f = "ConsentRepository.kt", i = {}, l = {240, 241}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65315a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.a f65317c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(oc.a aVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f65317c = aVar;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return b1.this.new c(this.f65317c, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.b(r4) == r0) goto L15;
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
                int r1 = r4.f65315a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L37
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                io.didomi.sdk.b1 r5 = io.didomi.sdk.b1.this
                r4.f65315a = r3
                java.lang.Object r5 = io.didomi.sdk.b1.a(r5, r4)
                if (r5 != r0) goto L2c
                goto L36
            L2c:
                io.didomi.sdk.b1 r5 = io.didomi.sdk.b1.this
                r4.f65315a = r2
                java.lang.Object r5 = io.didomi.sdk.b1.b(r5, r4)
                if (r5 != r0) goto L37
            L36:
                return r0
            L37:
                oc.a r5 = r4.f65317c
                if (r5 == 0) goto L3e
                r5.invoke()
            L3e:
                kotlin.m r5 = kotlin.m.f77947a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.b1.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set<String> f65319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Set<String> f65320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set<String> f65321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Set<String> f65322e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Set<String> f65323f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Set<String> f65324g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Set<String> f65325h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Set<String> f65326i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f65327j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f65328k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Set<String> set5, Set<String> set6, Set<String> set7, Set<String> set8, boolean z10, String str) {
            super(0);
            this.f65319b = set;
            this.f65320c = set2;
            this.f65321d = set3;
            this.f65322e = set4;
            this.f65323f = set5;
            this.f65324g = set6;
            this.f65325h = set7;
            this.f65326i = set8;
            this.f65327j = z10;
            this.f65328k = str;
        }

        public final void a() {
            b1.this.a(this.f65319b, this.f65320c, this.f65321d, this.f65322e, this.f65323f, this.f65324g, this.f65325h, this.f65326i, this.f65327j, this.f65328k);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            if (o.d(b1.this.f65298b.b())) {
                return Integer.valueOf(b1.this.f65303g.getVersion());
            }
            return null;
        }
    }

    public b1(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull r1 dcsRepository, @NotNull d7 eventsRepository, @NotNull m7 googleManager, @NotNull p7 gppRepository, @NotNull h8 iabStorageRepository, @NotNull dc purposeStatusRepository, @NotNull rk tokenRepository, @NotNull ll userStatusRepository, @NotNull wl vendorRepository, @NotNull h9 languagesHelper, @NotNull SharedPreferences sharedPreferences, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(googleManager, "googleManager");
        Intrinsics.checkNotNullParameter(gppRepository, "gppRepository");
        Intrinsics.checkNotNullParameter(iabStorageRepository, "iabStorageRepository");
        Intrinsics.checkNotNullParameter(purposeStatusRepository, "purposeStatusRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userStatusRepository, "userStatusRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f65297a = apiEventsRepository;
        this.f65298b = configurationRepository;
        this.f65299c = dcsRepository;
        this.f65300d = eventsRepository;
        this.f65301e = googleManager;
        this.f65302f = gppRepository;
        this.f65303g = iabStorageRepository;
        this.f65304h = purposeStatusRepository;
        this.f65305i = tokenRepository;
        this.f65306j = userStatusRepository;
        this.f65307k = vendorRepository;
        this.f65308l = languagesHelper;
        this.f65309m = sharedPreferences;
        this.f65310n = coroutineDispatcher;
        this.f65312p = kotlin.g.lazy(new e());
        h();
    }

    private final void j() {
        a(this, (String) null, true, 1, (Object) null);
        this.f65311o = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f65310n), null, null, new b(null), 3, null);
    }

    @Nullable
    public final Integer c() {
        return (Integer) this.f65312p.getValue();
    }

    public final boolean d() {
        return f1.u(b());
    }

    public final boolean e() {
        return (!o0.d(this.f65298b) || wl.a(this.f65307k, false, 1, null).isEmpty() || a(this.f65307k.l(), this.f65307k.r())) ? false : true;
    }

    public final boolean f() {
        return (!o0.d(this.f65298b) || this.f65307k.u().isEmpty() || b(this.f65307k.n(), this.f65307k.u())) ? false : true;
    }

    public final boolean g() {
        return e() || f();
    }

    public final void h() {
        boolean zE = this.f65305i.e();
        if (!zE) {
            j();
        }
        a(zE);
    }

    public final boolean i() {
        return d2.f65521a.a(b().getUpdated()) >= this.f65298b.b().e().c();
    }

    public final void k() {
        this.f65305i.f();
        j();
    }

    public final void l() {
        if (d()) {
            return;
        }
        a(this, a(b()), (String) null, 2, (Object) null);
    }

    public final boolean m() {
        if (this.f65298b.h() == Regulation.NONE || !g()) {
            return false;
        }
        return i() || !d();
    }

    @Nullable
    public final Object c(@NotNull jc.c<? super kotlin.m> cVar) {
        Job job = this.f65311o;
        if (job == null) {
            return kotlin.m.f77947a;
        }
        Object objJoin = job.join(cVar);
        return objJoin == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objJoin : kotlin.m.f77947a;
    }

    @Nullable
    public final String a() {
        return this.f65303g.a(this.f65309m);
    }

    @NotNull
    public final ConsentToken b() {
        return this.f65305i.a();
    }

    static /* synthetic */ void a(b1 b1Var, ConsentToken consentToken, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        b1Var.a(consentToken, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(jc.c<? super kotlin.m> cVar) {
        if (this.f65298b.d() == null) {
            return kotlin.m.f77947a;
        }
        Object objA = this.f65302f.a(o1.b(this.f65306j.d()), cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    private final void c(Set<String> set, Set<String> set2) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        if (set != null) {
            for (String str : set) {
                if (this.f65304h.e(str)) {
                    hashSet.add(str);
                }
            }
        }
        if (set2 != null) {
            for (String str2 : set2) {
                if (this.f65304h.e(str2)) {
                    hashSet2.add(str2);
                }
            }
        }
        hashSet3.addAll(hashSet);
        hashSet3.addAll(hashSet2);
        Iterator it = hashSet3.iterator();
        while (it.hasNext()) {
            Log.e$default("Cannot set consent status for essential purpose " + ((String) it.next()), null, 2, null);
        }
    }

    private final void a(ConsentToken consentToken, String str) {
        try {
            this.f65303g.a(this.f65309m, new r0(consentToken, str, this.f65298b.b(), this.f65298b.e(), this.f65307k.d(), this.f65307k.A(), wl.a(this.f65307k, false, 1, null), this.f65308l.e()));
        } catch (Exception e10) {
            Log.e("Unable to store TCF consent information to device", e10);
        }
    }

    private final boolean b(Set<InternalPurpose> set, Set<InternalVendor> set2) {
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (this.f65304h.c(((InternalPurpose) it.next()).getId()) == ConsentStatus.UNKNOWN) {
                    return false;
                }
            }
        }
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return true;
        }
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            if (f1.b(b(), (InternalVendor) it2.next()) == ConsentStatus.UNKNOWN) {
                return false;
            }
        }
        return true;
    }

    private final void a(boolean z10) {
        if (!o0.l(this.f65298b) || this.f65309m.getBoolean("Didomi_IAB_Timestamp_granularity_days", false)) {
            return;
        }
        if (z10) {
            a(this, b(), (String) null, 2, (Object) null);
        }
        SharedPreferences.Editor editorEdit = this.f65309m.edit();
        editorEdit.putBoolean("Didomi_IAB_Timestamp_granularity_days", true);
        editorEdit.apply();
    }

    public static /* synthetic */ void a(b1 b1Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        b1Var.a(str, z10);
    }

    public final void a(@Nullable String str, boolean z10) {
        this.f65305i.i();
        a(b(), str);
        this.f65301e.a(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(jc.c<? super kotlin.m> cVar) {
        Object objA = this.f65299c.a(cVar);
        return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : kotlin.m.f77947a;
    }

    public final boolean a(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        ConsentStatus consentStatusC = f1.c(b(), vendorId);
        ConsentStatus consentStatus = ConsentStatus.UNKNOWN;
        return consentStatusC == consentStatus && f1.d(b(), vendorId) == consentStatus;
    }

    public final boolean a(@Nullable Set<InternalPurpose> set, @Nullable Set<InternalPurpose> set2, @Nullable Set<InternalPurpose> set3, @Nullable Set<InternalPurpose> set4, @Nullable Set<InternalVendor> set5, @Nullable Set<InternalVendor> set6, @Nullable Set<InternalVendor> set7, @Nullable Set<InternalVendor> set8, @Nullable String str, @Nullable oc.a aVar) {
        Set<InternalPurpose> setA = a(set);
        Set<InternalPurpose> setA2 = a(set2);
        Set<InternalPurpose> setA3 = a(set3);
        Set<InternalPurpose> setA4 = a(set4);
        Set<InternalVendor> setS = this.f65307k.s();
        Set setPlus = kotlin.collections.s0.plus((Set) (set5 == null ? kotlin.collections.s0.emptySet() : set5), (Iterable) setS);
        Set setMinus = kotlin.collections.s0.minus((Set) (set6 == null ? kotlin.collections.s0.emptySet() : set6), (Iterable) setS);
        Set<InternalVendor> setV = this.f65307k.v();
        boolean zA = f1.a(b(), setA, setA2, setA3, setA4, setPlus, setMinus, kotlin.collections.s0.plus((Set) (set7 == null ? kotlin.collections.s0.emptySet() : set7), (Iterable) setV), kotlin.collections.s0.minus((Set) (set8 == null ? kotlin.collections.s0.emptySet() : set8), (Iterable) setV));
        if (zA) {
            this.f65305i.k();
            a(this, str, false, 2, (Object) null);
            this.f65311o = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f65310n), null, null, new c(aVar, null), 3, null);
        }
        return zA;
    }

    public final synchronized boolean a(@Nullable Set<InternalPurpose> set, @Nullable Set<InternalPurpose> set2, @Nullable Set<InternalPurpose> set3, @Nullable Set<InternalPurpose> set4, @Nullable Set<InternalVendor> set5, @Nullable Set<InternalVendor> set6, @Nullable Set<InternalVendor> set7, @Nullable Set<InternalVendor> set8, @Nullable String str, boolean z10, @Nullable String str2) {
        return a(set, set2, set3, set4, set5, set6, set7, set8, str, new d(f1.o(b()), f1.g(b()), f1.k(b()), f1.c(b()), f1.q(b()), f1.i(b()), f1.m(b()), f1.e(b()), z10, str2));
    }

    public final void a(@NotNull Set<String> previouslyEnabledPurposeIds, @NotNull Set<String> previouslyDisabledPurposeIds, @NotNull Set<String> previouslyEnabledLegitimatePurposeIds, @NotNull Set<String> previouslyDisabledLegitimatePurposeIds, @NotNull Set<String> previouslyEnabledVendorIds, @NotNull Set<String> previouslyDisabledVendorIds, @NotNull Set<String> previouslyEnabledLegIntVendorIds, @NotNull Set<String> previouslyDisabledLegIntVendorIds, boolean z10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(previouslyEnabledPurposeIds, "previouslyEnabledPurposeIds");
        Intrinsics.checkNotNullParameter(previouslyDisabledPurposeIds, "previouslyDisabledPurposeIds");
        Intrinsics.checkNotNullParameter(previouslyEnabledLegitimatePurposeIds, "previouslyEnabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(previouslyDisabledLegitimatePurposeIds, "previouslyDisabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(previouslyEnabledVendorIds, "previouslyEnabledVendorIds");
        Intrinsics.checkNotNullParameter(previouslyDisabledVendorIds, "previouslyDisabledVendorIds");
        Intrinsics.checkNotNullParameter(previouslyEnabledLegIntVendorIds, "previouslyEnabledLegIntVendorIds");
        Intrinsics.checkNotNullParameter(previouslyDisabledLegIntVendorIds, "previouslyDisabledLegIntVendorIds");
        this.f65300d.c(new ConsentChangedEvent());
        this.f65300d.a(this.f65306j.d());
        Set<InternalPurpose> setA = a(f1.p(b()));
        Set<InternalPurpose> setA2 = a(f1.h(b()));
        Set<InternalPurpose> setA3 = a(f1.l(b()));
        Set<InternalPurpose> setA4 = a(f1.d(b()));
        if (!z10 || str == null) {
            return;
        }
        this.f65297a.a(x8.a((Collection<InternalPurpose>) setA), x8.a((Collection<InternalPurpose>) setA2), x8.a((Collection<InternalPurpose>) setA3), x8.a((Collection<InternalPurpose>) setA4), f1.q(b()), f1.i(b()), f1.m(b()), f1.e(b()), previouslyEnabledPurposeIds, previouslyDisabledPurposeIds, previouslyEnabledLegitimatePurposeIds, previouslyDisabledLegitimatePurposeIds, previouslyEnabledVendorIds, previouslyDisabledVendorIds, previouslyEnabledLegIntVendorIds, previouslyDisabledLegIntVendorIds, str);
    }

    public final boolean a(@NotNull kl parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        c(parameters.e(), parameters.a());
        wl wlVar = this.f65307k;
        Set<String> setE = parameters.e();
        if (setE == null) {
            setE = kotlin.collections.s0.emptySet();
        }
        Set<InternalPurpose> setA = wlVar.a(setE);
        wl wlVar2 = this.f65307k;
        Set<String> setA2 = parameters.a();
        if (setA2 == null) {
            setA2 = kotlin.collections.s0.emptySet();
        }
        Set<InternalPurpose> setA3 = wlVar2.a(setA2);
        wl wlVar3 = this.f65307k;
        Set<String> setG = parameters.g();
        if (setG == null) {
            setG = kotlin.collections.s0.emptySet();
        }
        Set<InternalPurpose> setA4 = wlVar3.a(setG);
        wl wlVar4 = this.f65307k;
        Set<String> setC = parameters.c();
        if (setC == null) {
            setC = kotlin.collections.s0.emptySet();
        }
        Set<InternalPurpose> setA5 = wlVar4.a(setC);
        wl wlVar5 = this.f65307k;
        Set<String> setF = parameters.f();
        if (setF == null) {
            setF = kotlin.collections.s0.emptySet();
        }
        Set<InternalVendor> setB = wlVar5.b(setF);
        wl wlVar6 = this.f65307k;
        Set<String> setB2 = parameters.b();
        if (setB2 == null) {
            setB2 = kotlin.collections.s0.emptySet();
        }
        Set<InternalVendor> setB3 = wlVar6.b(setB2);
        wl wlVar7 = this.f65307k;
        Set<String> setH = parameters.h();
        if (setH == null) {
            setH = kotlin.collections.s0.emptySet();
        }
        Set<InternalVendor> setB4 = wlVar7.b(setH);
        wl wlVar8 = this.f65307k;
        Set<String> setD = parameters.d();
        if (setD == null) {
            setD = kotlin.collections.s0.emptySet();
        }
        return a(setA, setA3, setA4, setA5, setB, setB3, setB4, wlVar8.b(setD), parameters.k(), parameters.j(), parameters.i());
    }

    public final boolean a(boolean z10, boolean z11, boolean z12, boolean z13, @Nullable String str) {
        Set<InternalPurpose> setEmptySet;
        Set<InternalPurpose> setL;
        Set<InternalPurpose> setEmptySet2;
        Set<InternalPurpose> setN;
        Set<InternalVendor> setEmptySet3;
        Set<InternalVendor> setR;
        Set<InternalVendor> setEmptySet4;
        Set<InternalVendor> setU;
        if (z10) {
            setEmptySet = this.f65307k.l();
            setL = kotlin.collections.s0.emptySet();
        } else {
            setEmptySet = kotlin.collections.s0.emptySet();
            setL = this.f65307k.l();
        }
        Set<InternalPurpose> set = setL;
        Set<InternalPurpose> set2 = setEmptySet;
        if (z11) {
            setEmptySet2 = this.f65307k.n();
            setN = kotlin.collections.s0.emptySet();
        } else {
            setEmptySet2 = kotlin.collections.s0.emptySet();
            setN = this.f65307k.n();
        }
        Set<InternalPurpose> set3 = setN;
        Set<InternalPurpose> set4 = setEmptySet2;
        if (z12) {
            setEmptySet3 = this.f65307k.r();
            setR = kotlin.collections.s0.emptySet();
        } else {
            setEmptySet3 = kotlin.collections.s0.emptySet();
            setR = this.f65307k.r();
        }
        Set<InternalVendor> set5 = setR;
        Set<InternalVendor> set6 = setEmptySet3;
        if (z13) {
            setEmptySet4 = this.f65307k.u();
            setU = kotlin.collections.s0.emptySet();
        } else {
            setEmptySet4 = kotlin.collections.s0.emptySet();
            setU = this.f65307k.u();
        }
        return a(set2, set, set4, set3, set6, set5, setEmptySet4, setU, null, true, str);
    }

    private final ConsentToken a(ConsentToken consentToken) {
        Set<InternalPurpose> setN = this.f65307k.n();
        Set<InternalVendor> setU = this.f65307k.u();
        Set setSubtract = kotlin.collections.b0.subtract(setN, f1.d(consentToken));
        Set setSubtract2 = kotlin.collections.b0.subtract(setU, f1.f(consentToken));
        ConsentToken consentTokenA = f1.a(consentToken);
        f1.a(consentTokenA, f1.p(consentToken), f1.h(consentToken), setSubtract, f1.d(consentToken), f1.r(consentToken), f1.j(consentToken), setSubtract2, f1.f(consentToken));
        return consentTokenA;
    }

    @NotNull
    public final Set<InternalPurpose> a(@Nullable Collection<InternalPurpose> collection) {
        if (collection != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                if (!this.f65304h.e(((InternalPurpose) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            Set<InternalPurpose> set = kotlin.collections.b0.toSet(arrayList);
            if (set != null) {
                return set;
            }
        }
        return kotlin.collections.s0.emptySet();
    }

    public final boolean a(@NotNull Set<InternalPurpose> purposes, @NotNull Set<InternalVendor> vendors) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        if (!(purposes instanceof Collection) || !purposes.isEmpty()) {
            Iterator<T> it = purposes.iterator();
            while (it.hasNext()) {
                if (this.f65304h.a(((InternalPurpose) it.next()).getId()) == ConsentStatus.UNKNOWN) {
                    return false;
                }
            }
        }
        if ((vendors instanceof Collection) && vendors.isEmpty()) {
            return true;
        }
        Iterator<T> it2 = vendors.iterator();
        while (it2.hasNext()) {
            if (f1.a(b(), (InternalVendor) it2.next()) == ConsentStatus.UNKNOWN) {
                return false;
            }
        }
        return true;
    }
}
