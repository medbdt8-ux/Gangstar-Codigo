package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class u1 extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f79400c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(@NotNull SerialDescriptor primitive) {
        super(primitive, null);
        Intrinsics.checkNotNullParameter(primitive, "primitive");
        this.f79400c = primitive.getSerialName() + "Array";
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public /* bridge */ /* synthetic */ List getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kotlinx.serialization.internal.v0, kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getSerialName() {
        return this.f79400c;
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
