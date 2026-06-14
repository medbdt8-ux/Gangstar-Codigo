package g0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bumptech.glide.request.e f54822a;

    @Override // g0.i
    @Nullable
    public com.bumptech.glide.request.e getRequest() {
        return this.f54822a;
    }

    @Override // g0.i
    public abstract /* synthetic */ void getSize(@NonNull h hVar);

    @Override // g0.i
    public abstract /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar);

    @Override // g0.i
    public abstract /* synthetic */ void removeCallback(@NonNull h hVar);

    @Override // g0.i
    public void setRequest(@Nullable com.bumptech.glide.request.e eVar) {
        this.f54822a = eVar;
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
    public void onLoadCleared(@Nullable Drawable drawable) {
    }

    @Override // g0.i
    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    @Override // g0.i
    public void onLoadStarted(@Nullable Drawable drawable) {
    }
}
