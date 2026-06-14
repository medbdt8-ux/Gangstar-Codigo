package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class r extends ClassValue {

    public static final class a implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.a f79385a;

        public a(oc.a aVar) {
            this.f79385a = aVar;
        }

        @Override // oc.a
        public final Object invoke() {
            return this.f79385a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassValue
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c1 computeValue(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new c1();
    }

    public final Object getOrSet(@NotNull Class<?> key, @NotNull oc.a factory) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Object obj = get(key);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        c1 c1Var = (c1) obj;
        Object obj2 = c1Var.reference.get();
        return obj2 != null ? obj2 : c1Var.getOrSetWithLock(new a(factory));
    }

    public final boolean isStored(@NotNull Class<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((c1) get(key)).reference.get() != null;
    }
}
