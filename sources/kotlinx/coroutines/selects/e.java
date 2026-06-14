package kotlinx.coroutines.selects;

import kotlin.jvm.internal.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f79092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f79093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f79094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f79095d;

    public e(@NotNull Object obj, @NotNull q qVar, @NotNull q qVar2, @Nullable q qVar3) {
        this.f79092a = obj;
        this.f79093b = qVar;
        this.f79094c = qVar2;
        this.f79095d = qVar3;
    }

    @Override // kotlinx.coroutines.selects.d, kotlinx.coroutines.selects.h
    @NotNull
    public Object getClauseObject() {
        return this.f79092a;
    }

    @Override // kotlinx.coroutines.selects.d, kotlinx.coroutines.selects.h
    @Nullable
    public q getOnCancellationConstructor() {
        return this.f79095d;
    }

    @Override // kotlinx.coroutines.selects.d, kotlinx.coroutines.selects.h
    @NotNull
    public q getProcessResFunc() {
        return this.f79094c;
    }

    @Override // kotlinx.coroutines.selects.d, kotlinx.coroutines.selects.h
    @NotNull
    public q getRegFunc() {
        return this.f79093b;
    }

    public /* synthetic */ e(Object obj, q qVar, q qVar2, q qVar3, int i10, l lVar) {
        this(obj, qVar, qVar2, (i10 & 8) != 0 ? null : qVar3);
    }
}
