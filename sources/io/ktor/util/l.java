package io.ktor.util;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f69954a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.util.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConcurrentHashMap getMap() {
        return this.f69954a;
    }

    @Override // io.ktor.util.a, io.ktor.util.Attributes
    @NotNull
    public <T> T computeIfAbsent(@NotNull AttributeKey<T> key, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        T t10 = (T) getMap().get(key);
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) block.invoke();
        Object objPutIfAbsent = getMap().putIfAbsent(key, t11);
        if (objPutIfAbsent != null) {
            t11 = (T) objPutIfAbsent;
        }
        Intrinsics.checkNotNull(t11, "null cannot be cast to non-null type T of io.ktor.util.ConcurrentSafeAttributes.computeIfAbsent");
        return t11;
    }
}
