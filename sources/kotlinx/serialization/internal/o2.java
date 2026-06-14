package kotlinx.serialization.internal;

import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;

/* JADX INFO: loaded from: classes10.dex */
public final class o2 extends v1 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o2 f79369c = new o2();

    private o2() {
        super(BuiltinSerializersKt.serializer(UInt.f77521b));
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return g(((UIntArray) obj).m8288unboximpl());
    }

    @Override // kotlinx.serialization.internal.v1
    public /* bridge */ /* synthetic */ Object empty() {
        return UIntArray.m8272boximpl(h());
    }

    protected int g(int[] collectionSize) {
        Intrinsics.checkNotNullParameter(collectionSize, "$this$collectionSize");
        return UIntArray.m8280getSizeimpl(collectionSize);
    }

    protected int[] h() {
        return UIntArray.m8273constructorimpl(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.CollectionLikeSerializer, kotlinx.serialization.internal.AbstractCollectionSerializer
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void readElement(CompositeDecoder decoder, int i10, n2 builder, boolean z10) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.m8894appendWZ4Q5Ns$kotlinx_serialization_core(UInt.m8266constructorimpl(decoder.decodeInlineElement(getDescriptor(), i10).decodeInt()));
    }

    protected n2 j(int[] toBuilder) {
        Intrinsics.checkNotNullParameter(toBuilder, "$this$toBuilder");
        return new n2(toBuilder, null);
    }

    protected void k(CompositeEncoder encoder, int[] content, int i10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeInlineElement(getDescriptor(), i11).encodeInt(UIntArray.m8279getpVg5ArA(content, i11));
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return j(((UIntArray) obj).m8288unboximpl());
    }

    @Override // kotlinx.serialization.internal.v1
    public /* bridge */ /* synthetic */ void writeContent(CompositeEncoder compositeEncoder, Object obj, int i10) {
        k(compositeEncoder, ((UIntArray) obj).m8288unboximpl(), i10);
    }
}
