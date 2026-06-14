package io.bidmachine.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.MimeTypes;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements i0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f62599b;

    public i() {
        this(0);
    }

    private d0 a(i0.b bVar) {
        return new d0(c(bVar), MimeTypes.VIDEO_MP2T);
    }

    private j0 b(i0.b bVar) {
        return new j0(c(bVar), MimeTypes.VIDEO_MP2T);
    }

    private List c(i0.b bVar) {
        String str;
        int i10;
        if (d(32)) {
            return this.f62599b;
        }
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(bVar.f62607e);
        List arrayList = this.f62599b;
        while (vVar.bytesLeft() > 0) {
            int unsignedByte = vVar.readUnsignedByte();
            int position = vVar.getPosition() + vVar.readUnsignedByte();
            if (unsignedByte == 134) {
                arrayList = new ArrayList();
                int unsignedByte2 = vVar.readUnsignedByte() & 31;
                for (int i11 = 0; i11 < unsignedByte2; i11++) {
                    String string = vVar.readString(3);
                    int unsignedByte3 = vVar.readUnsignedByte();
                    boolean z10 = (unsignedByte3 & 128) != 0;
                    if (z10) {
                        i10 = unsignedByte3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte unsignedByte4 = (byte) vVar.readUnsignedByte();
                    vVar.skipBytes(1);
                    arrayList.add(new Format.b().setSampleMimeType(str).setLanguage(string).setAccessibilityChannel(i10).setInitializationData(z10 ? CodecSpecificDataUtil.buildCea708InitializationData((unsignedByte4 & 64) != 0) : null).build());
                }
            }
            vVar.setPosition(position);
        }
        return arrayList;
    }

    private boolean d(int i10) {
        return (i10 & this.f62598a) != 0;
    }

    @Override // io.bidmachine.media3.extractor.ts.i0.c
    public SparseArray<i0> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    @Override // io.bidmachine.media3.extractor.ts.i0.c
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.bidmachine.media3.extractor.ts.i0 createPayloadReader(int r6, io.bidmachine.media3.extractor.ts.i0.b r7) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.i.createPayloadReader(int, io.bidmachine.media3.extractor.ts.i0$b):io.bidmachine.media3.extractor.ts.i0");
    }

    public i(int i10) {
        this(i10, ImmutableList.of());
    }

    public i(int i10, List<Format> list) {
        this.f62598a = i10;
        this.f62599b = list;
    }
}
