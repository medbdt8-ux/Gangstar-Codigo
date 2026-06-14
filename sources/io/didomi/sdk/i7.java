package io.didomi.sdk;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f66067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final gc.a f66068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final wa f66069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f66070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66076j;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<e7> invoke() {
            if (!i7.this.f66067a.b().c().b().a().c()) {
                return kotlin.collections.b0.emptyList();
            }
            List listListOf = kotlin.collections.b0.listOf((Object[]) new kotlin.f[]{i7.this.f66071e, i7.this.f66072f, i7.this.f66073g, i7.this.f66074h});
            ArrayList arrayList = new ArrayList();
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                Object value = ((kotlin.f) it.next()).getValue();
                if (!((e7) value).isEnabled()) {
                    value = null;
                }
                e7 e7Var = (e7) value;
                if (e7Var != null) {
                    arrayList.add(e7Var);
                }
            }
            return arrayList;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.google.gcm.GcmRepository$updateGcmConsent$1", f = "GcmRepository.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66078a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.didomi.sdk.models.b f66080c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(io.didomi.sdk.models.b bVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f66080c = bVar;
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
            return i7.this.new b(this.f66080c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f66078a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                wa waVar = i7.this.f66069c;
                io.didomi.sdk.models.b bVar = this.f66080c;
                this.f66078a = 1;
                obj = waVar.a(bVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ua uaVar = (ua) obj;
            Iterator it = i7.this.a().iterator();
            while (it.hasNext()) {
                ((e7) it.next()).a(uaVar == null ? new ua(false, false, false, false, 15, null) : uaVar, false);
            }
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ll invoke() {
            return (ll) i7.this.f66068b.get();
        }
    }

    public i7(@NotNull n0 configurationRepository, @NotNull gc.a userStatusRepositoryProvider, @NotNull wa privacySignalsRepository, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull kotlin.f airbridge, @NotNull kotlin.f appsFlyer, @NotNull kotlin.f branch, @NotNull kotlin.f firebase) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(userStatusRepositoryProvider, "userStatusRepositoryProvider");
        Intrinsics.checkNotNullParameter(privacySignalsRepository, "privacySignalsRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(airbridge, "airbridge");
        Intrinsics.checkNotNullParameter(appsFlyer, "appsFlyer");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(firebase, "firebase");
        this.f66067a = configurationRepository;
        this.f66068b = userStatusRepositoryProvider;
        this.f66069c = privacySignalsRepository;
        this.f66070d = coroutineDispatcher;
        this.f66071e = airbridge;
        this.f66072f = appsFlyer;
        this.f66073g = branch;
        this.f66074h = firebase;
        this.f66075i = kotlin.g.lazy(new a());
        this.f66076j = kotlin.g.lazy(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<e7> a() {
        return (List) this.f66075i.getValue();
    }

    private final ll b() {
        return (ll) this.f66076j.getValue();
    }

    public final void c() {
        ua uaVarB = this.f66067a.b().c().b().a().b();
        Iterator<T> it = a().iterator();
        while (it.hasNext()) {
            ((e7) it.next()).a(uaVarB, true);
        }
    }

    public final void d() {
        if (a().isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f66070d), null, null, new b(o1.c(b().d()), null), 3, null);
    }

    public final void a(boolean z10) {
        Iterator<T> it = a().iterator();
        while (it.hasNext()) {
            ((e7) it.next()).a(z10);
        }
    }
}
