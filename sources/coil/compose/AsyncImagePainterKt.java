package coil.compose;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.InspectionModeKt;
import coil.ImageLoader;
import coil.request.ImageRequest;
import coil.size.Dimensions;
import coil.size.a;
import coil.transition.TransitionTarget;
import kotlin.KotlinNothingValueException;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AsyncImagePainterKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f5388a = new a();

    public static final class a implements TransitionTarget {
        a() {
        }

        @Override // coil.transition.TransitionTarget
        @Nullable
        public Drawable getDrawable() {
            return null;
        }

        @Override // coil.transition.TransitionTarget
        public /* bridge */ /* synthetic */ View getView() {
            return (View) m4407getView();
        }

        @Override // coil.transition.TransitionTarget, coil.target.Target
        @MainThread
        public void onError(@Nullable Drawable drawable) {
            TransitionTarget.DefaultImpls.onError(this, drawable);
        }

        @Override // coil.transition.TransitionTarget, coil.target.Target
        @MainThread
        public void onStart(@Nullable Drawable drawable) {
            TransitionTarget.DefaultImpls.onStart(this, drawable);
        }

        @Override // coil.transition.TransitionTarget, coil.target.Target
        @MainThread
        public void onSuccess(@NotNull Drawable drawable) {
            TransitionTarget.DefaultImpls.onSuccess(this, drawable);
        }

        @NotNull
        /* JADX INFO: renamed from: getView, reason: collision with other method in class */
        public Void m4407getView() {
            throw new UnsupportedOperationException();
        }
    }

    private static final boolean a(long j10) {
        return ((double) Size.m1664getWidthimpl(j10)) >= 0.5d && ((double) Size.m1661getHeightimpl(j10)) >= 0.5d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final coil.size.Size b(long j10) {
        if (j10 == Size.Companion.m1672getUnspecifiedNHjbRc()) {
            return coil.size.Size.f5813d;
        }
        if (!a(j10)) {
            return null;
        }
        float fM1664getWidthimpl = Size.m1664getWidthimpl(j10);
        coil.size.a aVarDimension = (Float.isInfinite(fM1664getWidthimpl) || Float.isNaN(fM1664getWidthimpl)) ? a.b.f5821a : Dimensions.Dimension(kotlin.math.b.roundToInt(Size.m1664getWidthimpl(j10)));
        float fM1661getHeightimpl = Size.m1661getHeightimpl(j10);
        return new coil.size.Size(aVarDimension, (Float.isInfinite(fM1661getHeightimpl) || Float.isNaN(fM1661getHeightimpl)) ? a.b.f5821a : Dimensions.Dimension(kotlin.math.b.roundToInt(Size.m1661getHeightimpl(j10))));
    }

    private static final Void c(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    static /* synthetic */ Void d(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return c(str, str2);
    }

    private static final void e(ImageRequest imageRequest) {
        Object data = imageRequest.getData();
        if (data instanceof ImageRequest.Builder) {
            c("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (data instanceof ImageBitmap) {
            d("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof ImageVector) {
            d("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof Painter) {
            d("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (imageRequest.getTarget() != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: rememberAsyncImagePainter-3HmZ8SU, reason: not valid java name */
    public static final AsyncImagePainter m4405rememberAsyncImagePainter3HmZ8SU(@Nullable Object obj, @NotNull ImageLoader imageLoader, @Nullable Painter painter, @Nullable Painter painter2, @Nullable Painter painter3, @Nullable l lVar, @Nullable l lVar2, @Nullable l lVar3, @Nullable ContentScale contentScale, int i10, @Nullable Composer composer, int i11, int i12) {
        composer.startReplaceableGroup(2140758544);
        Painter painter4 = (i12 & 4) != 0 ? null : painter;
        Painter painter5 = (i12 & 8) != 0 ? null : painter2;
        Painter painter6 = (i12 & 16) != 0 ? painter5 : painter3;
        l lVar4 = (i12 & 32) != 0 ? null : lVar;
        l lVar5 = (i12 & 64) != 0 ? null : lVar2;
        l lVar6 = (i12 & 128) == 0 ? lVar3 : null;
        ContentScale fit = (i12 & 256) != 0 ? ContentScale.Companion.getFit() : contentScale;
        int iM2327getDefaultFilterQualityfv9h1I = (i12 & 512) != 0 ? DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I() : i10;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2140758544, i11, -1, "coil.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:86)");
        }
        int i13 = i11 >> 12;
        AsyncImagePainter asyncImagePainterM4406rememberAsyncImagePainter5jETZwI = m4406rememberAsyncImagePainter5jETZwI(obj, imageLoader, UtilsKt.transformOf(painter4, painter5, painter6), UtilsKt.onStateOf(lVar4, lVar5, lVar6), fit, iM2327getDefaultFilterQualityfv9h1I, composer, (57344 & i13) | 72 | (i13 & 458752), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return asyncImagePainterM4406rememberAsyncImagePainter5jETZwI;
    }

    @Composable
    @NotNull
    /* JADX INFO: renamed from: rememberAsyncImagePainter-5jETZwI, reason: not valid java name */
    public static final AsyncImagePainter m4406rememberAsyncImagePainter5jETZwI(@Nullable Object obj, @NotNull ImageLoader imageLoader, @Nullable l lVar, @Nullable l lVar2, @Nullable ContentScale contentScale, int i10, @Nullable Composer composer, int i11, int i12) {
        composer.startReplaceableGroup(-2020614074);
        if ((i12 & 4) != 0) {
            lVar = AsyncImagePainter.f5359q.getDefaultTransform();
        }
        if ((i12 & 8) != 0) {
            lVar2 = null;
        }
        if ((i12 & 16) != 0) {
            contentScale = ContentScale.Companion.getFit();
        }
        if ((i12 & 32) != 0) {
            i10 = DrawScope.Companion.m2327getDefaultFilterQualityfv9h1I();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2020614074, i11, -1, "coil.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:131)");
        }
        ImageRequest imageRequestRequestOf = UtilsKt.requestOf(obj, composer, 8);
        e(imageRequestRequestOf);
        composer.startReplaceableGroup(-492369756);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new AsyncImagePainter(imageRequestRequestOf, imageLoader);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        AsyncImagePainter asyncImagePainter = (AsyncImagePainter) objRememberedValue;
        asyncImagePainter.setTransform$coil_compose_base_release(lVar);
        asyncImagePainter.setOnState$coil_compose_base_release(lVar2);
        asyncImagePainter.setContentScale$coil_compose_base_release(contentScale);
        asyncImagePainter.m4403setFilterQualityvDHp3xo$coil_compose_base_release(i10);
        asyncImagePainter.setPreview$coil_compose_base_release(((Boolean) composer.consume(InspectionModeKt.getLocalInspectionMode())).booleanValue());
        asyncImagePainter.setImageLoader$coil_compose_base_release(imageLoader);
        asyncImagePainter.setRequest$coil_compose_base_release(imageRequestRequestOf);
        asyncImagePainter.onRemembered();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return asyncImagePainter;
    }
}
