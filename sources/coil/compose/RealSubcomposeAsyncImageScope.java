package coil.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class RealSubcomposeAsyncImageScope implements b, BoxScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BoxScope f5403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AsyncImagePainter f5404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Alignment f5406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentScale f5407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f5408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ColorFilter f5409g;

    public RealSubcomposeAsyncImageScope(@NotNull BoxScope boxScope, @NotNull AsyncImagePainter asyncImagePainter, @Nullable String str, @NotNull Alignment alignment, @NotNull ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter) {
        this.f5403a = boxScope;
        this.f5404b = asyncImagePainter;
        this.f5405c = str;
        this.f5406d = alignment;
        this.f5407e = contentScale;
        this.f5408f = f10;
        this.f5409g = colorFilter;
    }

    public static /* synthetic */ RealSubcomposeAsyncImageScope copy$default(RealSubcomposeAsyncImageScope realSubcomposeAsyncImageScope, BoxScope boxScope, AsyncImagePainter asyncImagePainter, String str, Alignment alignment, ContentScale contentScale, float f10, ColorFilter colorFilter, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            boxScope = realSubcomposeAsyncImageScope.f5403a;
        }
        if ((i10 & 2) != 0) {
            asyncImagePainter = realSubcomposeAsyncImageScope.getPainter();
        }
        AsyncImagePainter asyncImagePainter2 = asyncImagePainter;
        if ((i10 & 4) != 0) {
            str = realSubcomposeAsyncImageScope.getContentDescription();
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            alignment = realSubcomposeAsyncImageScope.getAlignment();
        }
        Alignment alignment2 = alignment;
        if ((i10 & 16) != 0) {
            contentScale = realSubcomposeAsyncImageScope.getContentScale();
        }
        ContentScale contentScale2 = contentScale;
        if ((i10 & 32) != 0) {
            f10 = realSubcomposeAsyncImageScope.getAlpha();
        }
        float f11 = f10;
        if ((i10 & 64) != 0) {
            colorFilter = realSubcomposeAsyncImageScope.getColorFilter();
        }
        return realSubcomposeAsyncImageScope.copy(boxScope, asyncImagePainter2, str2, alignment2, contentScale2, f11, colorFilter);
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    @Stable
    @NotNull
    public Modifier align(@NotNull Modifier modifier, @NotNull Alignment alignment) {
        return this.f5403a.align(modifier, alignment);
    }

    @NotNull
    public final AsyncImagePainter component2() {
        return getPainter();
    }

    @Nullable
    public final String component3() {
        return getContentDescription();
    }

    @NotNull
    public final Alignment component4() {
        return getAlignment();
    }

    @NotNull
    public final ContentScale component5() {
        return getContentScale();
    }

    public final float component6() {
        return getAlpha();
    }

    @Nullable
    public final ColorFilter component7() {
        return getColorFilter();
    }

    @NotNull
    public final RealSubcomposeAsyncImageScope copy(@NotNull BoxScope boxScope, @NotNull AsyncImagePainter asyncImagePainter, @Nullable String str, @NotNull Alignment alignment, @NotNull ContentScale contentScale, float f10, @Nullable ColorFilter colorFilter) {
        return new RealSubcomposeAsyncImageScope(boxScope, asyncImagePainter, str, alignment, contentScale, f10, colorFilter);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealSubcomposeAsyncImageScope)) {
            return false;
        }
        RealSubcomposeAsyncImageScope realSubcomposeAsyncImageScope = (RealSubcomposeAsyncImageScope) obj;
        return Intrinsics.areEqual(this.f5403a, realSubcomposeAsyncImageScope.f5403a) && Intrinsics.areEqual(getPainter(), realSubcomposeAsyncImageScope.getPainter()) && Intrinsics.areEqual(getContentDescription(), realSubcomposeAsyncImageScope.getContentDescription()) && Intrinsics.areEqual(getAlignment(), realSubcomposeAsyncImageScope.getAlignment()) && Intrinsics.areEqual(getContentScale(), realSubcomposeAsyncImageScope.getContentScale()) && Intrinsics.areEqual((Object) Float.valueOf(getAlpha()), (Object) Float.valueOf(realSubcomposeAsyncImageScope.getAlpha())) && Intrinsics.areEqual(getColorFilter(), realSubcomposeAsyncImageScope.getColorFilter());
    }

    @Override // coil.compose.b
    @NotNull
    public Alignment getAlignment() {
        return this.f5406d;
    }

    @Override // coil.compose.b
    public float getAlpha() {
        return this.f5408f;
    }

    @Override // coil.compose.b
    @Nullable
    public ColorFilter getColorFilter() {
        return this.f5409g;
    }

    @Override // coil.compose.b
    @Nullable
    public String getContentDescription() {
        return this.f5405c;
    }

    @Override // coil.compose.b
    @NotNull
    public ContentScale getContentScale() {
        return this.f5407e;
    }

    @Override // coil.compose.b
    @NotNull
    public AsyncImagePainter getPainter() {
        return this.f5404b;
    }

    public int hashCode() {
        return (((((((((((this.f5403a.hashCode() * 31) + getPainter().hashCode()) * 31) + (getContentDescription() == null ? 0 : getContentDescription().hashCode())) * 31) + getAlignment().hashCode()) * 31) + getContentScale().hashCode()) * 31) + Float.hashCode(getAlpha())) * 31) + (getColorFilter() != null ? getColorFilter().hashCode() : 0);
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    @Stable
    @NotNull
    public Modifier matchParentSize(@NotNull Modifier modifier) {
        return this.f5403a.matchParentSize(modifier);
    }

    @NotNull
    public String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.f5403a + ", painter=" + getPainter() + ", contentDescription=" + getContentDescription() + ", alignment=" + getAlignment() + ", contentScale=" + getContentScale() + ", alpha=" + getAlpha() + ", colorFilter=" + getColorFilter() + ')';
    }
}
