package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w0 extends dd.a implements JsonEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f79630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Json f79631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WriteMode f79632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonEncoder[] f79633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SerializersModule f79634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final JsonConfiguration f79635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f79636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f79637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f79638i;

    public /* synthetic */ class a {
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public w0(@NotNull o composer, @NotNull Json json, @NotNull WriteMode mode, @Nullable JsonEncoder[] jsonEncoderArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f79630a = composer;
        this.f79631b = json;
        this.f79632c = mode;
        this.f79633d = jsonEncoderArr;
        this.f79634e = getJson().getSerializersModule();
        this.f79635f = getJson().getConfiguration();
        int iOrdinal = mode.ordinal();
        if (jsonEncoderArr != null) {
            JsonEncoder jsonEncoder = jsonEncoderArr[iOrdinal];
            if (jsonEncoder == null && jsonEncoder == this) {
                return;
            }
            jsonEncoderArr[iOrdinal] = this;
        }
    }

    private final void a(String str, String str2) {
        this.f79630a.nextItem();
        encodeString(str);
        this.f79630a.print(':');
        this.f79630a.space();
        encodeString(str2);
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    @NotNull
    public CompositeEncoder beginStructure(@NotNull SerialDescriptor descriptor) {
        JsonEncoder jsonEncoder;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeModeSwitchMode = WriteModeKt.switchMode(getJson(), descriptor);
        char c10 = writeModeSwitchMode.begin;
        if (c10 != 0) {
            this.f79630a.print(c10);
            this.f79630a.indent();
        }
        String str = this.f79637h;
        if (str != null) {
            String serialName = this.f79638i;
            if (serialName == null) {
                serialName = descriptor.getSerialName();
            }
            a(str, serialName);
            this.f79637h = null;
            this.f79638i = null;
        }
        if (this.f79632c == writeModeSwitchMode) {
            return this;
        }
        JsonEncoder[] jsonEncoderArr = this.f79633d;
        return (jsonEncoderArr == null || (jsonEncoder = jsonEncoderArr[writeModeSwitchMode.ordinal()]) == null) ? new w0(this.f79630a, getJson(), writeModeSwitchMode, this.f79633d) : jsonEncoder;
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeBoolean(boolean z10) {
        if (this.f79636g) {
            encodeString(String.valueOf(z10));
        } else {
            this.f79630a.print(z10);
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeByte(byte b10) {
        if (this.f79636g) {
            encodeString(String.valueOf((int) b10));
        } else {
            this.f79630a.print(b10);
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeChar(char c10) {
        encodeString(String.valueOf(c10));
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeDouble(double d10) {
        if (this.f79636g) {
            encodeString(String.valueOf(d10));
        } else {
            this.f79630a.print(d10);
        }
        if (!this.f79635f.getAllowSpecialFloatingPointValues() && Math.abs(d10) > Double.MAX_VALUE) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(Double.valueOf(d10), this.f79630a.f79602a.toString());
        }
    }

    @Override // dd.a
    public boolean encodeElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = a.$EnumSwitchMapping$0[this.f79632c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f79630a.getWritingFirst()) {
                        this.f79630a.print(',');
                    }
                    this.f79630a.nextItem();
                    encodeString(JsonNamesMapKt.getJsonElementName(descriptor, getJson(), i10));
                    this.f79630a.print(':');
                    this.f79630a.space();
                } else {
                    if (i10 == 0) {
                        this.f79636g = true;
                    }
                    if (i10 == 1) {
                        this.f79630a.print(',');
                        this.f79630a.space();
                        this.f79636g = false;
                    }
                }
            } else if (this.f79630a.getWritingFirst()) {
                this.f79636g = true;
                this.f79630a.nextItem();
            } else {
                if (i10 % 2 == 0) {
                    this.f79630a.print(',');
                    this.f79630a.nextItem();
                    z10 = true;
                } else {
                    this.f79630a.print(':');
                    this.f79630a.space();
                }
                this.f79636g = z10;
            }
        } else {
            if (!this.f79630a.getWritingFirst()) {
                this.f79630a.print(',');
            }
            this.f79630a.nextItem();
        }
        return true;
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeEnum(@NotNull SerialDescriptor enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        encodeString(enumDescriptor.getElementName(i10));
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeFloat(float f10) {
        if (this.f79636g) {
            encodeString(String.valueOf(f10));
        } else {
            this.f79630a.print(f10);
        }
        if (!this.f79635f.getAllowSpecialFloatingPointValues() && Math.abs(f10) > Float.MAX_VALUE) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(Float.valueOf(f10), this.f79630a.f79602a.toString());
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    @NotNull
    public Encoder encodeInline(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (StreamingJsonEncoderKt.isUnsignedNumber(descriptor)) {
            o wVar = this.f79630a;
            if (!(wVar instanceof w)) {
                wVar = new w(wVar.f79602a, this.f79636g);
            }
            return new w0(wVar, getJson(), this.f79632c, (JsonEncoder[]) null);
        }
        if (StreamingJsonEncoderKt.isUnquotedLiteral(descriptor)) {
            o pVar = this.f79630a;
            if (!(pVar instanceof p)) {
                pVar = new p(pVar.f79602a, this.f79636g);
            }
            return new w0(pVar, getJson(), this.f79632c, (JsonEncoder[]) null);
        }
        if (this.f79637h == null) {
            return super.encodeInline(descriptor);
        }
        this.f79638i = descriptor.getSerialName();
        return this;
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeInt(int i10) {
        if (this.f79636g) {
            encodeString(String.valueOf(i10));
        } else {
            this.f79630a.print(i10);
        }
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    public void encodeJsonElement(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.f79637h == null || (element instanceof JsonObject)) {
            encodeSerializableValue(kotlinx.serialization.json.k.f79644a, element);
        } else {
            PolymorphicKt.throwJsonElementPolymorphicException(this.f79638i, element);
            throw new KotlinNothingValueException();
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeLong(long j10) {
        if (this.f79636g) {
            encodeString(String.valueOf(j10));
        } else {
            this.f79630a.print(j10);
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNotNullMark() {
        super.encodeNotNullMark();
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeNull() {
        this.f79630a.print("null");
    }

    @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
    public <T> void encodeNullableSerializableElement(@NotNull SerialDescriptor descriptor, int i10, @NotNull kotlinx.serialization.o serializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (t10 != null || this.f79635f.getExplicitNulls()) {
            super.encodeNullableSerializableElement(descriptor, i10, serializer, t10);
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void encodeSerializableValue(@org.jetbrains.annotations.NotNull kotlinx.serialization.o r4, T r5) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.w0.encodeSerializableValue(kotlinx.serialization.o, java.lang.Object):void");
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeShort(short s10) {
        if (this.f79636g) {
            encodeString(String.valueOf((int) s10));
        } else {
            this.f79630a.print(s10);
        }
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f79630a.printQuoted(value);
    }

    @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
    public void endStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.f79632c.end != 0) {
            this.f79630a.unIndent();
            this.f79630a.nextItemIfNotFirst();
            this.f79630a.print(this.f79632c.end);
        }
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    @NotNull
    public Json getJson() {
        return this.f79631b;
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return this.f79634e;
    }

    @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
    public boolean shouldEncodeElementDefault(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f79635f.getEncodeDefaults();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w0(@NotNull a0 output, @NotNull Json json, @NotNull WriteMode mode, @NotNull JsonEncoder[] modeReuseCache) {
        this(ComposersKt.Composer(output, json), json, mode, modeReuseCache);
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
    }
}
