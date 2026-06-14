package io.bidmachine.media3.exoplayer.dash;

import a8.h;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.dash.b;
import io.bidmachine.media3.exoplayer.dash.j;
import io.bidmachine.media3.exoplayer.dash.manifest.Representation;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.q;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.w0;
import io.bidmachine.media3.exoplayer.source.x0;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.trackselection.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
final class DashMediaPeriod implements y, x0.a, h.b {
    private static final Pattern C = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern D = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private long B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f58995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f58996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p7.i f58997c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c8.c f58998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f58999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BaseUrlExclusionList f59001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f59002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c8.h f59003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c8.b f59004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final TrackGroupArray f59005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final TrackGroupInfo[] f59006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.h f59007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final j f59008o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final h0.a f59010q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p.a f59011r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b2 f59012s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private y.a f59013t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private x0 f59016w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private s7.c f59017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f59018y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private List f59019z;
    private boolean A = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a8.h[] f59014u = r(0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i[] f59015v = new i[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final IdentityHashMap f59009p = new IdentityHashMap();

    private static final class TrackGroupInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f59020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f59023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f59024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f59025f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f59026g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ImmutableList f59027h;

        private TrackGroupInfo(int i10, int i11, int[] iArr, int i12, int i13, int i14, int i15, ImmutableList immutableList) {
            this.f59021b = i10;
            this.f59020a = iArr;
            this.f59022c = i11;
            this.f59024e = i12;
            this.f59025f = i13;
            this.f59026g = i14;
            this.f59023d = i15;
            this.f59027h = immutableList;
        }

        public static TrackGroupInfo embeddedClosedCaptionTrack(int[] iArr, int i10, ImmutableList<Format> immutableList) {
            return new TrackGroupInfo(3, 1, iArr, i10, -1, -1, -1, immutableList);
        }

        public static TrackGroupInfo embeddedEmsgTrack(int[] iArr, int i10) {
            return new TrackGroupInfo(5, 1, iArr, i10, -1, -1, -1, ImmutableList.of());
        }

        public static TrackGroupInfo mpdEventTrack(int i10) {
            return new TrackGroupInfo(5, 2, new int[0], -1, -1, -1, i10, ImmutableList.of());
        }

        public static TrackGroupInfo primaryTrack(int i10, int[] iArr, int i11, int i12, int i13) {
            return new TrackGroupInfo(i10, 0, iArr, i11, i12, i13, -1, ImmutableList.of());
        }
    }

    public DashMediaPeriod(int i10, s7.c cVar, BaseUrlExclusionList baseUrlExclusionList, int i11, b.a aVar, @Nullable p7.i iVar, @Nullable c8.c cVar2, q qVar, p.a aVar2, io.bidmachine.media3.exoplayer.upstream.d dVar, h0.a aVar3, long j10, c8.h hVar, c8.b bVar, io.bidmachine.media3.exoplayer.source.h hVar2, j.b bVar2, b2 b2Var) {
        this.f58995a = i10;
        this.f59017x = cVar;
        this.f59001h = baseUrlExclusionList;
        this.f59018y = i11;
        this.f58996b = aVar;
        this.f58997c = iVar;
        this.f58998e = cVar2;
        this.f58999f = qVar;
        this.f59011r = aVar2;
        this.f59000g = dVar;
        this.f59010q = aVar3;
        this.f59002i = j10;
        this.f59003j = hVar;
        this.f59004k = bVar;
        this.f59007n = hVar2;
        this.f59012s = b2Var;
        this.f59008o = new j(cVar, bVar2, bVar);
        this.f59016w = hVar2.empty();
        s7.f period = cVar.getPeriod(i11);
        List list = period.f82477d;
        this.f59019z = list;
        Pair pairE = e(qVar, aVar, period.f82476c, list);
        this.f59005l = (TrackGroupArray) pairE.first;
        this.f59006m = (TrackGroupInfo[]) pairE.second;
    }

    private static void b(List list, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr, int i10) {
        int i11 = 0;
        while (i11 < list.size()) {
            s7.e eVar = (s7.e) list.get(i11);
            trackGroupArr[i10] = new TrackGroup(eVar.id() + CertificateUtil.DELIMITER + i11, new Format.b().setId(eVar.id()).setSampleMimeType("application/x-emsg").build());
            trackGroupInfoArr[i10] = TrackGroupInfo.mpdEventTrack(i11);
            i11++;
            i10++;
        }
    }

    private static int c(q qVar, b.a aVar, List list, int[][] iArr, int i10, boolean[] zArr, Format[][] formatArr, TrackGroup[] trackGroupArr, TrackGroupInfo[] trackGroupInfoArr) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i10) {
            int[] iArr2 = iArr[i13];
            ArrayList arrayList = new ArrayList();
            for (int i15 : iArr2) {
                arrayList.addAll(((s7.a) list.get(i15)).f82445c);
            }
            int size = arrayList.size();
            Format[] formatArr2 = new Format[size];
            for (int i16 = 0; i16 < size; i16++) {
                Format format = ((Representation) arrayList.get(i16)).f59150b;
                formatArr2[i16] = format.buildUpon().setCryptoType(qVar.getCryptoType(format)).build();
            }
            s7.a aVar2 = (s7.a) list.get(iArr2[0]);
            long j10 = aVar2.f82443a;
            String string = j10 != -1 ? Long.toString(j10) : "unset:" + i13;
            int i17 = i14 + 1;
            if (zArr[i13]) {
                i11 = i14 + 2;
            } else {
                i11 = i17;
                i17 = -1;
            }
            if (formatArr[i13].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            q(aVar, formatArr2);
            trackGroupArr[i14] = new TrackGroup(string, formatArr2);
            trackGroupInfoArr[i14] = TrackGroupInfo.primaryTrack(aVar2.f82444b, iArr2, i14, i17, i11);
            if (i17 != -1) {
                String str = string + ":emsg";
                trackGroupArr[i17] = new TrackGroup(str, new Format.b().setId(str).setSampleMimeType("application/x-emsg").build());
                trackGroupInfoArr[i17] = TrackGroupInfo.embeddedEmsgTrack(iArr2, i14);
            }
            if (i11 != -1) {
                trackGroupInfoArr[i11] = TrackGroupInfo.embeddedClosedCaptionTrack(iArr2, i14, ImmutableList.copyOf(formatArr[i13]));
                q(aVar, formatArr[i13]);
                trackGroupArr[i11] = new TrackGroup(string + ":cc", formatArr[i13]);
            }
            i13++;
            i14 = i12;
        }
        return i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private a8.h d(TrackGroupInfo trackGroupInfo, t tVar, long j10) {
        int i10;
        TrackGroup trackGroup;
        int i11;
        int i12 = trackGroupInfo.f59025f;
        boolean z10 = i12 != -1;
        j.c cVarNewPlayerTrackEmsgHandler = null;
        if (z10) {
            trackGroup = this.f59005l.get(i12);
            i10 = 1;
        } else {
            i10 = 0;
            trackGroup = null;
        }
        int i13 = trackGroupInfo.f59026g;
        ImmutableList immutableListOf = i13 != -1 ? this.f59006m[i13].f59027h : ImmutableList.of();
        int size = i10 + immutableListOf.size();
        Format[] formatArr = new Format[size];
        int[] iArr = new int[size];
        if (z10) {
            formatArr[0] = trackGroup.getFormat(0);
            iArr[0] = 5;
            i11 = 1;
        } else {
            i11 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < immutableListOf.size(); i14++) {
            Format format = (Format) immutableListOf.get(i14);
            formatArr[i11] = format;
            iArr[i11] = 3;
            arrayList.add(format);
            i11++;
        }
        if (this.f59017x.f82456d && z10) {
            cVarNewPlayerTrackEmsgHandler = this.f59008o.newPlayerTrackEmsgHandler();
        }
        j.c cVar = cVarNewPlayerTrackEmsgHandler;
        a8.h hVar = new a8.h(trackGroupInfo.f59021b, iArr, formatArr, this.f58996b.createDashChunkSource(this.f59003j, this.f59017x, this.f59001h, this.f59018y, trackGroupInfo.f59020a, tVar, trackGroupInfo.f59021b, this.f59002i, z10, arrayList, cVar, this.f58997c, this.f59012s, this.f58998e), this, this.f59004k, j10, this.f58999f, this.f59011r, this.f59000g, this.f59010q, this.A, null);
        synchronized (this) {
            this.f59009p.put(hVar, cVar);
        }
        return hVar;
    }

    private static Pair e(q qVar, b.a aVar, List list, List list2) {
        int[][] iArrK = k(list);
        int length = iArrK.length;
        boolean[] zArr = new boolean[length];
        Format[][] formatArr = new Format[length][];
        int iO = o(length, list, iArrK, zArr, formatArr) + length + list2.size();
        TrackGroup[] trackGroupArr = new TrackGroup[iO];
        TrackGroupInfo[] trackGroupInfoArr = new TrackGroupInfo[iO];
        b(list2, trackGroupArr, trackGroupInfoArr, c(qVar, aVar, list, iArrK, length, zArr, formatArr, trackGroupArr, trackGroupInfoArr));
        return Pair.create(new TrackGroupArray(trackGroupArr), trackGroupInfoArr);
    }

    private static boolean f(s7.a aVar, s7.a aVar2) {
        if (aVar.f82444b != aVar2.f82444b) {
            return false;
        }
        if (aVar.f82445c.isEmpty() || aVar2.f82445c.isEmpty()) {
            return true;
        }
        Format format = ((Representation) aVar.f82445c.get(0)).f59150b;
        Format format2 = ((Representation) aVar2.f82445c.get(0)).f59150b;
        return Objects.equals(format.f57298d, format2.f57298d) && format.f57300f == format2.f57300f;
    }

    private static s7.d g(List list) {
        return h(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static s7.d h(List list, String str) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            s7.d dVar = (s7.d) list.get(i10);
            if (str.equals(dVar.f82466a)) {
                return dVar;
            }
        }
        return null;
    }

    private static s7.d i(List list) {
        return h(list, "http://dashif.org/guidelines/trickmode");
    }

    private static Format[] j(List list, int[] iArr) {
        for (int i10 : iArr) {
            s7.a aVar = (s7.a) list.get(i10);
            List list2 = ((s7.a) list.get(i10)).f82446d;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                s7.d dVar = (s7.d) list2.get(i11);
                if ("urn:scte:dash:cc:cea-608:2015".equals(dVar.f82466a)) {
                    return s(dVar, C, new Format.b().setSampleMimeType("application/cea-608").setId(aVar.f82443a + ":cea608").build());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(dVar.f82466a)) {
                    return s(dVar, D, new Format.b().setSampleMimeType("application/cea-708").setId(aVar.f82443a + ":cea708").build());
                }
            }
        }
        return new Format[0];
    }

    private static int[][] k(List list) {
        s7.d dVarG;
        Integer num;
        int size = list.size();
        HashMap mapNewHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i10 = 0; i10 < size; i10++) {
            mapNewHashMapWithExpectedSize.put(Long.valueOf(((s7.a) list.get(i10)).f82443a), Integer.valueOf(i10));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i10));
            arrayList.add(arrayList2);
            sparseArray.put(i10, arrayList2);
        }
        for (int i11 = 0; i11 < size; i11++) {
            s7.a aVar = (s7.a) list.get(i11);
            s7.d dVarI = i(aVar.f82447e);
            if (dVarI == null) {
                dVarI = i(aVar.f82448f);
            }
            int iIntValue = (dVarI == null || (num = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(dVarI.f82467b)))) == null) ? i11 : num.intValue();
            if (iIntValue == i11 && (dVarG = g(aVar.f82448f)) != null) {
                for (String str : Util.split(dVarG.f82467b, ",")) {
                    Integer num2 = (Integer) mapNewHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && f(aVar, (s7.a) list.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i11) {
                List list2 = (List) sparseArray.get(i11);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i11, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i12 = 0; i12 < size2; i12++) {
            int[] array = Ints.toArray((Collection) arrayList.get(i12));
            iArr[i12] = array;
            Arrays.sort(array);
        }
        return iArr;
    }

    private int l(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 == -1) {
            return -1;
        }
        int i12 = this.f59006m[i11].f59024e;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 == i12 && this.f59006m[i14].f59022c == 0) {
                return i13;
            }
        }
        return -1;
    }

    private int[] m(t[] tVarArr) {
        int[] iArr = new int[tVarArr.length];
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            t tVar = tVarArr[i10];
            if (tVar != null) {
                iArr[i10] = this.f59005l.indexOf(tVar.getTrackGroup());
            } else {
                iArr[i10] = -1;
            }
        }
        return iArr;
    }

    private static boolean n(List list, int[] iArr) {
        for (int i10 : iArr) {
            List list2 = ((s7.a) list.get(i10)).f82445c;
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (!((Representation) list2.get(i11)).f59153e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int o(int i10, List list, int[][] iArr, boolean[] zArr, Format[][] formatArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (n(list, iArr[i12])) {
                zArr[i12] = true;
                i11++;
            }
            Format[] formatArrJ = j(list, iArr[i12]);
            formatArr[i12] = formatArrJ;
            if (formatArrJ.length != 0) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List p(a8.h hVar) {
        return ImmutableList.of(Integer.valueOf(hVar.f3366a));
    }

    private static void q(b.a aVar, Format[] formatArr) {
        for (int i10 = 0; i10 < formatArr.length; i10++) {
            formatArr[i10] = aVar.getOutputTextFormat(formatArr[i10]);
        }
    }

    private static a8.h[] r(int i10) {
        return new a8.h[i10];
    }

    private static Format[] s(s7.d dVar, Pattern pattern, Format format) {
        String str = dVar.f82467b;
        if (str == null) {
            return new Format[]{format};
        }
        String[] strArrSplit = Util.split(str, ";");
        Format[] formatArr = new Format[strArrSplit.length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            Matcher matcher = pattern.matcher(strArrSplit[i10]);
            if (!matcher.matches()) {
                return new Format[]{format};
            }
            int i11 = Integer.parseInt(matcher.group(1));
            formatArr[i10] = format.buildUpon().setId(format.f57295a + CertificateUtil.DELIMITER + i11).setAccessibilityChannel(i11).setLanguage(matcher.group(2)).build();
        }
        return formatArr;
    }

    private void t(t[] tVarArr, boolean[] zArr, w0[] w0VarArr) {
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (tVarArr[i10] == null || !zArr[i10]) {
                w0 w0Var = w0VarArr[i10];
                if (w0Var instanceof a8.h) {
                    ((a8.h) w0Var).release(this);
                } else if (w0Var instanceof h.a) {
                    ((h.a) w0Var).release();
                }
                w0VarArr[i10] = null;
            }
        }
    }

    private void u(t[] tVarArr, w0[] w0VarArr, int[] iArr) {
        boolean z10;
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            w0 w0Var = w0VarArr[i10];
            if ((w0Var instanceof io.bidmachine.media3.exoplayer.source.q) || (w0Var instanceof h.a)) {
                int iL = l(i10, iArr);
                if (iL == -1) {
                    z10 = w0VarArr[i10] instanceof io.bidmachine.media3.exoplayer.source.q;
                } else {
                    w0 w0Var2 = w0VarArr[i10];
                    z10 = (w0Var2 instanceof h.a) && ((h.a) w0Var2).f3391a == w0VarArr[iL];
                }
                if (!z10) {
                    w0 w0Var3 = w0VarArr[i10];
                    if (w0Var3 instanceof h.a) {
                        ((h.a) w0Var3).release();
                    }
                    w0VarArr[i10] = null;
                }
            }
        }
    }

    private void v(t[] tVarArr, w0[] w0VarArr, boolean[] zArr, long j10, int[] iArr) {
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            t tVar = tVarArr[i10];
            if (tVar != null) {
                w0 w0Var = w0VarArr[i10];
                if (w0Var == null) {
                    zArr[i10] = true;
                    TrackGroupInfo trackGroupInfo = this.f59006m[iArr[i10]];
                    int i11 = trackGroupInfo.f59022c;
                    if (i11 == 0) {
                        w0VarArr[i10] = d(trackGroupInfo, tVar, j10);
                    } else if (i11 == 2) {
                        w0VarArr[i10] = new i((s7.e) this.f59019z.get(trackGroupInfo.f59023d), tVar.getTrackGroup().getFormat(0), this.f59017x.f82456d);
                    }
                } else if (w0Var instanceof a8.h) {
                    ((b) ((a8.h) w0Var).getChunkSource()).updateTrackSelection(tVar);
                }
            }
        }
        for (int i12 = 0; i12 < tVarArr.length; i12++) {
            if (w0VarArr[i12] == null && tVarArr[i12] != null) {
                TrackGroupInfo trackGroupInfo2 = this.f59006m[iArr[i12]];
                if (trackGroupInfo2.f59022c == 1) {
                    int iL = l(i12, iArr);
                    if (iL == -1) {
                        w0VarArr[i12] = new io.bidmachine.media3.exoplayer.source.q();
                    } else {
                        w0VarArr[i12] = ((a8.h) w0VarArr[iL]).selectEmbeddedTrack(j10, trackGroupInfo2.f59021b);
                    }
                }
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        return this.f59016w.continueLoading(l3Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        for (a8.h hVar : this.f59014u) {
            hVar.discardBuffer(j10, z10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        for (a8.h hVar : this.f59014u) {
            if (hVar.f3366a == 2) {
                return hVar.getAdjustedSeekPositionUs(j10, o4Var);
            }
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        return this.f59016w.getBufferedPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return this.f59016w.getNextLoadPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public List<StreamKey> getStreamKeys(List<t> list) {
        List list2 = this.f59017x.getPeriod(this.f59018y).f82476c;
        ArrayList arrayList = new ArrayList();
        for (t tVar : list) {
            TrackGroupInfo trackGroupInfo = this.f59006m[this.f59005l.indexOf(tVar.getTrackGroup())];
            if (trackGroupInfo.f59022c == 0) {
                int[] iArr = trackGroupInfo.f59020a;
                int length = tVar.length();
                int[] iArr2 = new int[length];
                for (int i10 = 0; i10 < tVar.length(); i10++) {
                    iArr2[i10] = tVar.getIndexInTrackGroup(i10);
                }
                Arrays.sort(iArr2);
                int size = ((s7.a) list2.get(iArr[0])).f82445c.size();
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < length; i13++) {
                    int i14 = iArr2[i13];
                    while (true) {
                        int i15 = i12 + size;
                        if (i14 >= i15) {
                            i11++;
                            size = ((s7.a) list2.get(iArr[i11])).f82445c.size();
                            i12 = i15;
                        }
                    }
                    arrayList.add(new StreamKey(this.f59018y, iArr[i11], i14 - i12));
                }
            }
        }
        return arrayList;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return this.f59005l;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        return this.f59016w.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        this.f59003j.maybeThrowError();
    }

    @Override // a8.h.b
    public synchronized void onSampleStreamReleased(a8.h hVar) {
        j.c cVar = (j.c) this.f59009p.remove(hVar);
        if (cVar != null) {
            cVar.release();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f59013t = aVar;
        aVar.onPrepared(this);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        for (a8.h hVar : this.f59014u) {
            if (hVar.consumeInitialDiscontinuity()) {
                return this.B;
            }
        }
        return -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        for (a8.h hVar : this.f59014u) {
            if (!hVar.isLoading()) {
                hVar.discardUpstreamSamplesForClippedDuration(this.f59017x.getPeriodDurationUs(this.f59018y));
            }
        }
        this.f59016w.reevaluateBuffer(j10);
    }

    public void release() {
        this.f59008o.release();
        for (a8.h hVar : this.f59014u) {
            hVar.release(this);
        }
        this.f59013t = null;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        for (a8.h hVar : this.f59014u) {
            hVar.seekToUs(j10);
        }
        for (i iVar : this.f59015v) {
            iVar.seekToUs(j10);
        }
        return j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        int[] iArrM = m(tVarArr);
        t(tVarArr, zArr, w0VarArr);
        u(tVarArr, w0VarArr, iArrM);
        v(tVarArr, w0VarArr, zArr2, j10, iArrM);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (w0 w0Var : w0VarArr) {
            if (w0Var instanceof a8.h) {
                arrayList.add((a8.h) w0Var);
            } else if (w0Var instanceof i) {
                arrayList2.add((i) w0Var);
            }
        }
        a8.h[] hVarArrR = r(arrayList.size());
        this.f59014u = hVarArrR;
        arrayList.toArray(hVarArrR);
        i[] iVarArr = new i[arrayList2.size()];
        this.f59015v = iVarArr;
        arrayList2.toArray(iVarArr);
        this.f59016w = this.f59007n.create(arrayList, Lists.transform(arrayList, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.dash.c
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return DashMediaPeriod.p((a8.h) obj);
            }
        }));
        if (this.A) {
            this.A = false;
            this.B = j10;
        }
        return j10;
    }

    public void updateManifest(s7.c cVar, int i10) {
        this.f59017x = cVar;
        this.f59018y = i10;
        this.f59008o.updateManifest(cVar);
        a8.h[] hVarArr = this.f59014u;
        if (hVarArr != null) {
            for (a8.h hVar : hVarArr) {
                ((b) hVar.getChunkSource()).updateManifest(cVar, i10);
            }
            this.f59013t.onContinueLoadingRequested(this);
        }
        this.f59019z = cVar.getPeriod(i10).f82477d;
        for (i iVar : this.f59015v) {
            Iterator it = this.f59019z.iterator();
            while (true) {
                if (it.hasNext()) {
                    s7.e eVar = (s7.e) it.next();
                    if (eVar.id().equals(iVar.eventStreamId())) {
                        iVar.updateEventStream(eVar, cVar.f82456d && i10 == cVar.getPeriodCount() - 1);
                    }
                }
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(a8.h hVar) {
        this.f59013t.onContinueLoadingRequested(this);
    }
}
