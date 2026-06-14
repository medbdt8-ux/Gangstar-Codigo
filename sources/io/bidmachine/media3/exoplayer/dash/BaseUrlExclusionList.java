package io.bidmachine.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.collect.Iterables;
import io.bidmachine.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public final class BaseUrlExclusionList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f58991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f58992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f58993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Random f58994d;

    public BaseUrlExclusionList() {
        this(new Random());
    }

    private static void b(Object obj, long j10, Map map) {
        if (map.containsKey(obj)) {
            j10 = Math.max(j10, ((Long) Util.castNonNull((Long) map.get(obj))).longValue());
        }
        map.put(obj, Long.valueOf(j10));
    }

    private List c(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e(jElapsedRealtime, this.f58991a);
        e(jElapsedRealtime, this.f58992b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            s7.b bVar = (s7.b) list.get(i10);
            if (!this.f58991a.containsKey(bVar.f82450b) && !this.f58992b.containsKey(Integer.valueOf(bVar.f82451c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(s7.b bVar, s7.b bVar2) {
        int iCompare = Integer.compare(bVar.f82451c, bVar2.f82451c);
        return iCompare != 0 ? iCompare : bVar.f82450b.compareTo(bVar2.f82450b);
    }

    private static void e(long j10, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map.remove(arrayList.get(i10));
        }
    }

    private s7.b f(List list) {
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            i10 += ((s7.b) list.get(i11)).f82452d;
        }
        int iNextInt = this.f58994d.nextInt(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            s7.b bVar = (s7.b) list.get(i13);
            i12 += bVar.f82452d;
            if (iNextInt < i12) {
                return bVar;
            }
        }
        return (s7.b) Iterables.getLast(list);
    }

    public static int getPriorityCount(List<s7.b> list) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashSet.add(Integer.valueOf(list.get(i10).f82451c));
        }
        return hashSet.size();
    }

    public void exclude(s7.b bVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        b(bVar.f82450b, jElapsedRealtime, this.f58991a);
        int i10 = bVar.f82451c;
        if (i10 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i10), jElapsedRealtime, this.f58992b);
        }
    }

    public int getPriorityCountAfterExclusion(List<s7.b> list) {
        HashSet hashSet = new HashSet();
        List listC = c(list);
        for (int i10 = 0; i10 < listC.size(); i10++) {
            hashSet.add(Integer.valueOf(((s7.b) listC.get(i10)).f82451c));
        }
        return hashSet.size();
    }

    public void reset() {
        this.f58991a.clear();
        this.f58992b.clear();
        this.f58993c.clear();
    }

    @Nullable
    public s7.b selectBaseUrl(List<s7.b> list) {
        List listC = c(list);
        if (listC.size() < 2) {
            return (s7.b) Iterables.getFirst(listC, null);
        }
        Collections.sort(listC, new Comparator() { // from class: io.bidmachine.media3.exoplayer.dash.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return BaseUrlExclusionList.d((s7.b) obj, (s7.b) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i10 = ((s7.b) listC.get(0)).f82451c;
        int i11 = 0;
        while (true) {
            if (i11 >= listC.size()) {
                break;
            }
            s7.b bVar = (s7.b) listC.get(i11);
            if (i10 == bVar.f82451c) {
                arrayList.add(new Pair(bVar.f82450b, Integer.valueOf(bVar.f82452d)));
                i11++;
            } else if (arrayList.size() == 1) {
                return (s7.b) listC.get(0);
            }
        }
        s7.b bVar2 = (s7.b) this.f58993c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        s7.b bVarF = f(listC.subList(0, arrayList.size()));
        this.f58993c.put(arrayList, bVarF);
        return bVarF;
    }

    BaseUrlExclusionList(Random random) {
        this.f58993c = new HashMap();
        this.f58994d = random;
        this.f58991a = new HashMap();
        this.f58992b = new HashMap();
    }
}
