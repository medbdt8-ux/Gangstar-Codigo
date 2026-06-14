package kotlinx.coroutines.selects;

import kotlin.jvm.internal.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f79088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f79089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f79090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f79091d;

    public c(@NotNull Object obj, @NotNull q qVar, @Nullable q qVar2) {
        this.f79088a = obj;
        this.f79089b = qVar;
        this.f79090c = qVar2;
        this.f79091d = SelectKt.f79072a;
    }

    @Override // kotlinx.coroutines.selects.b, kotlinx.coroutines.selects.h
    @NotNull
    public Object getClauseObject() {
        return this.f79088a;
    }

    @Override // kotlinx.coroutines.selects.b, kotlinx.coroutines.selects.h
    @Nullable
    public q getOnCancellationConstructor() {
        return this.f79090c;
    }

    @Override // kotlinx.coroutines.selects.b, kotlinx.coroutines.selects.h
    @NotNull
    public q getProcessResFunc() {
        return this.f79091d;
    }

    @Override // kotlinx.coroutines.selects.b, kotlinx.coroutines.selects.h
    @NotNull
    public q getRegFunc() {
        return this.f79089b;
    }

    public /* synthetic */ c(Object obj, q qVar, q qVar2, int i10, l lVar) {
        this(obj, qVar, (i10 & 4) != 0 ? null : qVar2);
    }
}
