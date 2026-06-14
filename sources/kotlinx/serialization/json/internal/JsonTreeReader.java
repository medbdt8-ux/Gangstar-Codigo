package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveKt;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonTreeReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractJsonLexer f79523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79526d;

    public JsonTreeReader(@NotNull JsonConfiguration configuration, @NotNull AbstractJsonLexer lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.f79523a = lexer;
        this.f79524b = configuration.isLenient();
        this.f79525c = configuration.getAllowTrailingComma();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonElement a() {
        byte bConsumeNextToken = this.f79523a.consumeNextToken();
        if (this.f79523a.peekNextToken() == 4) {
            AbstractJsonLexer.fail$default(this.f79523a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f79523a.canConsumeValue()) {
            arrayList.add(read());
            bConsumeNextToken = this.f79523a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                AbstractJsonLexer abstractJsonLexer = this.f79523a;
                boolean z10 = bConsumeNextToken == 9;
                int i10 = abstractJsonLexer.f79507a;
                if (!z10) {
                    AbstractJsonLexer.fail$default(abstractJsonLexer, "Expected end of the array or comma", i10, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bConsumeNextToken == 8) {
            this.f79523a.consumeNextToken((byte) 9);
        } else if (bConsumeNextToken == 4) {
            if (!this.f79525c) {
                JsonExceptionsKt.invalidTrailingComma(this.f79523a, "array");
                throw new KotlinNothingValueException();
            }
            this.f79523a.consumeNextToken((byte) 9);
        }
        return new JsonArray(arrayList);
    }

    private final JsonElement b() {
        return (JsonElement) DeepRecursiveKt.invoke(new kotlin.a(new JsonTreeReader$readDeepRecursive$1(this, null)), kotlin.m.f77947a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.b r21, jc.c r22) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.c(kotlin.b, jc.c):java.lang.Object");
    }

    private final JsonElement d() {
        byte bConsumeNextToken = this.f79523a.consumeNextToken((byte) 6);
        if (this.f79523a.peekNextToken() == 4) {
            AbstractJsonLexer.fail$default(this.f79523a, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (true) {
            if (!this.f79523a.canConsumeValue()) {
                break;
            }
            String strConsumeStringLenient = this.f79524b ? this.f79523a.consumeStringLenient() : this.f79523a.consumeString();
            this.f79523a.consumeNextToken((byte) 5);
            linkedHashMap.put(strConsumeStringLenient, read());
            bConsumeNextToken = this.f79523a.consumeNextToken();
            if (bConsumeNextToken != 4) {
                if (bConsumeNextToken != 7) {
                    AbstractJsonLexer.fail$default(this.f79523a, "Expected end of the object or comma", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bConsumeNextToken == 6) {
            this.f79523a.consumeNextToken((byte) 7);
        } else if (bConsumeNextToken == 4) {
            if (!this.f79525c) {
                JsonExceptionsKt.invalidTrailingComma$default(this.f79523a, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.f79523a.consumeNextToken((byte) 7);
        }
        return new JsonObject(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonPrimitive e(boolean z10) {
        String strConsumeStringLenient = (this.f79524b || !z10) ? this.f79523a.consumeStringLenient() : this.f79523a.consumeString();
        return (z10 || !Intrinsics.areEqual(strConsumeStringLenient, "null")) ? new kotlinx.serialization.json.n(strConsumeStringLenient, z10, null, 4, null) : JsonNull.INSTANCE;
    }

    @NotNull
    public final JsonElement read() {
        byte bPeekNextToken = this.f79523a.peekNextToken();
        if (bPeekNextToken == 1) {
            return e(true);
        }
        if (bPeekNextToken == 0) {
            return e(false);
        }
        if (bPeekNextToken == 6) {
            int i10 = this.f79526d + 1;
            this.f79526d = i10;
            this.f79526d--;
            return i10 == 200 ? b() : d();
        }
        if (bPeekNextToken == 8) {
            return a();
        }
        AbstractJsonLexer.fail$default(this.f79523a, "Cannot read Json element because of unexpected " + AbstractJsonLexerKt.tokenDescription(bPeekNextToken), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
