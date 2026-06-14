package io.odeeo.internal.m0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import io.odeeo.internal.f0.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f73357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f73360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f73361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final g f73362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String[] f73363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f73365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final d f73366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<String, Integer> f73367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<String, Integer> f73368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<d> f73369m;

    public d(@Nullable String str, @Nullable String str2, long j10, long j11, @Nullable g gVar, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable d dVar) {
        this.f73357a = str;
        this.f73358b = str2;
        this.f73365i = str4;
        this.f73362f = gVar;
        this.f73363g = strArr;
        this.f73359c = str2 != null;
        this.f73360d = j10;
        this.f73361e = j11;
        this.f73364h = (String) io.odeeo.internal.s0.a.checkNotNull(str3);
        this.f73366j = dVar;
        this.f73367k = new HashMap<>();
        this.f73368l = new HashMap<>();
    }

    public static d buildNode(@Nullable String str, long j10, long j11, @Nullable g gVar, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable d dVar) {
        return new d(str, null, j10, j11, gVar, strArr, str2, str3, dVar);
    }

    public static d buildTextNode(String str) {
        return new d(null, f.a(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public final void a(TreeSet<Long> treeSet, boolean z10) {
        boolean zEquals = "p".equals(this.f73357a);
        boolean zEquals2 = "div".equals(this.f73357a);
        if (z10 || zEquals || (zEquals2 && this.f73365i != null)) {
            long j10 = this.f73360d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f73361e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f73369m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f73369m.size(); i10++) {
            this.f73369m.get(i10).a(treeSet, z10 || zEquals);
        }
    }

    public void addChild(d dVar) {
        if (this.f73369m == null) {
            this.f73369m = new ArrayList();
        }
        this.f73369m.add(dVar);
    }

    public d getChild(int i10) {
        List<d> list = this.f73369m;
        if (list != null) {
            return list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getChildCount() {
        List<d> list = this.f73369m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<io.odeeo.internal.f0.a> getCues(long j10, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        a(j10, this.f73364h, arrayList);
        TreeMap treeMap = new TreeMap();
        a(j10, false, this.f73364h, treeMap);
        a(j10, map, map2, this.f73364h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                e eVar = (e) io.odeeo.internal.s0.a.checkNotNull(map2.get(pair.first));
                arrayList2.add(new a.b().setBitmap(bitmapDecodeByteArray).setPosition(eVar.f73371b).setPositionAnchor(0).setLine(eVar.f73372c, 0).setLineAnchor(eVar.f73374e).setSize(eVar.f73375f).setBitmapHeight(eVar.f73376g).setVerticalType(eVar.f73379j).build());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) io.odeeo.internal.s0.a.checkNotNull(map2.get(entry.getKey()));
            a.b bVar = (a.b) entry.getValue();
            a((SpannableStringBuilder) io.odeeo.internal.s0.a.checkNotNull(bVar.getText()));
            bVar.setLine(eVar2.f73372c, eVar2.f73373d);
            bVar.setLineAnchor(eVar2.f73374e);
            bVar.setPosition(eVar2.f73371b);
            bVar.setSize(eVar2.f73375f);
            bVar.setTextSize(eVar2.f73378i, eVar2.f73377h);
            bVar.setVerticalType(eVar2.f73379j);
            arrayList2.add(bVar.build());
        }
        return arrayList2;
    }

    public long[] getEventTimesUs() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        return jArr;
    }

    @Nullable
    public String[] getStyleIds() {
        return this.f73363g;
    }

    public boolean isActive(long j10) {
        long j11 = this.f73360d;
        return (j11 == -9223372036854775807L && this.f73361e == -9223372036854775807L) || (j11 <= j10 && this.f73361e == -9223372036854775807L) || ((j11 == -9223372036854775807L && j10 < this.f73361e) || (j11 <= j10 && j10 < this.f73361e));
    }

    public final void a(long j10, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f73364h)) {
            str = this.f73364h;
        }
        if (isActive(j10) && "div".equals(this.f73357a) && this.f73365i != null) {
            list.add(new Pair<>(str, this.f73365i));
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            getChild(i10).a(j10, str, list);
        }
    }

    public final void a(long j10, boolean z10, String str, Map<String, a.b> map) {
        this.f73367k.clear();
        this.f73368l.clear();
        if ("metadata".equals(this.f73357a)) {
            return;
        }
        if (!"".equals(this.f73364h)) {
            str = this.f73364h;
        }
        if (this.f73359c && z10) {
            a(str, map).append((CharSequence) io.odeeo.internal.s0.a.checkNotNull(this.f73358b));
            return;
        }
        if ("br".equals(this.f73357a) && z10) {
            a(str, map).append('\n');
            return;
        }
        if (isActive(j10)) {
            for (Map.Entry<String, a.b> entry : map.entrySet()) {
                this.f73367k.put(entry.getKey(), Integer.valueOf(((CharSequence) io.odeeo.internal.s0.a.checkNotNull(entry.getValue().getText())).length()));
            }
            boolean zEquals = "p".equals(this.f73357a);
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                getChild(i10).a(j10, z10 || zEquals, str, map);
            }
            if (zEquals) {
                f.a(a(str, map));
            }
            for (Map.Entry<String, a.b> entry2 : map.entrySet()) {
                this.f73368l.put(entry2.getKey(), Integer.valueOf(((CharSequence) io.odeeo.internal.s0.a.checkNotNull(entry2.getValue().getText())).length()));
            }
        }
    }

    public static SpannableStringBuilder a(String str, Map<String, a.b> map) {
        if (!map.containsKey(str)) {
            a.b bVar = new a.b();
            bVar.setText(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) io.odeeo.internal.s0.a.checkNotNull(map.get(str).getText());
    }

    public final void a(long j10, Map<String, g> map, Map<String, e> map2, String str, Map<String, a.b> map3) {
        int i10;
        if (isActive(j10)) {
            String str2 = "".equals(this.f73364h) ? str : this.f73364h;
            Iterator<Map.Entry<String, Integer>> it = this.f73368l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f73367k.containsKey(key) ? this.f73367k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    a(map, (a.b) io.odeeo.internal.s0.a.checkNotNull(map3.get(key)), iIntValue, iIntValue2, ((e) io.odeeo.internal.s0.a.checkNotNull(map2.get(str2))).f73379j);
                }
            }
            while (i10 < getChildCount()) {
                getChild(i10).a(j10, map, map2, str2, map3);
                i10++;
            }
        }
    }

    public final void a(Map<String, g> map, a.b bVar, int i10, int i11, int i12) {
        g gVarResolveStyle = f.resolveStyle(this.f73362f, this.f73363g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.getText();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.setText(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (gVarResolveStyle != null) {
            f.applyStylesToSpan(spannableStringBuilder2, i10, i11, gVarResolveStyle, this.f73366j, map, i12);
            if ("p".equals(this.f73357a)) {
                if (gVarResolveStyle.getShearPercentage() != Float.MAX_VALUE) {
                    bVar.setShearDegrees((gVarResolveStyle.getShearPercentage() * (-90.0f)) / 100.0f);
                }
                if (gVarResolveStyle.getTextAlign() != null) {
                    bVar.setTextAlignment(gVarResolveStyle.getTextAlign());
                }
                if (gVarResolveStyle.getMultiRowAlign() != null) {
                    bVar.setMultiRowAlignment(gVarResolveStyle.getMultiRowAlign());
                }
            }
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder) {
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
}
