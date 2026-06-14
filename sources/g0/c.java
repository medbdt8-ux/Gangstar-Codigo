package g0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements i {
    private final int height;

    @Nullable
    private com.bumptech.glide.request.e request;
    private final int width;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // g0.i
    @Nullable
    public final com.bumptech.glide.request.e getRequest() {
        return this.request;
    }

    @Override // g0.i
    public final void getSize(@NonNull h hVar) {
        hVar.onSizeReady(this.width, this.height);
    }

    @Override // g0.i
    public abstract /* synthetic */ void onLoadCleared(@Nullable Drawable drawable);

    @Override // g0.i
    public abstract /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar);

    @Override // g0.i
    public final void setRequest(@Nullable com.bumptech.glide.request.e eVar) {
        this.request = eVar;
    }

    public c(int i10, int i11) {
        if (Util.isValidDimensions(i10, i11)) {
            this.width = i10;
            this.height = i11;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i10 + " and height: " + i11);
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // g0.i, com.bumptech.glide.manager.m
    public void onStop() {
    }

    @Override // g0.i
    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    @Override // g0.i
    public void onLoadStarted(@Nullable Drawable drawable) {
    }

    @Override // g0.i
    public final void removeCallback(@NonNull h hVar) {
    }
}
