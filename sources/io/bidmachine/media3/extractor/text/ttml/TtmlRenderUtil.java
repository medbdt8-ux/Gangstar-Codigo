package io.bidmachine.media3.extractor.text.ttml;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.text.RubySpan;
import io.bidmachine.media3.common.text.SpanUtil;
import io.bidmachine.media3.common.text.TextEmphasisSpan;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class TtmlRenderUtil {
    static String a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    public static void applyStylesToSpan(Spannable spannable, int i10, int i11, d dVar, @Nullable TtmlNode ttmlNode, Map<String, d> map, int i12) {
        TtmlNode ttmlNodeD;
        d dVarResolveStyle;
        int i13;
        if (dVar.getStyle() != -1) {
            spannable.setSpan(new StyleSpan(dVar.getStyle()), i10, i11, 33);
        }
        if (dVar.isLinethrough()) {
            spannable.setSpan(new StrikethroughSpan(), i10, i11, 33);
        }
        if (dVar.isUnderline()) {
            spannable.setSpan(new UnderlineSpan(), i10, i11, 33);
        }
        if (dVar.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(spannable, new ForegroundColorSpan(dVar.getFontColor()), i10, i11, 33);
        }
        if (dVar.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(spannable, new BackgroundColorSpan(dVar.getBackgroundColor()), i10, i11, 33);
        }
        if (dVar.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(spannable, new TypefaceSpan(dVar.getFontFamily()), i10, i11, 33);
        }
        if (dVar.getTextEmphasis() != null) {
            TextEmphasis textEmphasis = (TextEmphasis) Assertions.checkNotNull(dVar.getTextEmphasis());
            int i14 = textEmphasis.f62334a;
            if (i14 == -1) {
                i14 = (i12 == 2 || i12 == 1) ? 3 : 1;
                i13 = 1;
            } else {
                i13 = textEmphasis.f62335b;
            }
            int i15 = textEmphasis.f62336c;
            if (i15 == -2) {
                i15 = 1;
            }
            SpanUtil.addOrReplaceSpan(spannable, new TextEmphasisSpan(i14, i13, i15), i10, i11, 33);
        }
        int rubyType = dVar.getRubyType();
        if (rubyType == 2) {
            TtmlNode ttmlNodeC = c(ttmlNode, map);
            if (ttmlNodeC != null && (ttmlNodeD = d(ttmlNodeC, map)) != null) {
                if (ttmlNodeD.getChildCount() != 1 || ttmlNodeD.getChild(0).f62338b == null) {
                    Log.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) Util.castNonNull(ttmlNodeD.getChild(0).f62338b);
                    d dVarResolveStyle2 = resolveStyle(ttmlNodeD.f62342f, ttmlNodeD.getStyleIds(), map);
                    int rubyPosition = dVarResolveStyle2 != null ? dVarResolveStyle2.getRubyPosition() : -1;
                    if (rubyPosition == -1 && (dVarResolveStyle = resolveStyle(ttmlNodeC.f62342f, ttmlNodeC.getStyleIds(), map)) != null) {
                        rubyPosition = dVarResolveStyle.getRubyPosition();
                    }
                    spannable.setSpan(new RubySpan(str, rubyPosition), i10, i11, 33);
                }
            }
        } else if (rubyType == 3 || rubyType == 4) {
            spannable.setSpan(new a(), i10, i11, 33);
        }
        if (dVar.getTextCombine()) {
            SpanUtil.addOrReplaceSpan(spannable, new io.bidmachine.media3.common.text.c(), i10, i11, 33);
        }
        int fontSizeUnit = dVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            SpanUtil.addOrReplaceSpan(spannable, new AbsoluteSizeSpan((int) dVar.getFontSize(), true), i10, i11, 33);
        } else if (fontSizeUnit == 2) {
            SpanUtil.addOrReplaceSpan(spannable, new RelativeSizeSpan(dVar.getFontSize()), i10, i11, 33);
        } else {
            if (fontSizeUnit != 3) {
                return;
            }
            SpanUtil.addInheritedRelativeSizeSpan(spannable, dVar.getFontSize() / 100.0f, i10, i11, 33);
        }
    }

    static void b(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    private static TtmlNode c(TtmlNode ttmlNode, Map map) {
        while (ttmlNode != null) {
            d dVarResolveStyle = resolveStyle(ttmlNode.f62342f, ttmlNode.getStyleIds(), map);
            if (dVarResolveStyle != null && dVarResolveStyle.getRubyType() == 1) {
                return ttmlNode;
            }
            ttmlNode = ttmlNode.f62346j;
        }
        return null;
    }

    private static TtmlNode d(TtmlNode ttmlNode, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ttmlNode);
        while (!arrayDeque.isEmpty()) {
            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.pop();
            d dVarResolveStyle = resolveStyle(ttmlNode2.f62342f, ttmlNode2.getStyleIds(), map);
            if (dVarResolveStyle != null && dVarResolveStyle.getRubyType() == 3) {
                return ttmlNode2;
            }
            for (int childCount = ttmlNode2.getChildCount() - 1; childCount >= 0; childCount--) {
                arrayDeque.push(ttmlNode2.getChild(childCount));
            }
        }
        return null;
    }

    @Nullable
    public static d resolveStyle(@Nullable d dVar, @Nullable String[] strArr, Map<String, d> map) {
        int i10 = 0;
        if (dVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                d dVar2 = new d();
                int length = strArr.length;
                while (i10 < length) {
                    dVar2.chain(map.get(strArr[i10]));
                    i10++;
                }
                return dVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return dVar.chain(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    dVar.chain(map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return dVar;
    }
}
