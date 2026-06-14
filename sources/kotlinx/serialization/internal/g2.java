package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class g2 implements Decoder, CompositeDecoder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f79321b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79322c;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(g2 g2Var, kotlinx.serialization.d dVar, Object obj) {
        return (dVar.getDescriptor().isNullable() || g2Var.decodeNotNullMark()) ? g2Var.e(dVar, obj) : g2Var.decodeNull();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(g2 g2Var, kotlinx.serialization.d dVar, Object obj) {
        return g2Var.e(dVar, obj);
    }

    private final Object j(Object obj, oc.a aVar) {
        i(obj);
        Object objInvoke = aVar.invoke();
        if (!this.f79322c) {
            h();
        }
        this.f79322c = false;
        return objInvoke;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    public CompositeDecoder beginStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean decodeBoolean() {
        return decodeTaggedBoolean(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final boolean decodeBooleanElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedBoolean(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte decodeByte() {
        return decodeTaggedByte(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final byte decodeByteElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedByte(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char decodeChar() {
        return decodeTaggedChar(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final char decodeCharElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedChar(getTag(descriptor, i10));
    }

    public /* bridge */ /* synthetic */ int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double decodeDouble() {
        return decodeTaggedDouble(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final double decodeDoubleElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedDouble(getTag(descriptor, i10));
    }

    public abstract /* synthetic */ int decodeElementIndex(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.Decoder
    public final int decodeEnum(@NotNull SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return decodeTaggedEnum(h(), enumDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float decodeFloat() {
        return decodeTaggedFloat(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final float decodeFloatElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedFloat(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    public Decoder decodeInline(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedInline(h(), descriptor);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    public final Decoder decodeInlineElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedInline(getTag(descriptor, i10), descriptor.getElementDescriptor(i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int decodeInt() {
        return decodeTaggedInt(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int decodeIntElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedInt(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long decodeLong() {
        return decodeTaggedLong(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final long decodeLongElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedLong(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        Object objG = g();
        if (objG == null) {
            return false;
        }
        return decodeTaggedNotNullMark(objG);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @Nullable
    public final Void decodeNull() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @Nullable
    public final <T> T decodeNullableSerializableElement(@NotNull SerialDescriptor descriptor, int i10, @NotNull final kotlinx.serialization.d deserializer, @Nullable final T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) j(getTag(descriptor, i10), new oc.a() { // from class: kotlinx.serialization.internal.f2
            @Override // oc.a
            public final Object invoke() {
                return g2.c(this.f79312a, deserializer, t10);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    public /* bridge */ /* synthetic */ boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final <T> T decodeSerializableElement(@NotNull SerialDescriptor descriptor, int i10, @NotNull final kotlinx.serialization.d deserializer, @Nullable final T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) j(getTag(descriptor, i10), new oc.a() { // from class: kotlinx.serialization.internal.e2
            @Override // oc.a
            public final Object invoke() {
                return g2.d(this.f79306a, deserializer, t10);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public /* bridge */ /* synthetic */ Object decodeSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final short decodeShort() {
        return decodeTaggedShort(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final short decodeShortElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedShort(getTag(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    public final String decodeString() {
        return decodeTaggedString(h());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    public final String decodeStringElement(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeTaggedString(getTag(descriptor, i10));
    }

    protected boolean decodeTaggedBoolean(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objF).booleanValue();
    }

    protected byte decodeTaggedByte(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objF).byteValue();
    }

    protected char decodeTaggedChar(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objF).charValue();
    }

    protected double decodeTaggedDouble(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objF).doubleValue();
    }

    protected int decodeTaggedEnum(Object obj, SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objF).intValue();
    }

    protected float decodeTaggedFloat(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objF).floatValue();
    }

    protected Decoder decodeTaggedInline(Object obj, SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        i(obj);
        return this;
    }

    protected int decodeTaggedInt(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objF).intValue();
    }

    protected long decodeTaggedLong(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objF).longValue();
    }

    protected boolean decodeTaggedNotNullMark(Object obj) {
        return true;
    }

    protected short decodeTaggedShort(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objF).shortValue();
    }

    protected String decodeTaggedString(Object obj) {
        Object objF = f(obj);
        Intrinsics.checkNotNull(objF, "null cannot be cast to non-null type kotlin.String");
        return (String) objF;
    }

    protected Object e(kotlinx.serialization.d deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return decodeSerializableValue(deserializer);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    protected Object f(Object obj) {
        throw new SerializationException(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    protected final Object g() {
        return kotlin.collections.b0.lastOrNull((List) this.f79321b);
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return SerializersModuleBuildersKt.EmptySerializersModule();
    }

    protected abstract Object getTag(SerialDescriptor serialDescriptor, int i10);

    @NotNull
    public final ArrayList<Object> getTagStack$kotlinx_serialization_core() {
        return this.f79321b;
    }

    protected final Object h() {
        ArrayList arrayList = this.f79321b;
        Object objRemove = arrayList.remove(kotlin.collections.b0.getLastIndex(arrayList));
        this.f79322c = true;
        return objRemove;
    }

    protected final void i(Object obj) {
        this.f79321b.add(obj);
    }
}
