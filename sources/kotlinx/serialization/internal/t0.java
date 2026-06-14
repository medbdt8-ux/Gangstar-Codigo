package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class t0 extends v0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(@NotNull SerialDescriptor elementDesc) {
        super(elementDesc, null);
        Intrinsics.checkNotNullParameter(elementDesc, "elementDesc");
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public /* bridge */ /* synthetic */ List getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getSerialName() {
        return "kotlin.collections.LinkedHashSet";
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isInline() {
        return super.isInline();
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isNullable() {
        return super.isNullable();
    }
}
