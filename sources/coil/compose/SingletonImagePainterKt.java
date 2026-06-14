package coil.compose;

import android.content.Context;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.request.ImageRequest;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SingletonImagePainterKt {
    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(1998134191);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(obj, null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull p pVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(2090701729);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(obj, null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull l lVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(309201794);
        ImageRequest.Builder builderData = new ImageRequest.Builder((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(obj);
        lVar.invoke(builderData);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(builderData.build(), null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@Nullable Object obj, @NotNull p pVar, @NotNull l lVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(305839348);
        ImageRequest.Builder builderData = new ImageRequest.Builder((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).data(obj);
        lVar.invoke(builderData);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(builderData.build(), null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@NotNull ImageRequest imageRequest, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(2091320589);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(imageRequest, null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }

    @Composable
    @NotNull
    public static final AsyncImagePainter rememberImagePainter(@NotNull ImageRequest imageRequest, @NotNull p pVar, @Nullable Composer composer, int i10) {
        composer.startReplaceableGroup(-2003443841);
        AsyncImagePainter asyncImagePainterM4423rememberAsyncImagePainter19ie5dc = SingletonAsyncImagePainterKt.m4423rememberAsyncImagePainter19ie5dc(imageRequest, null, null, null, 0, composer, 8, 30);
        composer.endReplaceableGroup();
        return asyncImagePainterM4423rememberAsyncImagePainter19ie5dc;
    }
}
