package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractCollectionSerializer<Element, Collection, Builder> implements KSerializer {
    public /* synthetic */ AbstractCollectionSerializer(kotlin.jvm.internal.l lVar) {
        this();
    }

    private final int a(CompositeDecoder compositeDecoder, Object obj) {
        int iDecodeCollectionSize = compositeDecoder.decodeCollectionSize(getDescriptor());
        checkCapacity(obj, iDecodeCollectionSize);
        return iDecodeCollectionSize;
    }

    public static /* synthetic */ void readElement$default(AbstractCollectionSerializer abstractCollectionSerializer, CompositeDecoder compositeDecoder, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        abstractCollectionSerializer.readElement(compositeDecoder, i10, obj, z10);
    }

    protected abstract Object builder();

    protected abstract int builderSize(Object obj);

    protected abstract void checkCapacity(Object obj, int i10);

    protected abstract Iterator collectionIterator(Object obj);

    protected abstract int collectionSize(Object obj);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    public Collection deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return merge(decoder, null);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public abstract /* synthetic */ SerialDescriptor getDescriptor();

    public final Collection merge(@NotNull Decoder decoder, @Nullable Collection collection) {
        Object objBuilder;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (collection == null || (objBuilder = toBuilder(collection)) == null) {
            objBuilder = builder();
        }
        int iBuilderSize = builderSize(objBuilder);
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(getDescriptor());
        if (!compositeDecoderBeginStructure.decodeSequentially()) {
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                readElement$default(this, compositeDecoderBeginStructure, iBuilderSize + iDecodeElementIndex, objBuilder, false, 8, null);
            }
        } else {
            readAll(compositeDecoderBeginStructure, objBuilder, iBuilderSize, a(compositeDecoderBeginStructure, objBuilder));
        }
        compositeDecoderBeginStructure.endStructure(getDescriptor());
        return (Collection) toResult(objBuilder);
    }

    protected abstract void readAll(CompositeDecoder compositeDecoder, Object obj, int i10, int i11);

    protected abstract void readElement(CompositeDecoder compositeDecoder, int i10, Object obj, boolean z10);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public abstract void serialize(@NotNull Encoder encoder, Collection collection);

    protected abstract Object toBuilder(Object obj);

    protected abstract Object toResult(Object obj);

    private AbstractCollectionSerializer() {
    }
}
