package kotlinx.coroutines;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class x0 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.c f79151f;

    public x0(@NotNull jc.c<? super kotlin.m> cVar) {
        this.f79151f = cVar;
    }

    @Override // kotlinx.coroutines.o0
    public boolean getOnCancelling() {
        return false;
    }

    @Override // kotlinx.coroutines.o0
    public void invoke(@Nullable Throwable th) {
        jc.c cVar = this.f79151f;
        Result.a aVar = Result.f77513a;
        cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
    }
}
