package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b1 extends AbstractCollectionSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KSerializer f79288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KSerializer f79289b;

    public /* synthetic */ b1(KSerializer kSerializer, KSerializer kSerializer2, kotlin.jvm.internal.l lVar) {
        this(kSerializer, kSerializer2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void readAll(CompositeDecoder decoder, Map builder, int i10, int i11) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        kotlin.ranges.g gVarStep = kotlin.ranges.m.step(kotlin.ranges.m.until(0, i11 * 2), 2);
        int first = gVarStep.getFirst();
        int last = gVarStep.getLast();
        int step = gVarStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            readElement(decoder, i10 + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void readElement(CompositeDecoder decoder, int i10, Map builder, boolean z10) {
        int iDecodeElementIndex;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Object objDecodeSerializableElement$default = CompositeDecoder.decodeSerializableElement$default(decoder, getDescriptor(), i10, this.f79288a, null, 8, null);
        if (z10) {
            iDecodeElementIndex = decoder.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iDecodeElementIndex).toString());
            }
        } else {
            iDecodeElementIndex = i10 + 1;
        }
        int i11 = iDecodeElementIndex;
        builder.put(objDecodeSerializableElement$default, (!builder.containsKey(objDecodeSerializableElement$default) || (this.f79289b.getDescriptor().getKind() instanceof cd.b)) ? CompositeDecoder.decodeSerializableElement$default(decoder, getDescriptor(), i11, this.f79289b, null, 8, null) : decoder.decodeSerializableElement(getDescriptor(), i11, this.f79289b, kotlin.collections.o0.getValue(builder, objDecodeSerializableElement$default)));
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public abstract SerialDescriptor getDescriptor();

    @NotNull
    public final KSerializer getKeySerializer() {
        return this.f79288a;
    }

    @NotNull
    public final KSerializer getValueSerializer() {
        return this.f79289b;
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iCollectionSize = collectionSize(obj);
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginCollection = encoder.beginCollection(descriptor, iCollectionSize);
        Iterator itCollectionIterator = collectionIterator(obj);
        int i10 = 0;
        while (itCollectionIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) itCollectionIterator.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            compositeEncoderBeginCollection.encodeSerializableElement(getDescriptor(), i10, getKeySerializer(), key);
            i10 += 2;
            compositeEncoderBeginCollection.encodeSerializableElement(getDescriptor(), i11, getValueSerializer(), value);
        }
        compositeEncoderBeginCollection.endStructure(descriptor);
    }

    private b1(KSerializer kSerializer, KSerializer kSerializer2) {
        super(null);
        this.f79288a = kSerializer;
        this.f79289b = kSerializer2;
    }
}
