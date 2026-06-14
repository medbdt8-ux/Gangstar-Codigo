package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f77724a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f77725b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f77726c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f77727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f77728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f77729c;

        public a(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
            this.f77727a = method;
            this.f77728b = method2;
            this.f77729c = method3;
        }
    }

    private d() {
    }

    private final a a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f77726c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f77725b;
            f77726c = aVar2;
            return aVar2;
        }
    }

    @Nullable
    public final String getModuleName(@NotNull BaseContinuationImpl continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        a aVarA = f77726c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA == f77725b || (method = aVarA.f77727a) == null || (objInvoke = method.invoke(continuation.getClass(), null)) == null || (method2 = aVarA.f77728b) == null || (objInvoke2 = method2.invoke(objInvoke, null)) == null) {
            return null;
        }
        Method method3 = aVarA.f77729c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
