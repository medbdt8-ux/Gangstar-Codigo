package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class v0 implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SerialDescriptor f79404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79405b;

    public /* synthetic */ v0(SerialDescriptor serialDescriptor, kotlin.jvm.internal.l lVar) {
        this(serialDescriptor);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.areEqual(this.f79404a, v0Var.f79404a) && Intrinsics.areEqual(getSerialName(), v0Var.getSerialName());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public /* bridge */ /* synthetic */ List getAnnotations() {
        return super.getAnnotations();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        if (i10 >= 0) {
            return kotlin.collections.b0.emptyList();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @NotNull
    public final SerialDescriptor getElementDescriptor() {
        return this.f79404a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = kotlin.text.j.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public String getElementName(int i10) {
        return String.valueOf(i10);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public int getElementsCount() {
        return this.f79405b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public cd.g getKind() {
        return b.C1073b.f79242a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public abstract /* synthetic */ String getSerialName();

    public int hashCode() {
        return (this.f79404a.hashCode() * 31) + getSerialName().hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean isElementOptional(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isInline() {
        return super.isInline();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public /* bridge */ /* synthetic */ boolean isNullable() {
        return super.isNullable();
    }

    @NotNull
    public String toString() {
        return getSerialName() + '(' + this.f79404a + ')';
    }

    private v0(SerialDescriptor serialDescriptor) {
        this.f79404a = serialDescriptor;
        this.f79405b = 1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @NotNull
    public SerialDescriptor getElementDescriptor(int i10) {
        if (i10 >= 0) {
            return this.f79404a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }
}
