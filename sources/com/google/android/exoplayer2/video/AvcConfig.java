package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class AvcConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25394f;

    private AvcConfig(List list, int i10, int i11, int i12, float f10, String str) {
        this.f25389a = list;
        this.f25390b = i10;
        this.f25391c = i11;
        this.f25392d = i12;
        this.f25393e = f10;
        this.f25394f = str;
    }

    private static byte[] a(com.google.android.exoplayer2.util.q qVar) {
        int unsignedShort = qVar.readUnsignedShort();
        int position = qVar.getPosition();
        qVar.skipBytes(unsignedShort);
        return CodecSpecificDataUtil.buildNalUnit(qVar.getData(), position, unsignedShort);
    }

    public static AvcConfig parse(com.google.android.exoplayer2.util.q qVar) throws ParserException {
        int i10;
        int i11;
        float f10;
        String strBuildAvcCodecString;
        try {
            qVar.skipBytes(4);
            int unsignedByte = (qVar.readUnsignedByte() & 3) + 1;
            if (unsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int unsignedByte2 = qVar.readUnsignedByte() & 31;
            for (int i12 = 0; i12 < unsignedByte2; i12++) {
                arrayList.add(a(qVar));
            }
            int unsignedByte3 = qVar.readUnsignedByte();
            for (int i13 = 0; i13 < unsignedByte3; i13++) {
                arrayList.add(a(qVar));
            }
            if (unsignedByte2 > 0) {
                NalUnitUtil.c spsNalUnit = NalUnitUtil.parseSpsNalUnit((byte[]) arrayList.get(0), unsignedByte, ((byte[]) arrayList.get(0)).length);
                int i14 = spsNalUnit.f25259f;
                int i15 = spsNalUnit.f25260g;
                float f11 = spsNalUnit.f25261h;
                strBuildAvcCodecString = CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.f25254a, spsNalUnit.f25255b, spsNalUnit.f25256c);
                i10 = i14;
                i11 = i15;
                f10 = f11;
            } else {
                i10 = -1;
                i11 = -1;
                f10 = 1.0f;
                strBuildAvcCodecString = null;
            }
            return new AvcConfig(arrayList, unsignedByte, i10, i11, f10, strBuildAvcCodecString);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e10);
        }
    }
}
