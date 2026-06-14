package kotlinx.coroutines.selects;

import kotlin.jvm.internal.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f79096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f79097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f79098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f79099d;

    public g(@NotNull Object obj, @NotNull q qVar, @NotNull q qVar2, @Nullable q qVar3) {
        this.f79096a = obj;
        this.f79097b = qVar;
        this.f79098c = qVar2;
        this.f79099d = qVar3;
    }

    @Override // kotlinx.coroutines.selects.f, kotlinx.coroutines.selects.h
    @NotNull
    public Object getClauseObject() {
        return this.f79096a;
    }

    @Override // kotlinx.coroutines.selects.f, kotlinx.coroutines.selects.h
    @Nullable
    public q getOnCancellationConstructor() {
        return this.f79099d;
    }

    @Override // kotlinx.coroutines.selects.f, kotlinx.coroutines.selects.h
    @NotNull
    public q getProcessResFunc() {
        return this.f79098c;
    }

    @Override // kotlinx.coroutines.selects.f, kotlinx.coroutines.selects.h
    @NotNull
    public q getRegFunc() {
        return this.f79097b;
    }

    public /* synthetic */ g(Object obj, q qVar, q qVar2, q qVar3, int i10, l lVar) {
        this(obj, qVar, qVar2, (i10 & 8) != 0 ? null : qVar3);
    }
}
