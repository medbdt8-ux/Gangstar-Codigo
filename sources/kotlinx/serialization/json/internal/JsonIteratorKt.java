package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonIteratorKt {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DecodeSequenceMode.values().length];
            try {
                iArr[DecodeSequenceMode.f79444a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecodeSequenceMode.f79445b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DecodeSequenceMode.f79446c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final <T> Iterator<T> JsonIterator(@NotNull DecodeSequenceMode mode, @NotNull Json json, @NotNull t0 lexer, @NotNull kotlinx.serialization.d deserializer) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        int i10 = a.$EnumSwitchMapping$0[a(lexer, mode).ordinal()];
        if (i10 == 1) {
            return new e0(json, lexer, deserializer);
        }
        if (i10 == 2) {
            return new d0(json, lexer, deserializer);
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
    }

    private static final DecodeSequenceMode a(AbstractJsonLexer abstractJsonLexer, DecodeSequenceMode decodeSequenceMode) {
        int i10 = a.$EnumSwitchMapping$0[decodeSequenceMode.ordinal()];
        if (i10 == 1) {
            return DecodeSequenceMode.f79444a;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return b(abstractJsonLexer) ? DecodeSequenceMode.f79445b : DecodeSequenceMode.f79444a;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (b(abstractJsonLexer)) {
            return DecodeSequenceMode.f79445b;
        }
        String str = AbstractJsonLexerKt.tokenDescription((byte) 8);
        int i11 = abstractJsonLexer.f79507a;
        int i12 = i11 - 1;
        AbstractJsonLexer.fail$default(abstractJsonLexer, "Expected " + str + ", but had '" + ((i11 == abstractJsonLexer.getSource().length() || i12 < 0) ? "EOF" : String.valueOf(abstractJsonLexer.getSource().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new KotlinNothingValueException();
    }

    private static final boolean b(AbstractJsonLexer abstractJsonLexer) {
        if (abstractJsonLexer.peekNextToken() != 8) {
            return false;
        }
        abstractJsonLexer.consumeNextToken((byte) 8);
        return true;
    }
}
