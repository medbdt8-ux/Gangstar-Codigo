package kotlinx.coroutines.selects;

import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.u;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SelectKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q f79072a = a.f79078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u f79073b = new u("STATE_REG");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u f79074c = new u("STATE_COMPLETED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u f79075d = new u("STATE_CANCELLED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final u f79076e = new u("NO_RESULT");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u f79077f = new u("PARAM_CLAUSE_0");

    static final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79078a = new a();

        a() {
        }

        @Override // oc.q
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    public static /* synthetic */ void OnCancellationConstructor$annotations() {
    }

    public static /* synthetic */ void ProcessResultFunction$annotations() {
    }

    public static /* synthetic */ void RegistrationFunction$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TrySelectDetailedResult a(int i10) {
        if (i10 == 0) {
            return TrySelectDetailedResult.f79079a;
        }
        if (i10 == 1) {
            return TrySelectDetailedResult.f79080b;
        }
        if (i10 == 2) {
            return TrySelectDetailedResult.f79081c;
        }
        if (i10 == 3) {
            return TrySelectDetailedResult.f79082e;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(CancellableContinuation cancellableContinuation, q qVar) {
        Object objTryResume = cancellableContinuation.tryResume(m.f77947a, null, qVar);
        if (objTryResume == null) {
            return false;
        }
        cancellableContinuation.completeResume(objTryResume);
        return true;
    }

    @NotNull
    public static final u getPARAM_CLAUSE_0() {
        return f79077f;
    }

    @Nullable
    public static final <R> Object select(@NotNull l lVar, @NotNull jc.c<? super R> cVar) {
        SelectImplementation selectImplementation = new SelectImplementation(cVar.getContext());
        lVar.invoke(selectImplementation);
        return selectImplementation.doSelect(cVar);
    }
}
