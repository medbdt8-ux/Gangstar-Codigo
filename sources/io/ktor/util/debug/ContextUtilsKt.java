package io.ktor.util.debug;

import io.ktor.util.debug.plugins.PluginName;
import io.ktor.util.debug.plugins.PluginsTrace;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ContextUtilsKt {

    /* JADX INFO: renamed from: io.ktor.util.debug.ContextUtilsKt$addToContextInDebugMode$2, reason: invalid class name */
    @c(c = "io.ktor.util.debug.ContextUtilsKt$addToContextInDebugMode$2", f = "ContextUtils.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ l $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(l lVar, jc.c cVar) {
            super(2, cVar);
            this.$block = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass2(this.$block, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = this.$block;
                this.label = 1;
                obj = lVar.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super T> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.debug.ContextUtilsKt$initContextInDebugMode$2, reason: invalid class name and case insensitive filesystem */
    @c(c = "io.ktor.util.debug.ContextUtilsKt$initContextInDebugMode$2", f = "ContextUtils.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
    static final class C40472 extends SuspendLambda implements p {
        final /* synthetic */ l $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C40472(l lVar, jc.c cVar) {
            super(2, cVar);
            this.$block = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new C40472(this.$block, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = this.$block;
                this.label = 1;
                obj = lVar.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super T> cVar) {
            return ((C40472) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @Nullable
    public static final <T> Object addToContextInDebugMode(@NotNull String str, @NotNull l lVar, @NotNull jc.c<? super T> cVar) {
        return !b.f69896a.isDebuggerConnected() ? lVar.invoke(cVar) : BuildersKt.withContext(cVar.getContext().plus(new PluginName(str)), new AnonymousClass2(lVar, null), cVar);
    }

    @Nullable
    public static final <T> Object initContextInDebugMode(@NotNull l lVar, @NotNull jc.c<? super T> cVar) {
        return !b.f69896a.isDebuggerConnected() ? lVar.invoke(cVar) : BuildersKt.withContext(cVar.getContext().plus(new PluginsTrace(null, 1, null)), new C40472(lVar, null), cVar);
    }

    @Nullable
    public static final <Element extends CoroutineContext.Element> Object useContextElementInDebugMode(@NotNull CoroutineContext.a aVar, @NotNull l lVar, @NotNull jc.c<? super m> cVar) {
        if (!b.f69896a.isDebuggerConnected()) {
            return m.f77947a;
        }
        CoroutineContext.Element element = cVar.getContext().get(aVar);
        if (element != null) {
            lVar.invoke(element);
        }
        return m.f77947a;
    }
}
