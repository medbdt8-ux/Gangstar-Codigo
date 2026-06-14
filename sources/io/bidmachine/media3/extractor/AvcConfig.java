package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.NalUnitUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class AvcConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f61499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f61501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f61502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f61503l;

    private AvcConfig(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, String str) {
        this.f61492a = list;
        this.f61493b = i10;
        this.f61494c = i11;
        this.f61495d = i12;
        this.f61496e = i13;
        this.f61497f = i14;
        this.f61498g = i15;
        this.f61499h = i16;
        this.f61500i = i17;
        this.f61501j = i18;
        this.f61502k = f10;
        this.f61503l = str;
    }

    private static byte[] a(v vVar) {
        int unsignedShort = vVar.readUnsignedShort();
        int position = vVar.getPosition();
        vVar.skipBytes(unsignedShort);
        return CodecSpecificDataUtil.buildNalUnit(vVar.getData(), position, unsignedShort);
    }

    public static AvcConfig parse(v vVar) throws ParserException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        String strBuildAvcCodecString;
        int i17;
        try {
            vVar.skipBytes(4);
            int unsignedByte = (vVar.readUnsignedByte() & 3) + 1;
            if (unsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int unsignedByte2 = vVar.readUnsignedByte() & 31;
            for (int i18 = 0; i18 < unsignedByte2; i18++) {
                arrayList.add(a(vVar));
            }
            int unsignedByte3 = vVar.readUnsignedByte();
            for (int i19 = 0; i19 < unsignedByte3; i19++) {
                arrayList.add(a(vVar));
            }
            if (unsignedByte2 > 0) {
                NalUnitUtil.m spsNalUnit = NalUnitUtil.parseSpsNalUnit((byte[]) arrayList.get(0), NalUnitUtil.f58156a.length, ((byte[]) arrayList.get(0)).length);
                int i20 = spsNalUnit.f58221f;
                int i21 = spsNalUnit.f58222g;
                int i22 = spsNalUnit.f58224i + 8;
                int i23 = spsNalUnit.f58225j + 8;
                int i24 = spsNalUnit.f58232q;
                int i25 = spsNalUnit.f58233r;
                int i26 = spsNalUnit.f58234s;
                int i27 = spsNalUnit.f58235t;
                float f11 = spsNalUnit.f58223h;
                strBuildAvcCodecString = CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.f58216a, spsNalUnit.f58217b, spsNalUnit.f58218c);
                i16 = i26;
                i17 = i27;
                f10 = f11;
                i13 = i23;
                i14 = i24;
                i15 = i25;
                i10 = i20;
                i11 = i21;
                i12 = i22;
            } else {
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = -1;
                i16 = -1;
                f10 = 1.0f;
                strBuildAvcCodecString = null;
                i17 = 16;
            }
            return new AvcConfig(arrayList, unsignedByte, i10, i11, i12, i13, i14, i15, i16, i17, f10, strBuildAvcCodecString);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e10);
        }
    }
}
