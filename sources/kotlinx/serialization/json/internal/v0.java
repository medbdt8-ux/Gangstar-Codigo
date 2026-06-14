package kotlinx.serialization.json.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cd.g;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class v0 extends AbstractDecoder implements JsonDecoder, dd.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Json f79620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WriteMode f79621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractJsonLexer f79622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SerializersModule f79623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f79625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JsonConfiguration f79626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final JsonElementMarker f79627i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f79628a;

        public a(@Nullable String str) {
            this.f79628a = str;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.f79531b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.f79532c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.f79533e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WriteMode.f79530a.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public v0(@NotNull Json json, @NotNull WriteMode mode, @NotNull AbstractJsonLexer lexer, @NotNull SerialDescriptor descriptor, @Nullable a aVar) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f79620b = json;
        this.f79621c = mode;
        this.f79622d = lexer;
        this.f79623e = json.getSerializersModule();
        this.f79624f = -1;
        this.f79625g = aVar;
        JsonConfiguration configuration = json.getConfiguration();
        this.f79626h = configuration;
        this.f79627i = configuration.getExplicitNulls() ? null : new JsonElementMarker(descriptor);
    }

    private final void a() {
        if (this.f79622d.peekNextToken() != 4) {
            return;
        }
        AbstractJsonLexer.fail$default(this.f79622d, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean b(SerialDescriptor serialDescriptor, int i10) {
        String strPeekString;
        Json json = this.f79620b;
        boolean zIsElementOptional = serialDescriptor.isElementOptional(i10);
        SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i10);
        if (zIsElementOptional && !elementDescriptor.isNullable() && this.f79622d.tryConsumeNull(true)) {
            return true;
        }
        if (Intrinsics.areEqual(elementDescriptor.getKind(), g.b.f5294a) && ((!elementDescriptor.isNullable() || !this.f79622d.tryConsumeNull(false)) && (strPeekString = this.f79622d.peekString(this.f79626h.isLenient())) != null)) {
            int jsonNameIndex = JsonNamesMapKt.getJsonNameIndex(elementDescriptor, json, strPeekString);
            boolean z10 = !json.getConfiguration().getExplicitNulls() && elementDescriptor.isNullable();
            if (jsonNameIndex == -3 && (zIsElementOptional || z10)) {
                this.f79622d.consumeString();
                return true;
            }
        }
        return false;
    }

    private final int c() {
        boolean zTryConsumeComma = this.f79622d.tryConsumeComma();
        if (!this.f79622d.canConsumeValue()) {
            if (!zTryConsumeComma || this.f79620b.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            JsonExceptionsKt.invalidTrailingComma(this.f79622d, "array");
            throw new KotlinNothingValueException();
        }
        int i10 = this.f79624f;
        if (i10 != -1 && !zTryConsumeComma) {
            AbstractJsonLexer.fail$default(this.f79622d, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i11 = i10 + 1;
        this.f79624f = i11;
        return i11;
    }

    private final int d() {
        int i10 = this.f79624f;
        boolean zTryConsumeComma = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f79622d.consumeNextToken(':');
        } else if (i10 != -1) {
            zTryConsumeComma = this.f79622d.tryConsumeComma();
        }
        if (!this.f79622d.canConsumeValue()) {
            if (!zTryConsumeComma || this.f79620b.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            JsonExceptionsKt.invalidTrailingComma$default(this.f79622d, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z10) {
            if (this.f79624f == -1) {
                AbstractJsonLexer abstractJsonLexer = this.f79622d;
                int i11 = abstractJsonLexer.f79507a;
                if (zTryConsumeComma) {
                    AbstractJsonLexer.fail$default(abstractJsonLexer, "Unexpected leading comma", i11, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                AbstractJsonLexer abstractJsonLexer2 = this.f79622d;
                int i12 = abstractJsonLexer2.f79507a;
                if (!zTryConsumeComma) {
                    AbstractJsonLexer.fail$default(abstractJsonLexer2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i13 = this.f79624f + 1;
        this.f79624f = i13;
        return i13;
    }

    private final int e(SerialDescriptor serialDescriptor) {
        int jsonNameIndex;
        boolean zTryConsumeComma;
        boolean zTryConsumeComma2 = this.f79622d.tryConsumeComma();
        while (true) {
            boolean z10 = true;
            if (!this.f79622d.canConsumeValue()) {
                if (zTryConsumeComma2 && !this.f79620b.getConfiguration().getAllowTrailingComma()) {
                    JsonExceptionsKt.invalidTrailingComma$default(this.f79622d, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                JsonElementMarker jsonElementMarker = this.f79627i;
                if (jsonElementMarker != null) {
                    return jsonElementMarker.nextUnmarkedIndex$kotlinx_serialization_json();
                }
                return -1;
            }
            String strF = f();
            this.f79622d.consumeNextToken(':');
            jsonNameIndex = JsonNamesMapKt.getJsonNameIndex(serialDescriptor, this.f79620b, strF);
            if (jsonNameIndex == -3) {
                zTryConsumeComma = false;
            } else {
                if (!this.f79626h.getCoerceInputValues() || !b(serialDescriptor, jsonNameIndex)) {
                    break;
                }
                zTryConsumeComma = this.f79622d.tryConsumeComma();
                z10 = false;
            }
            zTryConsumeComma2 = z10 ? g(serialDescriptor, strF) : zTryConsumeComma;
        }
        JsonElementMarker jsonElementMarker2 = this.f79627i;
        if (jsonElementMarker2 != null) {
            jsonElementMarker2.mark$kotlinx_serialization_json(jsonNameIndex);
        }
        return jsonNameIndex;
    }

    private final String f() {
        return this.f79626h.isLenient() ? this.f79622d.consumeStringLenientNotNull() : this.f79622d.consumeKeyString();
    }

    private final boolean g(SerialDescriptor serialDescriptor, String str) {
        if (JsonNamesMapKt.ignoreUnknownKeys(serialDescriptor, this.f79620b) || i(this.f79625g, str)) {
            this.f79622d.skipElement(this.f79626h.isLenient());
        } else {
            this.f79622d.f79508b.popDescriptor();
            this.f79622d.failOnUnknownKey(str);
        }
        return this.f79622d.tryConsumeComma();
    }

    private final void h(SerialDescriptor serialDescriptor) {
        while (decodeElementIndex(serialDescriptor) != -1) {
        }
    }

    private final boolean i(a aVar, String str) {
        if (aVar == null || !Intrinsics.areEqual(aVar.f79628a, str)) {
            return false;
        }
        aVar.f79628a = null;
        return true;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @NotNull
    public CompositeDecoder beginStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeModeSwitchMode = WriteModeKt.switchMode(this.f79620b, descriptor);
        this.f79622d.f79508b.pushDescriptor(descriptor);
        this.f79622d.consumeNextToken(writeModeSwitchMode.begin);
        a();
        int i10 = b.$EnumSwitchMapping$0[writeModeSwitchMode.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3) ? new v0(this.f79620b, writeModeSwitchMode, this.f79622d, descriptor, this.f79625g) : (this.f79621c == writeModeSwitchMode && this.f79620b.getConfiguration().getExplicitNulls()) ? this : new v0(this.f79620b, writeModeSwitchMode, this.f79622d, descriptor, this.f79625g);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeBoolean() {
        return this.f79622d.consumeBooleanLenient();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public byte decodeByte() {
        long jConsumeNumericLiteral = this.f79622d.consumeNumericLiteral();
        byte b10 = (byte) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == b10) {
            return b10;
        }
        AbstractJsonLexer.fail$default(this.f79622d, "Failed to parse byte for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public char decodeChar() {
        String strConsumeStringLenient = this.f79622d.consumeStringLenient();
        if (strConsumeStringLenient.length() == 1) {
            return strConsumeStringLenient.charAt(0);
        }
        AbstractJsonLexer.fail$default(this.f79622d, "Expected single char, but got '" + strConsumeStringLenient + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public double decodeDouble() {
        AbstractJsonLexer abstractJsonLexer = this.f79622d;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            double d10 = Double.parseDouble(strConsumeStringLenient);
            if (this.f79620b.getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(d10) <= Double.MAX_VALUE) {
                return d10;
            }
            JsonExceptionsKt.throwInvalidFloatingPointDecoded(this.f79622d, Double.valueOf(d10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.fail$default(abstractJsonLexer, "Failed to parse type 'double' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = b.$EnumSwitchMapping$0[this.f79621c.ordinal()];
        int iC = i10 != 2 ? i10 != 4 ? c() : e(descriptor) : d();
        if (this.f79621c != WriteMode.f79532c) {
            this.f79622d.f79508b.updateDescriptorIndex(iC);
        }
        return iC;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public int decodeEnum(@NotNull SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return JsonNamesMapKt.getJsonNameIndexOrThrow(enumDescriptor, this.f79620b, decodeString(), " at path " + this.f79622d.f79508b.getPath());
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public float decodeFloat() {
        AbstractJsonLexer abstractJsonLexer = this.f79622d;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            float f10 = Float.parseFloat(strConsumeStringLenient);
            if (this.f79620b.getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            JsonExceptionsKt.throwInvalidFloatingPointDecoded(this.f79622d, Float.valueOf(f10));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            AbstractJsonLexer.fail$default(abstractJsonLexer, "Failed to parse type '" + TypedValues.Custom.S_FLOAT + "' for input '" + strConsumeStringLenient + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @NotNull
    public Decoder decodeInline(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return StreamingJsonEncoderKt.isUnsignedNumber(descriptor) ? new c0(this.f79622d, this.f79620b) : super.decodeInline(descriptor);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public int decodeInt() {
        long jConsumeNumericLiteral = this.f79622d.consumeNumericLiteral();
        int i10 = (int) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == i10) {
            return i10;
        }
        AbstractJsonLexer.fail$default(this.f79622d, "Failed to parse int for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    @NotNull
    public JsonElement decodeJsonElement() {
        return new JsonTreeReader(this.f79620b.getConfiguration(), this.f79622d).read();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public long decodeLong() {
        return this.f79622d.consumeNumericLiteral();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        JsonElementMarker jsonElementMarker = this.f79627i;
        return ((jsonElementMarker != null ? jsonElementMarker.isUnmarkedNull$kotlinx_serialization_json() : false) || AbstractJsonLexer.tryConsumeNull$default(this.f79622d, false, 1, null)) ? false : true;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @Nullable
    public Void decodeNull() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public <T> T decodeSerializableElement(@NotNull SerialDescriptor descriptor, int i10, @NotNull kotlinx.serialization.d deserializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z10 = this.f79621c == WriteMode.f79532c && (i10 & 1) == 0;
        if (z10) {
            this.f79622d.f79508b.resetCurrentMapKey();
        }
        T t11 = (T) super.decodeSerializableElement(descriptor, i10, deserializer, t10);
        if (z10) {
            this.f79622d.f79508b.updateCurrentMapKey(t11);
        }
        return t11;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015a  */
    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T decodeSerializableValue(@org.jetbrains.annotations.NotNull kotlinx.serialization.d r12) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.v0.decodeSerializableValue(kotlinx.serialization.d):java.lang.Object");
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public short decodeShort() {
        long jConsumeNumericLiteral = this.f79622d.consumeNumericLiteral();
        short s10 = (short) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == s10) {
            return s10;
        }
        AbstractJsonLexer.fail$default(this.f79622d, "Failed to parse short for input '" + jConsumeNumericLiteral + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    @NotNull
    public String decodeString() {
        return this.f79626h.isLenient() ? this.f79622d.consumeStringLenientNotNull() : this.f79622d.consumeString();
    }

    @Override // dd.b
    public void decodeStringChunked(@NotNull oc.l consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        this.f79622d.consumeStringChunked(this.f79626h.isLenient(), consumeChunk);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor.getElementsCount() == 0 && JsonNamesMapKt.ignoreUnknownKeys(descriptor, this.f79620b)) {
            h(descriptor);
        }
        if (this.f79622d.tryConsumeComma() && !this.f79620b.getConfiguration().getAllowTrailingComma()) {
            JsonExceptionsKt.invalidTrailingComma(this.f79622d, "");
            throw new KotlinNothingValueException();
        }
        this.f79622d.consumeNextToken(this.f79621c.end);
        this.f79622d.f79508b.popDescriptor();
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    @NotNull
    public final Json getJson() {
        return this.f79620b;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return this.f79623e;
    }
}
