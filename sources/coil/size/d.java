package coil.size;

import android.view.View;
import coil.size.ViewSizeResolver;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements ViewSizeResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f5824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5825b;

    public d(@NotNull View view, boolean z10) {
        this.f5824a = view;
        this.f5825b = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Intrinsics.areEqual(getView(), dVar.getView()) && getSubtractPadding() == dVar.getSubtractPadding()) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.size.ViewSizeResolver
    public boolean getSubtractPadding() {
        return this.f5825b;
    }

    @Override // coil.size.ViewSizeResolver
    @NotNull
    public View getView() {
        return this.f5824a;
    }

    public int hashCode() {
        return (getView().hashCode() * 31) + Boolean.hashCode(getSubtractPadding());
    }

    @Override // coil.size.ViewSizeResolver, coil.size.e
    @Nullable
    public Object size(@NotNull jc.c<? super Size> cVar) {
        return ViewSizeResolver.DefaultImpls.size(this, cVar);
    }
}
