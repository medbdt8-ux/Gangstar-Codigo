package androidx.compose.ui.text.font;

import androidx.compose.ui.text.ExperimentalTextApi;
import androidx.compose.ui.text.font.AsyncTypefaceCache;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.m;
import oc.l;

/* JADX INFO: loaded from: classes.dex */
public final class FontListFontFamilyTypefaceAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    @ExperimentalTextApi
    public static final Pair<List<Font>, Object> firstImmediatelyAvailable(List<? extends Font> list, TypefaceRequest typefaceRequest, AsyncTypefaceCache asyncTypefaceCache, PlatformFontLoader platformFontLoader, l lVar) {
        Object objLoadBlocking;
        Font font;
        Object objM8231constructorimpl;
        Font font2;
        int size = list.size();
        List listMutableListOf = null;
        for (int i10 = 0; i10 < size; i10++) {
            Font font3 = list.get(i10);
            int iMo3740getLoadingStrategyPKNRLFQ = font3.mo3740getLoadingStrategyPKNRLFQ();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.Companion;
            if (FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3783getBlockingPKNRLFQ())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font3, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key);
                        }
                        if (asyncTypefaceResult != null) {
                            objLoadBlocking = asyncTypefaceResult.m3758unboximpl();
                            font = font3;
                        } else {
                            m mVar = m.f77947a;
                            try {
                                objLoadBlocking = platformFontLoader.loadBlocking(font3);
                                font = font3;
                                AsyncTypefaceCache.put$default(asyncTypefaceCache, font3, platformFontLoader, objLoadBlocking, false, 8, null);
                            } catch (Exception e10) {
                                throw new IllegalStateException("Unable to load font " + font3, e10);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objLoadBlocking != null) {
                    return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m3810synthesizeTypefaceFxwP2eA(typefaceRequest.m3832getFontSynthesisGVVA2EU(), objLoadBlocking, font, typefaceRequest.getFontWeight(), typefaceRequest.m3831getFontStyle_LCdwA()));
                }
                throw new IllegalStateException("Unable to load font " + font);
            }
            if (FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3784getOptionalLocalPKNRLFQ())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font3, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.get(key2);
                        if (asyncTypefaceResult2 == null) {
                            asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.get(key2);
                        }
                        if (asyncTypefaceResult2 != null) {
                            objM8231constructorimpl = asyncTypefaceResult2.m3758unboximpl();
                            font2 = font3;
                        } else {
                            m mVar2 = m.f77947a;
                            try {
                                Result.a aVar = Result.f77513a;
                                objM8231constructorimpl = Result.m8231constructorimpl(platformFontLoader.loadBlocking(font3));
                            } catch (Throwable th2) {
                                Result.a aVar2 = Result.f77513a;
                                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
                                objM8231constructorimpl = null;
                            }
                            font2 = font3;
                            AsyncTypefaceCache.put$default(asyncTypefaceCache, font3, platformFontLoader, objM8231constructorimpl, false, 8, null);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objM8231constructorimpl != null) {
                    return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m3810synthesizeTypefaceFxwP2eA(typefaceRequest.m3832getFontSynthesisGVVA2EU(), objM8231constructorimpl, font2, typefaceRequest.getFontWeight(), typefaceRequest.m3831getFontStyle_LCdwA()));
                }
            } else {
                if (!FontLoadingStrategy.m3778equalsimpl0(iMo3740getLoadingStrategyPKNRLFQ, companion.m3782getAsyncPKNRLFQ())) {
                    throw new IllegalStateException("Unknown font type " + font3);
                }
                AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultM3750get1ASDuI8 = asyncTypefaceCache.m3750get1ASDuI8(font3, platformFontLoader);
                if (asyncTypefaceResultM3750get1ASDuI8 != null) {
                    if (!AsyncTypefaceCache.AsyncTypefaceResult.m3756isPermanentFailureimpl(asyncTypefaceResultM3750get1ASDuI8.m3758unboximpl()) && asyncTypefaceResultM3750get1ASDuI8.m3758unboximpl() != null) {
                        return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.m3810synthesizeTypefaceFxwP2eA(typefaceRequest.m3832getFontSynthesisGVVA2EU(), asyncTypefaceResultM3750get1ASDuI8.m3758unboximpl(), font3, typefaceRequest.getFontWeight(), typefaceRequest.m3831getFontStyle_LCdwA()));
                    }
                } else if (listMutableListOf == null) {
                    listMutableListOf = b0.mutableListOf(font3);
                } else {
                    listMutableListOf.add(font3);
                }
            }
        }
        return TuplesKt.to(listMutableListOf, lVar.invoke(typefaceRequest));
    }
}
