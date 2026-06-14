package coil.compose;

import androidx.compose.runtime.ProvidableCompositionLocal;
import coil.ImageLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class LocalImageLoaderKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProvidableCompositionLocal f5402a = ImageLoaderProvidableCompositionLocal.m4414constructorimpl$default(null, 1, null);

    @NotNull
    public static final ProvidableCompositionLocal<ImageLoader> getLocalImageLoader() {
        return f5402a;
    }

    public static /* synthetic */ void getLocalImageLoader$annotations() {
    }
}
