package kotlin;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DeepRecursiveKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f77489a;

    static {
        Result.a aVar = Result.f77513a;
        f77489a = Result.m8231constructorimpl(kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED());
    }

    public static final <T, R> R invoke(@NotNull a aVar, T t10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return (R) new DeepRecursiveScopeImpl(aVar.getBlock$kotlin_stdlib(), t10).runCallLoop();
    }
}
