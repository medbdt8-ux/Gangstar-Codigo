package g0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.m;

/* JADX INFO: loaded from: classes.dex */
public interface i extends m {
    @Nullable
    com.bumptech.glide.request.e getRequest();

    void getSize(@NonNull h hVar);

    @Override // com.bumptech.glide.manager.m
    /* synthetic */ void onDestroy();

    void onLoadCleared(@Nullable Drawable drawable);

    void onLoadFailed(@Nullable Drawable drawable);

    void onLoadStarted(@Nullable Drawable drawable);

    void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar);

    @Override // com.bumptech.glide.manager.m
    /* synthetic */ void onStart();

    @Override // com.bumptech.glide.manager.m
    /* synthetic */ void onStop();

    void removeCallback(@NonNull h hVar);

    void setRequest(@Nullable com.bumptech.glide.request.e eVar);
}
