package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e1 extends g2 {
    @Override // kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public abstract /* synthetic */ int decodeElementIndex(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    @Override // kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.Decoder
    public /* bridge */ /* synthetic */ Object decodeSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeSerializableValue(dVar);
    }

    protected String k(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        if (parentName.length() == 0) {
            return childName;
        }
        return parentName + '.' + childName;
    }

    protected String l(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.getElementName(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.g2
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final String getTag(SerialDescriptor serialDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return n(l(serialDescriptor, i10));
    }

    protected final String n(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) g();
        if (str == null) {
            str = "";
        }
        return k(str, nestedName);
    }

    protected final String o() {
        return getTagStack$kotlinx_serialization_core().isEmpty() ? "$" : kotlin.collections.b0.joinToString$default(getTagStack$kotlinx_serialization_core(), ".", "$.", null, 0, null, null, 60, null);
    }
}
