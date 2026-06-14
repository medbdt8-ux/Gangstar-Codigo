package io.didomi.sdk;

import android.view.accessibility.AccessibilityManager;
import io.didomi.sdk.c;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.core.accessibility.AccessibilityManagerKt$isTouchExplorationEnabledFlow$1", f = "AccessibilityManager.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f65409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f65410c;

        /* JADX INFO: renamed from: io.didomi.sdk.c$a$a, reason: collision with other inner class name */
        static final class C0894a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AccessibilityManager f65411a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ AccessibilityManager.AccessibilityStateChangeListener f65412b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0894a(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener) {
                super(0);
                this.f65411a = accessibilityManager;
                this.f65412b = accessibilityStateChangeListener;
            }

            public final void a() {
                this.f65411a.removeAccessibilityStateChangeListener(this.f65412b);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AccessibilityManager accessibilityManager, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f65410c = accessibilityManager;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull ProducerScope producerScope, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(producerScope, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            a aVar = new a(this.f65410c, cVar);
            aVar.f65409b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f65408a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.f65409b;
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: io.didomi.sdk.fn
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z10) {
                        c.a.a(producerScope, z10);
                    }
                };
                producerScope.mo8115trySendJP2dKIU(Boxing.boxBoolean(this.f65410c.isTouchExplorationEnabled()));
                this.f65410c.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                C0894a c0894a = new C0894a(this.f65410c, accessibilityStateChangeListener);
                this.f65408a = 1;
                if (ProduceKt.awaitClose(producerScope, c0894a, this) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(ProducerScope producerScope, boolean z10) {
            producerScope.mo8115trySendJP2dKIU(Boolean.valueOf(z10));
        }
    }

    @NotNull
    public static final kotlinx.coroutines.flow.e a(@NotNull AccessibilityManager accessibilityManager) {
        Intrinsics.checkNotNullParameter(accessibilityManager, "<this>");
        return FlowKt.callbackFlow(new a(accessibilityManager, null));
    }
}
