package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.AndroidFont;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidFontLoader implements PlatformFontLoader {

    @Nullable
    private final Object cacheKey;
    private final Context context;

    public AndroidFontLoader(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    @Nullable
    public Object awaitLoad(@NotNull Font font, @NotNull jc.c<? super android.graphics.Typeface> cVar) {
        if (font instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) font;
            AndroidFont.TypefaceLoader typefaceLoader = androidFont.getTypefaceLoader();
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return typefaceLoader.awaitLoad(context, androidFont, cVar);
        }
        if (font instanceof ResourceFont) {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            Object objLoadAsync = AndroidFontLoader_androidKt.loadAsync((ResourceFont) font, context2, cVar);
            return objLoadAsync == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objLoadAsync : (android.graphics.Typeface) objLoadAsync;
        }
        throw new IllegalArgumentException("Unknown font type: " + font);
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    @Nullable
    public Object getCacheKey() {
        return this.cacheKey;
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    @Nullable
    public android.graphics.Typeface loadBlocking(@NotNull Font font) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(font, "font");
        if (font instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) font;
            AndroidFont.TypefaceLoader typefaceLoader = androidFont.getTypefaceLoader();
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return typefaceLoader.loadBlocking(context, androidFont);
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        int iMo3740getLoadingStrategyPKNRLFQ = font.mo3740getLoadingStrategyPKNRLFQ();
        FontLoadingStrategy.Companion companion = FontLoadingStrategy.Companion;
        if (FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3783getBlockingPKNRLFQ())) {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            return AndroidFontLoader_androidKt.load((ResourceFont) font, context2);
        }
        if (!FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3784getOptionalLocalPKNRLFQ())) {
            if (FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3782getAsyncPKNRLFQ())) {
                throw new UnsupportedOperationException("Unsupported Async font load path");
            }
            throw new IllegalArgumentException("Unknown loading type " + ((Object) FontLoadingStrategy.m3780toStringimpl(font.mo3740getLoadingStrategyPKNRLFQ())));
        }
        try {
            Result.a aVar = Result.f77513a;
            Context context3 = this.context;
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            objM8231constructorimpl = Result.m8231constructorimpl(AndroidFontLoader_androidKt.load((ResourceFont) font, context3));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (android.graphics.Typeface) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }
}
