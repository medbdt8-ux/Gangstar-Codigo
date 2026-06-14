package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import java.io.File;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f50184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e f50185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f50186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f50187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f50188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f50189f;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.MediaStreamListenerFlow$streamStatusFlow$1", f = "MediaStreamListenerFlow.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50191b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope producerScope, jc.c<? super m> cVar) {
            return ((a) create(producerScope, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            a aVar = b.this.new a(cVar);
            aVar.f50191b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50190a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.f50191b;
                b.this.f50186c = new l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return b.a.a(producerScope, (File) obj2);
                    }
                };
                b.this.f50187d = new p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f
                    @Override // oc.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return b.a.a(producerScope, (File) obj2, (c.d) obj3);
                    }
                };
                b.this.f50188e = new l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.g
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return b.a.a(producerScope, (c.a) obj2);
                    }
                };
                b.this.f50189f = new l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return b.a.a(producerScope, (c.b) obj2);
                    }
                };
                final b bVar = b.this;
                oc.a aVar = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.i
                    @Override // oc.a
                    public final Object invoke() {
                        return b.a.a(bVar);
                    }
                };
                this.f50190a = 1;
                if (ProduceKt.awaitClose(producerScope, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        public static final m a(ProducerScope producerScope, File file) {
            producerScope.mo8115trySendJP2dKIU(new c.C0644c(file, new c.d(0L, 0L)));
            return m.f77947a;
        }

        public static final m a(ProducerScope producerScope, File file, c.d dVar) {
            producerScope.mo8115trySendJP2dKIU(new c.C0644c(file, dVar));
            return m.f77947a;
        }

        public static final m a(ProducerScope producerScope, c.a aVar) {
            producerScope.mo8115trySendJP2dKIU(aVar);
            return m.f77947a;
        }

        public static final m a(ProducerScope producerScope, c.b bVar) {
            producerScope.mo8115trySendJP2dKIU(bVar);
            return m.f77947a;
        }

        public static final m a(b bVar) {
            bVar.f50186c = null;
            bVar.f50187d = null;
            bVar.f50188e = null;
            bVar.f50189f = null;
            return m.f77947a;
        }
    }

    public b(@NotNull c initialStatus) {
        Intrinsics.checkNotNullParameter(initialStatus, "initialStatus");
        this.f50184a = initialStatus;
        this.f50185b = FlowKt.callbackFlow(new a(null));
    }

    @NotNull
    public final kotlinx.coroutines.flow.e b() {
        return this.f50185b;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a
    @NotNull
    public c a() {
        return this.f50184a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a
    public void a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.f50184a = new c.C0644c(file, new c.d(0L, 0L));
        l lVar = this.f50186c;
        if (lVar != null) {
            lVar.invoke(file);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a
    public void a(@NotNull File file, @NotNull c.d progress) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.f50184a = new c.C0644c(file, progress);
        p pVar = this.f50187d;
        if (pVar != null) {
            pVar.invoke(file, progress);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a
    public void a(@NotNull c.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f50184a = result;
        l lVar = this.f50188e;
        if (lVar != null) {
            lVar.invoke(result);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a
    public void a(@NotNull c.b error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f50184a = error;
        l lVar = this.f50189f;
        if (lVar != null) {
            lVar.invoke(error);
        }
    }
}
