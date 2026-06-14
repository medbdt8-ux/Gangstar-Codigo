package coil.decode;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DecodeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f5458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5459b;

    public DecodeResult(@NotNull Drawable drawable, boolean z10) {
        this.f5458a = drawable;
        this.f5459b = z10;
    }

    public static /* synthetic */ DecodeResult copy$default(DecodeResult decodeResult, Drawable drawable, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = decodeResult.f5458a;
        }
        if ((i10 & 2) != 0) {
            z10 = decodeResult.f5459b;
        }
        return decodeResult.copy(drawable, z10);
    }

    @NotNull
    public final DecodeResult copy(@NotNull Drawable drawable, boolean z10) {
        return new DecodeResult(drawable, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DecodeResult) {
            DecodeResult decodeResult = (DecodeResult) obj;
            if (Intrinsics.areEqual(this.f5458a, decodeResult.f5458a) && this.f5459b == decodeResult.f5459b) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Drawable getDrawable() {
        return this.f5458a;
    }

    public int hashCode() {
        return (this.f5458a.hashCode() * 31) + Boolean.hashCode(this.f5459b);
    }

    public final boolean isSampled() {
        return this.f5459b;
    }
}
