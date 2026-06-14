package io.ktor.http.content;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingBridgeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kotlin.f f69590a = kotlin.g.lazy(new oc.a() { // from class: io.ktor.http.content.a
        @Override // oc.a
        public final Object invoke() {
            return BlockingBridgeKt.c();
        }
    });

    private static final Method b() {
        return (Method) f69590a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method c() {
        try {
            return Class.forName("io.ktor.utils.io.jvm.javaio.PollersKt").getMethod("isParkingAllowed", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final boolean d() {
        try {
            Method methodB = b();
            if (methodB != null) {
                return Intrinsics.areEqual(methodB.invoke(null, null), Boolean.TRUE);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(oc.l lVar, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BlockingBridgeKt$withBlockingAndRedispatch$2(lVar, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object withBlocking(@NotNull oc.l lVar, @NotNull jc.c<? super kotlin.m> cVar) {
        if (d()) {
            Object objInvoke = lVar.invoke(cVar);
            return objInvoke == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objInvoke : kotlin.m.f77947a;
        }
        Object objE = e(lVar, cVar);
        return objE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objE : kotlin.m.f77947a;
    }
}
