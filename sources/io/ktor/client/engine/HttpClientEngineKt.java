package io.ktor.client.engine;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.HttpClientEngineKt;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.UnsafeHeaderException;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import la.u;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientEngineKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CoroutineName f68693a = new CoroutineName("call-context");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AttributeKey f68694b;

    public static final class a implements HttpClientEngineFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HttpClientEngineFactory f68695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f68696b;

        a(HttpClientEngineFactory httpClientEngineFactory, l lVar) {
            this.f68695a = httpClientEngineFactory;
            this.f68696b = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m b(l lVar, l lVar2, HttpClientEngineConfig create) {
            Intrinsics.checkNotNullParameter(create, "$this$create");
            lVar.invoke(create);
            lVar2.invoke(create);
            return m.f77947a;
        }

        @Override // io.ktor.client.engine.HttpClientEngineFactory
        public HttpClientEngine create(final l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            HttpClientEngineFactory httpClientEngineFactory = this.f68695a;
            final l lVar = this.f68696b;
            return httpClientEngineFactory.create(new l() { // from class: io.ktor.client.engine.g
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return HttpClientEngineKt.a.b(lVar, block, (HttpClientEngineConfig) obj);
                }
            });
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpClientConfig.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HttpClientConfig.class, KTypeProjection.Companion.getSTAR());
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68694b = new AttributeKey("client-config", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(u uVar) {
        Set setNames = uVar.getHeaders().names();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setNames) {
            if (HttpHeaders.f69372a.getUnsafeHeadersList().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new UnsafeHeaderException(arrayList.toString());
        }
    }

    @NotNull
    public static final <T extends HttpClientEngineConfig> HttpClientEngineFactory config(@NotNull HttpClientEngineFactory httpClientEngineFactory, @NotNull l nested) {
        Intrinsics.checkNotNullParameter(httpClientEngineFactory, "<this>");
        Intrinsics.checkNotNullParameter(nested, "nested");
        return new a(httpClientEngineFactory, nested);
    }

    @Nullable
    public static final Object createCallContext(@NotNull HttpClientEngine httpClientEngine, @NotNull Job job, @NotNull jc.c<? super CoroutineContext> cVar) {
        CompletableJob completableJobJob = JobKt.Job(job);
        CoroutineContext coroutineContextPlus = httpClientEngine.getCoroutineContext().plus(completableJobJob).plus(f68693a);
        Job job2 = (Job) cVar.getContext().get(Job.Q8);
        if (job2 != null) {
            completableJobJob.invokeOnCompletion(new UtilsKt.a(Job.DefaultImpls.invokeOnCompletion$default(job2, true, false, new UtilsKt.b(completableJobJob), 2, null)));
        }
        return coroutineContextPlus;
    }

    @NotNull
    public static final CoroutineName getCALL_COROUTINE() {
        return f68693a;
    }

    @NotNull
    public static final AttributeKey<HttpClientConfig<?>> getCLIENT_CONFIG() {
        return f68694b;
    }
}
