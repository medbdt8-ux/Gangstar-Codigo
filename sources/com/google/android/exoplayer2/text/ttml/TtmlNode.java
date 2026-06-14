package com.google.android.exoplayer2.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import z2.b;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f24108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f24109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f24110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TtmlNode f24112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f24113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap f24114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f24115m;

    private TtmlNode(String str, String str2, long j10, long j11, d dVar, String[] strArr, String str3, String str4, TtmlNode ttmlNode) {
        this.f24103a = str;
        this.f24104b = str2;
        this.f24111i = str4;
        this.f24108f = dVar;
        this.f24109g = strArr;
        this.f24105c = str2 != null;
        this.f24106d = j10;
        this.f24107e = j11;
        this.f24110h = (String) Assertions.checkNotNull(str3);
        this.f24112j = ttmlNode;
        this.f24113k = new HashMap();
        this.f24114l = new HashMap();
    }

    private void a(Map map, b.C1140b c1140b, int i10, int i11, int i12) {
        d dVarResolveStyle = TtmlRenderUtil.resolveStyle(this.f24108f, this.f24109g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c1140b.getText();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c1140b.setText(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (dVarResolveStyle != null) {
            TtmlRenderUtil.applyStylesToSpan(spannableStringBuilder2, i10, i11, dVarResolveStyle, this.f24112j, map, i12);
            if ("p".equals(this.f24103a)) {
                if (dVarResolveStyle.getShearPercentage() != Float.MAX_VALUE) {
                    c1140b.setShearDegrees((dVarResolveStyle.getShearPercentage() * (-90.0f)) / 100.0f);
                }
                if (dVarResolveStyle.getTextAlign() != null) {
                    c1140b.setTextAlignment(dVarResolveStyle.getTextAlign());
                }
                if (dVarResolveStyle.getMultiRowAlign() != null) {
                    c1140b.setMultiRowAlignment(dVarResolveStyle.getMultiRowAlign());
                }
            }
        }
    }

    private static void b(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                    i12++;
                }
                int i13 = i12 - i11;
                if (i13 > 0) {
                    spannableStringBuilder.delete(i10, i13 + i10);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == '\n') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    spannableStringBuilder.delete(i15, i14 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
            if (spannableStringBuilder.charAt(i16) == ' ') {
                int i17 = i16 + 1;
                if (spannableStringBuilder.charAt(i17) == '\n') {
                    spannableStringBuilder.delete(i16, i17);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    public static TtmlNode buildNode(@Nullable String str, long j10, long j11, @Nullable d dVar, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j10, j11, dVar, strArr, str2, str3, ttmlNode);
    }

    public static TtmlNode buildTextNode(String str) {
        return new TtmlNode(null, TtmlRenderUtil.a(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private void c(TreeSet treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f24103a);
        boolean zEquals2 = "div".equals(this.f24103a);
        if (z10 || zEquals || (zEquals2 && this.f24111i != null)) {
            long j10 = this.f24106d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f24107e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f24115m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f24115m.size(); i10++) {
            ((TtmlNode) this.f24115m.get(i10)).c(treeSet, z10 || zEquals);
        }
    }

    private static SpannableStringBuilder d(String str, Map map) {
        if (!map.containsKey(str)) {
            b.C1140b c1140b = new b.C1140b();
            c1140b.setText(new SpannableStringBuilder());
            map.put(str, c1140b);
        }
        return (SpannableStringBuilder) Assertions.checkNotNull(((b.C1140b) map.get(str)).getText());
    }

    private void e(long j10, String str, List list) {
        if (!"".equals(this.f24110h)) {
            str = this.f24110h;
        }
        if (isActive(j10) && "div".equals(this.f24103a) && this.f24111i != null) {
            list.add(new Pair(str, this.f24111i));
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            getChild(i10).e(j10, str, list);
        }
    }

    private void f(long j10, Map map, Map map2, String str, Map map3) {
        int i10;
        if (isActive(j10)) {
            String str2 = "".equals(this.f24110h) ? str : this.f24110h;
            Iterator it = this.f24114l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f24113k.containsKey(str3) ? ((Integer) this.f24113k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    a(map, (b.C1140b) Assertions.checkNotNull((b.C1140b) map3.get(str3)), iIntValue, iIntValue2, ((c) Assertions.checkNotNull((c) map2.get(str2))).f24142j);
                }
            }
            while (i10 < getChildCount()) {
                getChild(i10).f(j10, map, map2, str2, map3);
                i10++;
            }
        }
    }

    private void g(long j10, boolean z10, String str, Map map) {
        this.f24113k.clear();
        this.f24114l.clear();
        if ("metadata".equals(this.f24103a)) {
            return;
        }
        if (!"".equals(this.f24110h)) {
            str = this.f24110h;
        }
        if (this.f24105c && z10) {
            d(str, map).append((CharSequence) Assertions.checkNotNull(this.f24104b));
            return;
        }
        if ("br".equals(this.f24103a) && z10) {
            d(str, map).append('\n');
            return;
        }
        if (isActive(j10)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f24113k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((b.C1140b) entry.getValue()).getText())).length()));
            }
            boolean zEquals = "p".equals(this.f24103a);
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                getChild(i10).g(j10, z10 || zEquals, str, map);
            }
            if (zEquals) {
                TtmlRenderUtil.b(d(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f24114l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((b.C1140b) entry2.getValue()).getText())).length()));
            }
        }
    }

    public void addChild(TtmlNode ttmlNode) {
        if (this.f24115m == null) {
            this.f24115m = new ArrayList();
        }
        this.f24115m.add(ttmlNode);
    }

    public TtmlNode getChild(int i10) {
        List list = this.f24115m;
        if (list != null) {
            return (TtmlNode) list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getChildCount() {
        List list = this.f24115m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<z2.b> getCues(long j10, Map<String, d> map, Map<String, c> map2, Map<String, String> map3) {
        List<Pair> arrayList = new ArrayList();
        e(j10, this.f24110h, arrayList);
        TreeMap treeMap = new TreeMap();
        g(j10, false, this.f24110h, treeMap);
        f(j10, map, map2, this.f24110h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                c cVar = (c) Assertions.checkNotNull(map2.get(pair.first));
                arrayList2.add(new b.C1140b().setBitmap(bitmapDecodeByteArray).setPosition(cVar.f24134b).setPositionAnchor(0).setLine(cVar.f24135c, 0).setLineAnchor(cVar.f24137e).setSize(cVar.f24138f).setBitmapHeight(cVar.f24139g).setVerticalType(cVar.f24142j).build());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            c cVar2 = (c) Assertions.checkNotNull(map2.get(entry.getKey()));
            b.C1140b c1140b = (b.C1140b) entry.getValue();
            b((SpannableStringBuilder) Assertions.checkNotNull(c1140b.getText()));
            c1140b.setLine(cVar2.f24135c, cVar2.f24136d);
            c1140b.setLineAnchor(cVar2.f24137e);
            c1140b.setPosition(cVar2.f24134b);
            c1140b.setSize(cVar2.f24138f);
            c1140b.setTextSize(cVar2.f24141i, cVar2.f24140h);
            c1140b.setVerticalType(cVar2.f24142j);
            arrayList2.add(c1140b.build());
        }
        return arrayList2;
    }

    public long[] getEventTimesUs() {
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        c(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = ((Long) it.next()).longValue();
            i10++;
        }
        return jArr;
    }

    @Nullable
    public String[] getStyleIds() {
        return this.f24109g;
    }

    public boolean isActive(long j10) {
        long j11 = this.f24106d;
        return (j11 == -9223372036854775807L && this.f24107e == -9223372036854775807L) || (j11 <= j10 && this.f24107e == -9223372036854775807L) || ((j11 == -9223372036854775807L && j10 < this.f24107e) || (j11 <= j10 && j10 < this.f24107e));
    }
}
