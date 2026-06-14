package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class f1 extends h2 {
    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeSerializableValue(@NotNull kotlinx.serialization.o oVar, Object obj) {
        super.encodeSerializableValue(oVar, obj);
    }

    protected String h(String parentName, String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        if (parentName.length() == 0) {
            return childName;
        }
        return parentName + '.' + childName;
    }

    protected String i(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return descriptor.getElementName(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.h2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final String getTag(SerialDescriptor serialDescriptor, int i10) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return k(i(serialDescriptor, i10));
    }

    protected final String k(String nestedName) {
        Intrinsics.checkNotNullParameter(nestedName, "nestedName");
        String str = (String) e();
        if (str == null) {
            str = "";
        }
        return h(str, nestedName);
    }

    @Override // kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.CompositeEncoder
    public /* bridge */ /* synthetic */ boolean shouldEncodeElementDefault(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.shouldEncodeElementDefault(serialDescriptor, i10);
    }
}
