package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements g0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f22628b;

    public i() {
        this(0);
    }

    private b0 a(g0.b bVar) {
        return new b0(c(bVar));
    }

    private h0 b(g0.b bVar) {
        return new h0(c(bVar));
    }

    private List c(g0.b bVar) {
        String str;
        int i10;
        if (d(32)) {
            return this.f22628b;
        }
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(bVar.f22606d);
        List arrayList = this.f22628b;
        while (qVar.bytesLeft() > 0) {
            int unsignedByte = qVar.readUnsignedByte();
            int position = qVar.getPosition() + qVar.readUnsignedByte();
            if (unsignedByte == 134) {
                arrayList = new ArrayList();
                int unsignedByte2 = qVar.readUnsignedByte() & 31;
                for (int i11 = 0; i11 < unsignedByte2; i11++) {
                    String string = qVar.readString(3);
                    int unsignedByte3 = qVar.readUnsignedByte();
                    boolean z10 = (unsignedByte3 & 128) != 0;
                    if (z10) {
                        i10 = unsignedByte3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte unsignedByte4 = (byte) qVar.readUnsignedByte();
                    qVar.skipBytes(1);
                    arrayList.add(new Format.b().setSampleMimeType(str).setLanguage(string).setAccessibilityChannel(i10).setInitializationData(z10 ? CodecSpecificDataUtil.buildCea708InitializationData((unsignedByte4 & 64) != 0) : null).build());
                }
            }
            qVar.setPosition(position);
        }
        return arrayList;
    }

    private boolean d(int i10) {
        return (i10 & this.f22627a) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0.c
    public SparseArray<g0> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0.c
    @Nullable
    public g0 createPayloadReader(int i10, g0.b bVar) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new v(new s(bVar.f22604b));
            }
            if (i10 == 21) {
                return new v(new q());
            }
            if (i10 == 27) {
                if (d(4)) {
                    return null;
                }
                return new v(new o(a(bVar), d(1), d(8)));
            }
            if (i10 == 36) {
                return new v(new p(a(bVar)));
            }
            if (i10 == 89) {
                return new v(new k(bVar.f22605c));
            }
            if (i10 != 138) {
                if (i10 == 172) {
                    return new v(new f(bVar.f22604b));
                }
                if (i10 == 257) {
                    return new a0(new u(MimeTypes.APPLICATION_AIT));
                }
                if (i10 == 134) {
                    if (d(16)) {
                        return null;
                    }
                    return new a0(new u("application/x-scte35"));
                }
                if (i10 != 135) {
                    switch (i10) {
                        case 15:
                            if (!d(2)) {
                                break;
                            }
                            break;
                        case 16:
                            break;
                        case 17:
                            if (!d(2)) {
                                break;
                            }
                            break;
                        default:
                            switch (i10) {
                                case 130:
                                    if (!d(64)) {
                                    }
                                    break;
                            }
                            break;
                    }
                    return null;
                }
                return new v(new c(bVar.f22604b));
            }
            return new v(new j(bVar.f22604b));
        }
        return new v(new m(b(bVar)));
    }

    public i(int i10) {
        this(i10, ImmutableList.of());
    }

    public i(int i10, List<Format> list) {
        this.f22627a = i10;
        this.f22628b = list;
    }
}
