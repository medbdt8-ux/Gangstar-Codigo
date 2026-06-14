package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.m;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class c implements BiFunction {

    @Nullable
    public volatile jc.c<Object> cont;

    public c(@Nullable jc.c<Object> cVar) {
        this.cont = cVar;
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
        apply(obj, (Throwable) obj2);
        return m.f77947a;
    }

    public void apply(@Nullable Object obj, @Nullable Throwable th) {
        Throwable cause;
        jc.c<Object> cVar = this.cont;
        if (cVar == null) {
            return;
        }
        if (th == null) {
            cVar.resumeWith(Result.m8231constructorimpl(obj));
            return;
        }
        CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
        if (completionException != null && (cause = completionException.getCause()) != null) {
            th = cause;
        }
        Result.a aVar = Result.f77513a;
        cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(th)));
    }
}
