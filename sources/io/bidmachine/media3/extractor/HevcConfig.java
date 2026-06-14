package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class HevcConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f61554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f61556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f61557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f61558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f61559m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f61560n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final NalUnitUtil.k f61561o;

    private HevcConfig(List list, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f10, int i20, String str, NalUnitUtil.k kVar) {
        this.f61547a = list;
        this.f61548b = i10;
        this.f61549c = i11;
        this.f61550d = i12;
        this.f61551e = i13;
        this.f61552f = i14;
        this.f61553g = i15;
        this.f61554h = i16;
        this.f61555i = i17;
        this.f61556j = i18;
        this.f61557k = i19;
        this.f61558l = f10;
        this.f61559m = i20;
        this.f61560n = str;
        this.f61561o = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static HevcConfig a(v vVar, boolean z10, NalUnitUtil.k kVar) throws ParserException {
        int i10;
        int i11;
        NalUnitUtil.g h265Sei3dRefDisplayInfo;
        int i12;
        int i13;
        int i14;
        int i15;
        try {
            if (z10) {
                vVar.skipBytes(4);
            } else {
                vVar.skipBytes(21);
            }
            int unsignedByte = vVar.readUnsignedByte() & 3;
            int unsignedByte2 = vVar.readUnsignedByte();
            int position = vVar.getPosition();
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < unsignedByte2; i18++) {
                vVar.skipBytes(1);
                int unsignedShort = vVar.readUnsignedShort();
                for (int i19 = 0; i19 < unsignedShort; i19++) {
                    int unsignedShort2 = vVar.readUnsignedShort();
                    i17 += unsignedShort2 + 4;
                    vVar.skipBytes(unsignedShort2);
                }
            }
            vVar.setPosition(position);
            byte[] bArr = new byte[i17];
            NalUnitUtil.k kVar2 = kVar;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            int i25 = -1;
            int i26 = -1;
            int i27 = -1;
            int i28 = -1;
            int i29 = -1;
            float f10 = 1.0f;
            String strBuildHevcCodecString = null;
            int i30 = 0;
            int i31 = 0;
            while (i30 < unsignedByte2) {
                int unsignedByte3 = vVar.readUnsignedByte() & 63;
                int unsignedShort3 = vVar.readUnsignedShort();
                int i32 = i16;
                NalUnitUtil.k h265VpsNalUnit = kVar2;
                while (i32 < unsignedShort3) {
                    int unsignedShort4 = vVar.readUnsignedShort();
                    byte[] bArr2 = NalUnitUtil.f58156a;
                    int i33 = unsignedByte2;
                    System.arraycopy(bArr2, i16, bArr, i31, bArr2.length);
                    int length = i31 + bArr2.length;
                    System.arraycopy(vVar.getData(), vVar.getPosition(), bArr, length, unsignedShort4);
                    if (unsignedByte3 == 32 && i32 == 0) {
                        h265VpsNalUnit = NalUnitUtil.parseH265VpsNalUnit(bArr, length, length + unsignedShort4);
                        i11 = i16;
                        i10 = unsignedShort3;
                    } else if (unsignedByte3 == 33 && i32 == 0) {
                        NalUnitUtil.h h265SpsNalUnit = NalUnitUtil.parseH265SpsNalUnit(bArr, length, length + unsignedShort4, h265VpsNalUnit);
                        int i34 = h265SpsNalUnit.f58190b + 1;
                        int i35 = h265SpsNalUnit.f58196h;
                        int i36 = h265SpsNalUnit.f58197i;
                        i23 = h265SpsNalUnit.f58193e + 8;
                        i24 = h265SpsNalUnit.f58194f + 8;
                        int i37 = h265SpsNalUnit.f58200l;
                        int i38 = h265SpsNalUnit.f58201m;
                        int i39 = h265SpsNalUnit.f58202n;
                        float f11 = h265SpsNalUnit.f58198j;
                        int i40 = h265SpsNalUnit.f58199k;
                        NalUnitUtil.c cVar = h265SpsNalUnit.f58191c;
                        if (cVar != null) {
                            i12 = i40;
                            i13 = i34;
                            i10 = unsignedShort3;
                            i14 = i36;
                            i15 = i35;
                            strBuildHevcCodecString = CodecSpecificDataUtil.buildHevcCodecString(cVar.f58165a, cVar.f58166b, cVar.f58167c, cVar.f58168d, cVar.f58169e, cVar.f58170f);
                        } else {
                            i12 = i40;
                            i13 = i34;
                            i10 = unsignedShort3;
                            i14 = i36;
                            i15 = i35;
                        }
                        i20 = i13;
                        i21 = i15;
                        i11 = 0;
                        i25 = i37;
                        i22 = i14;
                        i29 = i12;
                        f10 = f11;
                        i27 = i39;
                        i26 = i38;
                    } else {
                        i10 = unsignedShort3;
                        if (unsignedByte3 != 39 || i32 != 0 || (h265Sei3dRefDisplayInfo = NalUnitUtil.parseH265Sei3dRefDisplayInfo(bArr, length, length + unsignedShort4)) == null || h265VpsNalUnit == null) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                            i28 = h265Sei3dRefDisplayInfo.f58183d == ((NalUnitUtil.a) h265VpsNalUnit.f58209b.get(0)).f58161b ? 4 : 5;
                        }
                    }
                    i31 = length + unsignedShort4;
                    vVar.skipBytes(unsignedShort4);
                    i32++;
                    i16 = i11;
                    unsignedByte2 = i33;
                    unsignedShort3 = i10;
                }
                i30++;
                kVar2 = h265VpsNalUnit;
            }
            return new HevcConfig(i17 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), unsignedByte + 1, i20, i21, i22, i23, i24, i25, i26, i27, i28, f10, i29, strBuildHevcCodecString, kVar2);
        } catch (ArrayIndexOutOfBoundsException e10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error parsing");
            sb2.append(z10 ? "L-HEVC config" : "HEVC config");
            throw ParserException.createForMalformedContainer(sb2.toString(), e10);
        }
    }

    public static HevcConfig parse(v vVar) throws ParserException {
        return a(vVar, false, null);
    }

    public static HevcConfig parseLayered(v vVar, NalUnitUtil.k kVar) throws ParserException {
        return a(vVar, true, kVar);
    }
}
