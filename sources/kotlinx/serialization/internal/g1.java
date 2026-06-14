package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g1 extends dd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f79319a = new g1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SerializersModule f79320b = SerializersModuleBuildersKt.EmptySerializersModule();

    private g1() {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeBoolean(boolean z10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeByte(byte b10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeChar(char c10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeDouble(double d10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeEnum(@NotNull SerialDescriptor enumDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeFloat(float f10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeInt(int i10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeLong(long j10) {
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNotNullMark() {
        super.encodeNotNullMark();
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeNull() {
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
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder
    public void encodeString(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // dd.a
    public void encodeValue(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // dd.a, kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return f79320b;
    }

    @Override // dd.a, kotlinx.serialization.encoding.CompositeEncoder
    public /* bridge */ /* synthetic */ boolean shouldEncodeElementDefault(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.shouldEncodeElementDefault(serialDescriptor, i10);
    }
}
