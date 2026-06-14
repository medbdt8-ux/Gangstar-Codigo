package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f22087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f22088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f22089d;

    public c() {
        super(new com.google.android.exoplayer2.extractor.c());
        this.f22087b = -9223372036854775807L;
        this.f22088c = new long[0];
        this.f22089d = new long[0];
    }

    private static Boolean c(q qVar) {
        return Boolean.valueOf(qVar.readUnsignedByte() == 1);
    }

    private static Object d(q qVar, int i10) {
        if (i10 == 0) {
            return f(qVar);
        }
        if (i10 == 1) {
            return c(qVar);
        }
        if (i10 == 2) {
            return j(qVar);
        }
        if (i10 == 3) {
            return h(qVar);
        }
        if (i10 == 8) {
            return g(qVar);
        }
        if (i10 == 10) {
            return i(qVar);
        }
        if (i10 != 11) {
            return null;
        }
        return e(qVar);
    }

    private static Date e(q qVar) {
        Date date = new Date((long) f(qVar).doubleValue());
        qVar.skipBytes(2);
        return date;
    }

    private static Double f(q qVar) {
        return Double.valueOf(Double.longBitsToDouble(qVar.readLong()));
    }

    private static HashMap g(q qVar) {
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        HashMap map = new HashMap(unsignedIntToInt);
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            String strJ = j(qVar);
            Object objD = d(qVar, k(qVar));
            if (objD != null) {
                map.put(strJ, objD);
            }
        }
        return map;
    }

    private static HashMap h(q qVar) {
        HashMap map = new HashMap();
        while (true) {
            String strJ = j(qVar);
            int iK = k(qVar);
            if (iK == 9) {
                return map;
            }
            Object objD = d(qVar, iK);
            if (objD != null) {
                map.put(strJ, objD);
            }
        }
    }

    private static ArrayList i(q qVar) {
        int unsignedIntToInt = qVar.readUnsignedIntToInt();
        ArrayList arrayList = new ArrayList(unsignedIntToInt);
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            Object objD = d(qVar, k(qVar));
            if (objD != null) {
                arrayList.add(objD);
            }
        }
        return arrayList;
    }

    private static String j(q qVar) {
        int unsignedShort = qVar.readUnsignedShort();
        int position = qVar.getPosition();
        qVar.skipBytes(unsignedShort);
        return new String(qVar.getData(), position, unsignedShort);
    }

    private static int k(q qVar) {
        return qVar.readUnsignedByte();
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(q qVar, long j10) {
        if (k(qVar) != 2 || !"onMetaData".equals(j(qVar)) || qVar.bytesLeft() == 0 || k(qVar) != 8) {
            return false;
        }
        HashMap mapG = g(qVar);
        Object obj = mapG.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f22087b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapG.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f22088c = new long[size];
                this.f22089d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f22088c = new long[0];
                        this.f22089d = new long[0];
                        break;
                    }
                    this.f22088c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f22089d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long getDurationUs() {
        return this.f22087b;
    }

    public long[] getKeyFrameTagPositions() {
        return this.f22089d;
    }

    public long[] getKeyFrameTimesUs() {
        return this.f22088c;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
