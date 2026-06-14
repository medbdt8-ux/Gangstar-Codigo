package kotlinx.serialization.internal;

import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes10.dex */
public final class l2 extends v1 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l2 f79350c = new l2();

    private l2() {
        super(BuiltinSerializersKt.serializer(UByte.f77516b));
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return g(((UByteArray) obj).m8263unboximpl());
    }

    @Override // kotlinx.serialization.internal.v1
    public /* bridge */ /* synthetic */ Object empty() {
        return UByteArray.m8247boximpl(h());
    }

    protected int g(byte[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UByteArray.m8255getSizeimpl(collectionSize);
    }

    protected byte[] h() {
        return UByteArray.m8248constructorimpl(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void readElement(CompositeDecoder decoder, int i10, k2 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m8890append7apg3OU$kotlinx_serialization_core(UByte.m8241constructorimpl(decoder.decodeInlineElement(getDescriptor(), i10).decodeByte()));
    }

    protected k2 j(byte[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new k2(toBuilder, null);
    }

    protected void k(CompositeEncoder encoder, byte[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeInlineElement(getDescriptor(), i11).encodeByte(UByteArray.m8254getw2LRezQ(content, i11));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return j(((UByteArray) obj).m8263unboximpl());
    }

    @Override // kotlinx.serialization.internal.v1
    public /* bridge */ /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, Object obj, int i10) {
        k(compositeEncoder, ((UByteArray) obj).m8263unboximpl(), i10);
    }
}
