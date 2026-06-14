package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class d0 implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Json f79552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f79553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.serialization.d f79554c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f79555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f79556f;

    public d0(@NotNull Json json, @NotNull t0 lexer, @NotNull kotlinx.serialization.d deserializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        this.f79552a = json;
        this.f79553b = lexer;
        this.f79554c = deserializer;
        this.f79555e = true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f79556f) {
            return false;
        }
        if (this.f79553b.peekNextToken() == 9) {
            this.f79556f = true;
            this.f79553b.consumeNextToken((byte) 9);
            if (this.f79553b.isNotEof()) {
                if (this.f79553b.peekNextToken() == 8) {
                    AbstractJsonLexer.fail$default(this.f79553b, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                this.f79553b.expectEof();
            }
            return false;
        }
        if (this.f79553b.isNotEof() || this.f79556f) {
            return true;
        }
        t0 t0Var = this.f79553b;
        String str = AbstractJsonLexerKt.tokenDescription((byte) 9);
        int i10 = t0Var.f79507a;
        int i11 = i10 - 1;
        AbstractJsonLexer.fail$default(t0Var, "Expected " + str + ", but had '" + ((i10 == t0Var.getSource().length() || i11 < 0) ? "EOF" : String.valueOf(t0Var.getSource().charAt(i11))) + "' instead", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f79555e) {
            this.f79555e = false;
        } else {
            this.f79553b.consumeNextToken(',');
        }
        return new v0(this.f79552a, WriteMode.f79530a, this.f79553b, this.f79554c.getDescriptor(), null).decodeSerializableValue(this.f79554c);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
