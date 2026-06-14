package io.odeeo.internal.t0;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.s0.u;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f75134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f75138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f75139f;

    public a(List<byte[]> list, int i10, int i11, int i12, float f10, @Nullable String str) {
        this.f75134a = list;
        this.f75135b = i10;
        this.f75136c = i11;
        this.f75137d = i12;
        this.f75138e = f10;
        this.f75139f = str;
    }

    public static byte[] a(x xVar) {
        int unsignedShort = xVar.readUnsignedShort();
        int position = xVar.getPosition();
        xVar.skipBytes(unsignedShort);
        return io.odeeo.internal.s0.e.buildNalUnit(xVar.getData(), position, unsignedShort);
    }

    public static a parse(x xVar) throws g0 {
        int i10;
        int i11;
        float f10;
        String strBuildAvcCodecString;
        try {
            xVar.skipBytes(4);
            int unsignedByte = (xVar.readUnsignedByte() & 3) + 1;
            if (unsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int unsignedByte2 = xVar.readUnsignedByte() & 31;
            for (int i12 = 0; i12 < unsignedByte2; i12++) {
                arrayList.add(a(xVar));
            }
            int unsignedByte3 = xVar.readUnsignedByte();
            for (int i13 = 0; i13 < unsignedByte3; i13++) {
                arrayList.add(a(xVar));
            }
            if (unsignedByte2 > 0) {
                u.c spsNalUnit = u.parseSpsNalUnit((byte[]) arrayList.get(0), unsignedByte, ((byte[]) arrayList.get(0)).length);
                int i14 = spsNalUnit.f74967e;
                int i15 = spsNalUnit.f74968f;
                float f11 = spsNalUnit.f74969g;
                strBuildAvcCodecString = io.odeeo.internal.s0.e.buildAvcCodecString(spsNalUnit.f74963a, spsNalUnit.f74964b, spsNalUnit.f74965c);
                i10 = i14;
                i11 = i15;
                f10 = f11;
            } else {
                i10 = -1;
                i11 = -1;
                f10 = 1.0f;
                strBuildAvcCodecString = null;
            }
            return new a(arrayList, unsignedByte, i10, i11, f10, strBuildAvcCodecString);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw g0.createForMalformedContainer("Error parsing AVC config", e10);
        }
    }
}
