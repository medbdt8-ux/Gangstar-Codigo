package kotlinx.coroutines.selects;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.m;
import kotlinx.coroutines.DelayKt;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class OnTimeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f79054a;

    public OnTimeout(long j10) {
        this.f79054a = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(final i iVar, Object obj) {
        if (this.f79054a <= 0) {
            iVar.selectInRegistrationPhase(m.f77947a);
            return;
        }
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.selects.a
            @Override // java.lang.Runnable
            public final void run() {
                OnTimeout.c(iVar, this);
            }
        };
        Intrinsics.checkNotNull(iVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        SelectImplementation selectImplementation = (SelectImplementation) iVar;
        CoroutineContext context = selectImplementation.getContext();
        selectImplementation.disposeOnCompletion(DelayKt.getDelay(context).invokeOnTimeout(this.f79054a, runnable, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(i iVar, OnTimeout onTimeout) {
        iVar.trySelect(onTimeout, m.f77947a);
    }

    public static /* synthetic */ void getSelectClause$annotations() {
    }

    @NotNull
    public final b getSelectClause() {
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.f79055e;
        Intrinsics.checkNotNull(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new c(this, (q) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onTimeout$selectClause$1, 3), null, 4, null);
    }
}
