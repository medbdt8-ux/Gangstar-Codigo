package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.ImageLoader;
import coil.request.ImageRequest;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ImagePainterKt {
    public static /* synthetic */ void ImagePainter$annotations() {
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull ImageLoader imageLoader, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(699722038);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(obj, imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull ImageLoader imageLoader, @NotNull p pVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-1913684348);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(obj, imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull ImageLoader imageLoader, @NotNull l lVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(1750824323);
        ImageRequest.Builder builderData = new ImageRequest.Builder((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(obj);
        lVar.invoke(builderData);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(builderData.build(), imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull ImageLoader imageLoader, @NotNull p pVar, @NotNull l lVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-976338607);
        ImageRequest.Builder builderData = new ImageRequest.Builder((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(obj);
        lVar.invoke(builderData);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(builderData.build(), imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@NotNull ImageRequest imageRequest, @NotNull ImageLoader imageLoader, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-2028135656);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(imageRequest, imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@NotNull ImageRequest imageRequest, @NotNull ImageLoader imageLoader, @NotNull p pVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-2123088410);
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = AsyncImagePainterKt.m4406rememberAsyncImagePainter5jETZwI(imageRequest, imageLoader, null, null, null, 0, composer, 72, 60);
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }
}
