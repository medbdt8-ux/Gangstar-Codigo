package coil.size;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f5823a;

    public c(@NotNull Size size) {
        this.f5823a = size;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f5823a, ((c) obj).f5823a);
    }

    public int hashCode() {
        return this.f5823a.hashCode();
    }

    @Override // coil.size.e
    @Nullable
    public Object size(@NotNull jc.c<? super Size> cVar) {
        return this.f5823a;
    }
}
