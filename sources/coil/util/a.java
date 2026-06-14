package coil.util;

import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import oc.l;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class a implements okhttp3.d, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.c f5851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CancellableContinuation f5852b;

    public a(@NotNull okhttp3.c cVar, @NotNull CancellableContinuation cancellableContinuation) {
        this.f5851a = cVar;
        this.f5852b = cancellableContinuation;
    }

    @Override // oc.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return m.f77947a;
    }

    @Override // okhttp3.d
    public void onFailure(@NotNull okhttp3.c cVar, @NotNull IOException iOException) {
        if (cVar.isCanceled()) {
            return;
        }
        CancellableContinuation cancellableContinuation = this.f5852b;
        Result.a aVar = Result.f77513a;
        cancellableContinuation.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(iOException)));
    }

    @Override // okhttp3.d
    public void onResponse(@NotNull okhttp3.c cVar, @NotNull Response response) {
        this.f5852b.resumeWith(Result.m8231constructorimpl(response));
    }

    public void invoke(@Nullable Throwable th) {
        try {
            this.f5851a.cancel();
        } catch (Throwable unused) {
        }
    }
}
