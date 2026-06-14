package io.ktor.util;

import io.ktor.util.Attributes;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
abstract class a implements Attributes {
    @Override // io.ktor.util.Attributes
    @NotNull
    public abstract /* synthetic */ Object computeIfAbsent(@NotNull AttributeKey attributeKey, @NotNull oc.a aVar);

    @Override // io.ktor.util.Attributes
    public final boolean contains(@NotNull AttributeKey<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getMap().containsKey(key);
    }

    @Override // io.ktor.util.Attributes
    @NotNull
    public <T> T get(@NotNull AttributeKey<T> attributeKey) {
        return (T) Attributes.DefaultImpls.get(this, attributeKey);
    }

    @Override // io.ktor.util.Attributes
    @NotNull
    public final List<AttributeKey<?>> getAllKeys() {
        return kotlin.collections.b0.toList(getMap().keySet());
    }

    protected abstract Map getMap();

    @Override // io.ktor.util.Attributes
    @Nullable
    public final <T> T getOrNull(@NotNull AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) getMap().get(key);
    }

    @Override // io.ktor.util.Attributes
    public final <T> void put(@NotNull AttributeKey<T> key, @NotNull T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getMap().put(key, value);
    }

    @Override // io.ktor.util.Attributes
    public final <T> void remove(@NotNull AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getMap().remove(key);
    }

    @Override // io.ktor.util.Attributes
    public <T> void set(@NotNull AttributeKey<T> attributeKey, @NotNull T t10) {
        Attributes.DefaultImpls.set(this, attributeKey, t10);
    }

    @Override // io.ktor.util.Attributes
    @NotNull
    public <T> T take(@NotNull AttributeKey<T> attributeKey) {
        return (T) Attributes.DefaultImpls.take(this, attributeKey);
    }

    @Override // io.ktor.util.Attributes
    @Nullable
    public <T> T takeOrNull(@NotNull AttributeKey<T> attributeKey) {
        return (T) Attributes.DefaultImpls.takeOrNull(this, attributeKey);
    }
}
