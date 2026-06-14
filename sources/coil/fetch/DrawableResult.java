package coil.fetch;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DrawableResult extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f5542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataSource f5544c;

    public DrawableResult(@NotNull Drawable drawable, boolean z10, @NotNull DataSource dataSource) {
        super(null);
        this.f5542a = drawable;
        this.f5543b = z10;
        this.f5544c = dataSource;
    }

    public static /* synthetic */ DrawableResult copy$default(DrawableResult drawableResult, Drawable drawable, boolean z10, DataSource dataSource, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = drawableResult.f5542a;
        }
        if ((i10 & 2) != 0) {
            z10 = drawableResult.f5543b;
        }
        if ((i10 & 4) != 0) {
            dataSource = drawableResult.f5544c;
        }
        return drawableResult.copy(drawable, z10, dataSource);
    }

    @NotNull
    public final DrawableResult copy(@NotNull Drawable drawable, boolean z10, @NotNull DataSource dataSource) {
        return new DrawableResult(drawable, z10, dataSource);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DrawableResult) {
            DrawableResult drawableResult = (DrawableResult) obj;
            if (Intrinsics.areEqual(this.f5542a, drawableResult.f5542a) && this.f5543b == drawableResult.f5543b && this.f5544c == drawableResult.f5544c) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final DataSource getDataSource() {
        return this.f5544c;
    }

    @NotNull
    public final Drawable getDrawable() {
        return this.f5542a;
    }

    public int hashCode() {
        return (((this.f5542a.hashCode() * 31) + Boolean.hashCode(this.f5543b)) * 31) + this.f5544c.hashCode();
    }

    public final boolean isSampled() {
        return this.f5543b;
    }
}
