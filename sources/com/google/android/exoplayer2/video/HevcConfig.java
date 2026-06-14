package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class HevcConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f25410f;

    private HevcConfig(List list, int i10, int i11, int i12, float f10, String str) {
        this.f25405a = list;
        this.f25406b = i10;
        this.f25407c = i11;
        this.f25408d = i12;
        this.f25409e = f10;
        this.f25410f = str;
    }

    public static HevcConfig parse(com.google.android.exoplayer2.util.q qVar) throws ParserException {
        int i10;
        int i11;
        try {
            qVar.skipBytes(21);
            int unsignedByte = qVar.readUnsignedByte() & 3;
            int unsignedByte2 = qVar.readUnsignedByte();
            int position = qVar.getPosition();
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < unsignedByte2; i14++) {
                qVar.skipBytes(1);
                int unsignedShort = qVar.readUnsignedShort();
                for (int i15 = 0; i15 < unsignedShort; i15++) {
                    int unsignedShort2 = qVar.readUnsignedShort();
                    i13 += unsignedShort2 + 4;
                    qVar.skipBytes(unsignedShort2);
                }
            }
            qVar.setPosition(position);
            byte[] bArr = new byte[i13];
            int i16 = -1;
            int i17 = -1;
            float f10 = 1.0f;
            String strBuildHevcCodecString = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < unsignedByte2) {
                int unsignedByte3 = qVar.readUnsignedByte() & 63;
                int unsignedShort3 = qVar.readUnsignedShort();
                int i20 = i12;
                while (i20 < unsignedShort3) {
                    int unsignedShort4 = qVar.readUnsignedShort();
                    byte[] bArr2 = NalUnitUtil.f25237a;
                    int i21 = unsignedByte2;
                    System.arraycopy(bArr2, i12, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(qVar.getData(), qVar.getPosition(), bArr, length, unsignedShort4);
                    if (unsignedByte3 == 33 && i20 == 0) {
                        NalUnitUtil.a h265SpsNalUnit = NalUnitUtil.parseH265SpsNalUnit(bArr, length, length + unsignedShort4);
                        int i22 = h265SpsNalUnit.f25248h;
                        i17 = h265SpsNalUnit.f25249i;
                        f10 = h265SpsNalUnit.f25250j;
                        i10 = unsignedByte3;
                        i11 = unsignedShort3;
                        i16 = i22;
                        strBuildHevcCodecString = CodecSpecificDataUtil.buildHevcCodecString(h265SpsNalUnit.f25241a, h265SpsNalUnit.f25242b, h265SpsNalUnit.f25243c, h265SpsNalUnit.f25244d, h265SpsNalUnit.f25245e, h265SpsNalUnit.f25246f);
                    } else {
                        i10 = unsignedByte3;
                        i11 = unsignedShort3;
                    }
                    i19 = length + unsignedShort4;
                    qVar.skipBytes(unsignedShort4);
                    i20++;
                    unsignedByte2 = i21;
                    unsignedByte3 = i10;
                    unsignedShort3 = i11;
                    i12 = 0;
                }
                i18++;
                i12 = 0;
            }
            return new HevcConfig(i13 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), unsignedByte + 1, i16, i17, f10, strBuildHevcCodecString);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e10);
        }
    }
}
