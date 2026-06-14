package io.bidmachine.media3.extractor.flv;

import io.bidmachine.media3.common.util.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class c extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f61696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f61697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f61698d;

    public c() {
        super(new io.bidmachine.media3.extractor.c());
        this.f61696b = -9223372036854775807L;
        this.f61697c = new long[0];
        this.f61698d = new long[0];
    }

    private static Boolean c(v vVar) {
        return Boolean.valueOf(vVar.readUnsignedByte() == 1);
    }

    private static Object d(v vVar, int i10) {
        if (i10 == 0) {
            return f(vVar);
        }
        if (i10 == 1) {
            return c(vVar);
        }
        if (i10 == 2) {
            return j(vVar);
        }
        if (i10 == 3) {
            return h(vVar);
        }
        if (i10 == 8) {
            return g(vVar);
        }
        if (i10 == 10) {
            return i(vVar);
        }
        if (i10 != 11) {
            return null;
        }
        return e(vVar);
    }

    private static Date e(v vVar) {
        Date date = new Date((long) f(vVar).doubleValue());
        vVar.skipBytes(2);
        return date;
    }

    private static Double f(v vVar) {
        return Double.valueOf(Double.longBitsToDouble(vVar.readLong()));
    }

    private static HashMap g(v vVar) {
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        HashMap map = new HashMap(unsignedIntToInt);
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            String strJ = j(vVar);
            Object objD = d(vVar, k(vVar));
            if (objD != null) {
                map.put(strJ, objD);
            }
        }
        return map;
    }

    private static HashMap h(v vVar) {
        HashMap map = new HashMap();
        while (true) {
            String strJ = j(vVar);
            int iK = k(vVar);
            if (iK == 9) {
                return map;
            }
            Object objD = d(vVar, iK);
            if (objD != null) {
                map.put(strJ, objD);
            }
        }
    }

    private static ArrayList i(v vVar) {
        int unsignedIntToInt = vVar.readUnsignedIntToInt();
        ArrayList arrayList = new ArrayList(unsignedIntToInt);
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            Object objD = d(vVar, k(vVar));
            if (objD != null) {
                arrayList.add(objD);
            }
        }
        return arrayList;
    }

    private static String j(v vVar) {
        int unsignedShort = vVar.readUnsignedShort();
        int position = vVar.getPosition();
        vVar.skipBytes(unsignedShort);
        return new String(vVar.getData(), position, unsignedShort);
    }

    private static int k(v vVar) {
        return vVar.readUnsignedByte();
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean a(v vVar) {
        return true;
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar, long j10) {
        if (k(vVar) != 2 || !"onMetaData".equals(j(vVar)) || vVar.bytesLeft() == 0 || k(vVar) != 8) {
            return false;
        }
        HashMap mapG = g(vVar);
        Object obj = mapG.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f61696b = (long) (dDoubleValue * 1000000.0d);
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
                this.f61697c = new long[size];
                this.f61698d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f61697c = new long[0];
                        this.f61698d = new long[0];
                        break;
                    }
                    this.f61697c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f61698d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long getDurationUs() {
        return this.f61696b;
    }

    public long[] getKeyFrameTagPositions() {
        return this.f61698d;
    }

    public long[] getKeyFrameTimesUs() {
        return this.f61697c;
    }

    @Override // io.bidmachine.media3.extractor.flv.TagPayloadReader
    public void seek() {
    }
}
