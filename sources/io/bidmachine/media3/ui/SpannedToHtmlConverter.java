package io.bidmachine.media3.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.common.collect.ImmutableMap;
import io.bidmachine.media3.common.text.RubySpan;
import io.bidmachine.media3.common.text.TextEmphasisSpan;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.ui.SpannedToHtmlConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
final class SpannedToHtmlConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f63098a = Pattern.compile("(&#13;)?&#10;");

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f63099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f63100b;

        private b(String str, Map map) {
            this.f63099a = str;
            this.f63100b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator f63101e = new Comparator() { // from class: io.bidmachine.media3.ui.p0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.c.e((SpannedToHtmlConverter.c) obj, (SpannedToHtmlConverter.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator f63102f = new Comparator() { // from class: io.bidmachine.media3.ui.q0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.c.f((SpannedToHtmlConverter.c) obj, (SpannedToHtmlConverter.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f63103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f63104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f63105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f63106d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f63104b, cVar.f63104b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f63105c.compareTo(cVar2.f63105c);
            return iCompareTo != 0 ? iCompareTo : cVar.f63106d.compareTo(cVar2.f63106d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int f(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f63103a, cVar.f63103a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f63105c.compareTo(cVar.f63105c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f63106d.compareTo(cVar.f63106d);
        }

        private c(int i10, int i11, String str, String str2) {
            this.f63103a = i10;
            this.f63104b = i11;
            this.f63105c = str;
            this.f63106d = str2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f63107a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f63108b = new ArrayList();
    }

    private static String a(CharSequence charSequence) {
        return f63098a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray b(Spanned spanned, float f10) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strD = d(obj, f10);
            String strC = c(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strD != null) {
                Assertions.checkNotNull(strC);
                c cVar = new c(spanStart, spanEnd, strD, strC);
                e(sparseArray, spanStart).f63107a.add(cVar);
                e(sparseArray, spanEnd).f63108b.add(cVar);
            }
        }
        return sparseArray;
    }

    private static String c(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof io.bidmachine.media3.common.text.c) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof TextEmphasisSpan)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof RubySpan) {
                return "<rt>" + a(((RubySpan) obj).f57964a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    public static b convert(@Nullable CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new b("", ImmutableMap.of());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(a(charSequence), ImmutableMap.of());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(HtmlUtils.cssAllClassDescendantsSelector("bg_" + iIntValue), Util.formatInvariant("background-color:%s;", HtmlUtils.toCssRgba(iIntValue)));
        }
        SparseArray sparseArrayB = b(spanned, f10);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayB.size()) {
            int iKeyAt = sparseArrayB.keyAt(i10);
            sb2.append(a(spanned.subSequence(i11, iKeyAt)));
            d dVar = (d) sparseArrayB.get(iKeyAt);
            Collections.sort(dVar.f63108b, c.f63102f);
            Iterator it2 = dVar.f63108b.iterator();
            while (it2.hasNext()) {
                sb2.append(((c) it2.next()).f63106d);
            }
            Collections.sort(dVar.f63107a, c.f63101e);
            Iterator it3 = dVar.f63107a.iterator();
            while (it3.hasNext()) {
                sb2.append(((c) it3.next()).f63105c);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb2.append(a(spanned.subSequence(i11, spanned.length())));
        return new b(sb2.toString(), map);
    }

    private static String d(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return Util.formatInvariant("<span style='color:%s;'>", HtmlUtils.toCssRgba(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return Util.formatInvariant("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof io.bidmachine.media3.common.text.c) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            return Util.formatInvariant("<span style='font-size:%.2fpx;'>", Float.valueOf(((AbsoluteSizeSpan) obj).getDip() ? r3.getSize() : r3.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return Util.formatInvariant("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return Util.formatInvariant("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof RubySpan)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof TextEmphasisSpan)) {
                return null;
            }
            TextEmphasisSpan textEmphasisSpan = (TextEmphasisSpan) obj;
            return Util.formatInvariant("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", g(textEmphasisSpan.f57969a, textEmphasisSpan.f57970b), f(textEmphasisSpan.f57971c));
        }
        int i10 = ((RubySpan) obj).f57965b;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d e(SparseArray sparseArray, int i10) {
        d dVar = (d) sparseArray.get(i10);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i10, dVar2);
        return dVar2;
    }

    private static String f(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    private static String g(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        } else if (i10 == 2) {
            sb2.append(TtmlNode.TEXT_EMPHASIS_MARK_DOT);
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append(TtmlNode.TEXT_EMPHASIS_MARK_SESAME);
        }
        return sb2.toString();
    }
}
