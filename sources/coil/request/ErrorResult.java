package coil.request;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorResult extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f5675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageRequest f5676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f5677c;

    public ErrorResult(@Nullable Drawable drawable, @NotNull ImageRequest imageRequest, @NotNull Throwable th) {
        super(null);
        this.f5675a = drawable;
        this.f5676b = imageRequest;
        this.f5677c = th;
    }

    public static /* synthetic */ ErrorResult copy$default(ErrorResult errorResult, Drawable drawable, ImageRequest imageRequest, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = errorResult.getDrawable();
        }
        if ((i10 & 2) != 0) {
            imageRequest = errorResult.getRequest();
        }
        if ((i10 & 4) != 0) {
            th = errorResult.f5677c;
        }
        return errorResult.copy(drawable, imageRequest, th);
    }

    @NotNull
    public final ErrorResult copy(@Nullable Drawable drawable, @NotNull ImageRequest imageRequest, @NotNull Throwable th) {
        return new ErrorResult(drawable, imageRequest, th);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ErrorResult) {
            ErrorResult errorResult = (ErrorResult) obj;
            if (Intrinsics.areEqual(getDrawable(), errorResult.getDrawable()) && Intrinsics.areEqual(getRequest(), errorResult.getRequest()) && Intrinsics.areEqual(this.f5677c, errorResult.f5677c)) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.request.d
    @Nullable
    public Drawable getDrawable() {
        return this.f5675a;
    }

    @Override // coil.request.d
    @NotNull
    public ImageRequest getRequest() {
        return this.f5676b;
    }

    @NotNull
    public final Throwable getThrowable() {
        return this.f5677c;
    }

    public int hashCode() {
        Drawable drawable = getDrawable();
        return ((((drawable != null ? drawable.hashCode() : 0) * 31) + getRequest().hashCode()) * 31) + this.f5677c.hashCode();
    }
}
