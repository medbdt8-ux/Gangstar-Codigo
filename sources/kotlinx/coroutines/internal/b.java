package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f78955a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f78956b = new a();

    public static final class a extends ClassValue {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ClassValue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public oc.l computeValue(Class cls) {
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Throwable>");
            return ExceptionsConstructorKt.f(cls);
        }
    }

    private b() {
    }

    @Override // kotlinx.coroutines.internal.d
    @NotNull
    public oc.l get(@NotNull Class<? extends Throwable> cls) {
        return (oc.l) f78956b.get(cls);
    }
}
