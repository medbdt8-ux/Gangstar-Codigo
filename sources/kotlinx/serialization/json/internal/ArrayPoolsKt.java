package kotlinx.serialization.json.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes10.dex */
public final class ArrayPoolsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f79516a;

    static {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objM8231constructorimpl = Result.m8231constructorimpl(property != null ? kotlin.text.j.toIntOrNull(property) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Integer num = (Integer) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
        f79516a = num != null ? num.intValue() : 2097152;
    }
}
