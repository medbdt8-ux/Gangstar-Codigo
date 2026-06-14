package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class e0 implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Json f79557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f79558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.serialization.d f79559c;

    public e0(@NotNull Json json, @NotNull t0 lexer, @NotNull kotlinx.serialization.d deserializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        this.f79557a = json;
        this.f79558b = lexer;
        this.f79559c = deserializer;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f79558b.isNotEof();
    }

    @Override // java.util.Iterator
    public Object next() {
        return new v0(this.f79557a, WriteMode.f79530a, this.f79558b, this.f79559c.getDescriptor(), null).decodeSerializableValue(this.f79559c);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
