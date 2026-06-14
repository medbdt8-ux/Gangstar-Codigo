package io.ktor.util;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class s extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f69994a = new HashMap();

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
        Object objPut = getMap().put(key, t11);
        if (objPut != null) {
            t11 = (T) objPut;
        }
        Intrinsics.checkNotNull(t11, "null cannot be cast to non-null type T of io.ktor.util.HashMapAttributes.computeIfAbsent");
        return t11;
    }

    @Override // io.ktor.util.a
    protected Map getMap() {
        return this.f69994a;
    }
}
