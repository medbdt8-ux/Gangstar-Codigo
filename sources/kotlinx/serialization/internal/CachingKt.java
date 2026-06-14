package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CachingKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f79254a;

    static {
        boolean z10;
        try {
            Class.forName("java.lang.ClassValue");
            z10 = true;
        } catch (Throwable unused) {
            z10 = false;
        }
        f79254a = z10;
    }

    @NotNull
    public static final <T> SerializerCache<T> createCache(@NotNull oc.l factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f79254a ? new p(factory) : new t(factory);
    }

    @NotNull
    public static final <T> ParametrizedSerializerCache<T> createParametrizedCache(@NotNull oc.p factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f79254a ? new q(factory) : new u(factory);
    }
}
