package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes10.dex */
public final class FastServiceLoaderKt {
    static {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Result.m8237isSuccessimpl(objM8231constructorimpl);
    }

    public static final boolean getANDROID_DETECTED() {
        return true;
    }
}
