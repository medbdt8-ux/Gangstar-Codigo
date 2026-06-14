package kotlinx.serialization.json.internal;

import cd.g;
import kotlin.KotlinNothingValueException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
abstract class b extends f1 implements JsonEncoder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Json f79538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.l f79539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final JsonConfiguration f79540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f79541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f79542f;

    public static final class a extends dd.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f79544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SerialDescriptor f79545c;

        a(String str, SerialDescriptor serialDescriptor) {
            this.f79544b = str;
            this.f79545c = serialDescriptor;
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        @NotNull
        public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
            return super.beginCollection(serialDescriptor, i10);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeNotNullMark() {
            super.encodeNotNullMark();
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
            super.encodeNullableSerializableValue(oVar, obj);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeSerializableValue(@NotNull kotlinx.serialization.o oVar, Object obj) {
            super.encodeSerializableValue(oVar, obj);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public void encodeString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            b.this.putElement(this.f79544b, new kotlinx.serialization.json.n(value, false, this.f79545c));
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
        public SerializersModule getSerializersModule() {
            return b.this.getJson().getSerializersModule();
        }

        @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
        public /* bridge */ /* synthetic */ boolean shouldEncodeElementDefault(@NotNull SerialDescriptor serialDescriptor, int i10) {
            return super.shouldEncodeElementDefault(serialDescriptor, i10);
        }
    }

    /* JADX INFO: renamed from: kotlinx.serialization.json.internal.b$b, reason: collision with other inner class name */
    public static final class C1074b extends dd.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SerializersModule f79546a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f79548c;

        C1074b(String str) {
            this.f79548c = str;
            this.f79546a = b.this.getJson().getSerializersModule();
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        @NotNull
        public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
            return super.beginCollection(serialDescriptor, i10);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public void encodeByte(byte b10) {
            putUnquotedString(UByte.m8245toStringimpl(UByte.m8241constructorimpl(b10)));
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public void encodeInt(int i10) {
            putUnquotedString(Long.toString(((long) UInt.m8266constructorimpl(i10)) & 4294967295L, 10));
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public void encodeLong(long j10) {
            putUnquotedString(e.a(ULong.m8291constructorimpl(j10), 10));
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeNotNullMark() {
            super.encodeNotNullMark();
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
            super.encodeNullableSerializableValue(oVar, obj);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public /* bridge */ /* synthetic */ void encodeSerializableValue(@NotNull kotlinx.serialization.o oVar, Object obj) {
            super.encodeSerializableValue(oVar, obj);
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder
        public void encodeShort(short s10) {
            putUnquotedString(UShort.m8320toStringimpl(UShort.m8316constructorimpl(s10)));
        }

        @Override // dd.a, kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
        public SerializersModule getSerializersModule() {
            return this.f79546a;
        }

        public final void putUnquotedString(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            b.this.putElement(this.f79548c, new kotlinx.serialization.json.n(s10, false, null, 4, null));
        }

        @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
        public /* bridge */ /* synthetic */ boolean shouldEncodeElementDefault(@NotNull SerialDescriptor serialDescriptor, int i10) {
            return super.shouldEncodeElementDefault(serialDescriptor, i10);
        }
    }

    public /* synthetic */ b(Json json, oc.l lVar, kotlin.jvm.internal.l lVar2) {
        this(json, lVar);
    }

    private final a B(String str, SerialDescriptor serialDescriptor) {
        return new a(str, serialDescriptor);
    }

    private final C1074b C(String str) {
        return new C1074b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m m(b bVar, JsonElement node) {
        Intrinsics.checkNotNullParameter(node, "node");
        bVar.putElement((String) bVar.d(), node);
        return kotlin.m.f77947a;
    }

    protected final oc.l A() {
        return this.f79539c;
    }

    @Override // kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public CompositeEncoder beginStructure(@NotNull SerialDescriptor descriptor) {
        b q0Var;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        oc.l lVar = e() == null ? this.f79539c : new oc.l() { // from class: kotlinx.serialization.json.internal.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return b.m(this.f79536a, (JsonElement) obj);
            }
        };
        cd.g kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, b.C1073b.f79242a) || (kind instanceof cd.a)) {
            q0Var = new q0(this.f79538b, lVar);
        } else if (Intrinsics.areEqual(kind, b.c.f79243a)) {
            Json json = this.f79538b;
            SerialDescriptor serialDescriptorCarrierDescriptor = WriteModeKt.carrierDescriptor(descriptor.getElementDescriptor(0), json.getSerializersModule());
            cd.g kind2 = serialDescriptorCarrierDescriptor.getKind();
            if ((kind2 instanceof cd.b) || Intrinsics.areEqual(kind2, g.b.f5294a)) {
                q0Var = new s0(this.f79538b, lVar);
            } else {
                if (!json.getConfiguration().getAllowStructuredMapKeys()) {
                    throw JsonExceptionsKt.InvalidKeyKindException(serialDescriptorCarrierDescriptor);
                }
                q0Var = new q0(this.f79538b, lVar);
            }
        } else {
            q0Var = new o0(this.f79538b, lVar);
        }
        String str = this.f79541e;
        if (str != null) {
            if (q0Var instanceof s0) {
                s0 s0Var = (s0) q0Var;
                s0Var.putElement("key", JsonElementKt.JsonPrimitive(str));
                String serialName = this.f79542f;
                if (serialName == null) {
                    serialName = descriptor.getSerialName();
                }
                s0Var.putElement("value", JsonElementKt.JsonPrimitive(serialName));
            } else {
                String serialName2 = this.f79542f;
                if (serialName2 == null) {
                    serialName2 = descriptor.getSerialName();
                }
                q0Var.putElement(str, JsonElementKt.JsonPrimitive(serialName2));
            }
            this.f79541e = null;
            this.f79542f = null;
        }
        return q0Var;
    }

    @Override // kotlinx.serialization.internal.h2
    protected void c(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f79539c.invoke(getCurrent());
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public Encoder encodeInline(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (e() == null) {
            return new j0(this.f79538b, this.f79539c).encodeInline(descriptor);
        }
        if (this.f79541e != null) {
            this.f79542f = descriptor.getSerialName();
        }
        return super.encodeInline(descriptor);
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    public void encodeJsonElement(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.f79541e == null || (element instanceof JsonObject)) {
            encodeSerializableValue(kotlinx.serialization.json.k.f79644a, element);
        } else {
            PolymorphicKt.throwJsonElementPolymorphicException(this.f79542f, element);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public void encodeNotNullMark() {
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public void encodeNull() {
        String str = (String) e();
        if (str == null) {
            this.f79539c.invoke(JsonNull.INSTANCE);
        } else {
            encodeTaggedNull(str);
        }
    }

    @Override // kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    @Override // kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> void encodeSerializableValue(@org.jetbrains.annotations.NotNull kotlinx.serialization.o r4, T r5) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.b.encodeSerializableValue(kotlinx.serialization.o, java.lang.Object):void");
    }

    @NotNull
    public abstract JsonElement getCurrent();

    @Override // kotlinx.serialization.json.JsonEncoder
    @NotNull
    public final Json getJson() {
        return this.f79538b;
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
    @NotNull
    public final SerializersModule getSerializersModule() {
        return this.f79538b.getSerializersModule();
    }

    @Override // kotlinx.serialization.internal.f1
    protected String h(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @Override // kotlinx.serialization.internal.f1
    protected String i(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return JsonNamesMapKt.getJsonElementName(descriptor, this.f79538b, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedBoolean(String tag, boolean z10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Boolean.valueOf(z10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedByte(String tag, byte b10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Byte.valueOf(b10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedChar(String tag, char c10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(String.valueOf(c10)));
    }

    public abstract void putElement(@NotNull String str, @NotNull JsonElement jsonElement);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedDouble(String tag, double d10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Double.valueOf(d10)));
        if (!this.f79540d.getAllowSpecialFloatingPointValues() && Math.abs(d10) > Double.MAX_VALUE) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(Double.valueOf(d10), tag, getCurrent().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedEnum(String tag, SerialDescriptor enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        putElement(tag, JsonElementKt.JsonPrimitive(enumDescriptor.getElementName(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedFloat(String tag, float f10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Float.valueOf(f10)));
        if (!this.f79540d.getAllowSpecialFloatingPointValues() && Math.abs(f10) > Float.MAX_VALUE) {
            throw JsonExceptionsKt.InvalidFloatingPointEncoded(Float.valueOf(f10), tag, getCurrent().toString());
        }
    }

    @Override // kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.CompositeEncoder
    public boolean shouldEncodeElementDefault(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f79540d.getEncodeDefaults();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Encoder encodeTaggedInline(String tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        return StreamingJsonEncoderKt.isUnsignedNumber(inlineDescriptor) ? C(tag) : StreamingJsonEncoderKt.isUnquotedLiteral(inlineDescriptor) ? B(tag, inlineDescriptor) : super.encodeTaggedInline(tag, inlineDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedInt(String tag, int i10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Integer.valueOf(i10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedLong(String tag, long j10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Long.valueOf(j10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedNull(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonNull.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedShort(String tag, short s10) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        putElement(tag, JsonElementKt.JsonPrimitive(Short.valueOf(s10)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedString(String tag, String value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        putElement(tag, JsonElementKt.JsonPrimitive(value));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void encodeTaggedValue(String tag, Object value) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(value, "value");
        putElement(tag, JsonElementKt.JsonPrimitive(value.toString()));
    }

    private b(Json json, oc.l lVar) {
        this.f79538b = json;
        this.f79539c = lVar;
        this.f79540d = json.getConfiguration();
    }
}
