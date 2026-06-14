package io.ktor.utils.io;

import kotlin.m;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class LookAheadSessionKt {
    @Nullable
    public static final Object lookAhead(@NotNull ByteReadChannel byteReadChannel, @NotNull p pVar, @NotNull jc.c<? super m> cVar) {
        Object objInvoke = pVar.invoke(new LookAheadSuspendSession(byteReadChannel), cVar);
        return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : m.f77947a;
    }

    @Nullable
    public static final Object lookAheadSuspend(@NotNull ByteReadChannel byteReadChannel, @NotNull p pVar, @NotNull jc.c<? super m> cVar) {
        Object objInvoke = pVar.invoke(new LookAheadSuspendSession(byteReadChannel), cVar);
        return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : m.f77947a;
    }
}
