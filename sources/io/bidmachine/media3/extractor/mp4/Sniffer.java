package io.bidmachine.media3.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.media3.extractor.mp4.Atom;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class Sniffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f62030a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, androidx.media3.extractor.mp4.Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f62030a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private static e8.p b(e8.f fVar, boolean z10, boolean z11) throws IOException {
        int i10;
        int i11;
        int i12;
        boolean z12;
        int[] iArr;
        long length = fVar.getLength();
        long j10 = -1;
        long j11 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j11 = length;
        }
        int i13 = (int) j11;
        v vVar = new v(64);
        int i14 = 0;
        int i15 = 0;
        boolean z13 = false;
        while (i15 < i13) {
            vVar.reset(8);
            if (!fVar.peekFully(vVar.getData(), i14, 8, true)) {
                break;
            }
            long unsignedInt = vVar.readUnsignedInt();
            int i16 = vVar.readInt();
            if (unsignedInt == 1) {
                fVar.peekFully(vVar.getData(), 8, 8);
                i11 = 16;
                vVar.setLimit(16);
                unsignedInt = vVar.readLong();
            } else {
                if (unsignedInt == 0) {
                    long length2 = fVar.getLength();
                    if (length2 != j10) {
                        unsignedInt = (length2 - fVar.getPeekPosition()) + ((long) 8);
                    }
                }
                i11 = 8;
            }
            long j12 = unsignedInt;
            long j13 = i11;
            if (j12 < j13) {
                return new a(i16, j12, i11);
            }
            i15 += i11;
            if (i16 == 1836019574) {
                i13 += (int) j12;
                if (length != -1 && i13 > length) {
                    i13 = (int) length;
                }
            } else {
                if (i16 == 1836019558 || i16 == 1836475768) {
                    i10 = 1;
                    break;
                }
                long j14 = length;
                if (i16 == 1835295092) {
                    z13 = true;
                }
                if ((((long) i15) + j12) - j13 >= i13) {
                    i10 = 0;
                    break;
                }
                int i17 = (int) (j12 - j13);
                i15 += i17;
                if (i16 != 1718909296) {
                    i12 = 0;
                    if (i17 != 0) {
                        fVar.advancePeekPosition(i17);
                    }
                } else {
                    if (i17 < 8) {
                        return new a(i16, i17, 8);
                    }
                    vVar.reset(i17);
                    i12 = 0;
                    fVar.peekFully(vVar.getData(), 0, i17);
                    int i18 = vVar.readInt();
                    if (a(i18, z11)) {
                        z13 = true;
                    }
                    vVar.skipBytes(4);
                    int iBytesLeft = vVar.bytesLeft() / 4;
                    if (!z13 && iBytesLeft > 0) {
                        iArr = new int[iBytesLeft];
                        int i19 = 0;
                        while (true) {
                            if (i19 >= iBytesLeft) {
                                z12 = z13;
                                break;
                            }
                            int i20 = vVar.readInt();
                            iArr[i19] = i20;
                            if (a(i20, z11)) {
                                z12 = true;
                                break;
                            }
                            i19++;
                        }
                    } else {
                        z12 = z13;
                        iArr = null;
                    }
                    if (!z12) {
                        return new q(i18, iArr);
                    }
                    z13 = z12;
                }
                i14 = i12;
                length = j14;
            }
            j10 = -1;
        }
        i10 = i14;
        if (!z13) {
            return k.f62045a;
        }
        if (z10 != i10) {
            return i10 != 0 ? g.f62041b : g.f62042c;
        }
        return null;
    }

    @Nullable
    public static e8.p sniffFragmented(e8.f fVar) throws IOException {
        return b(fVar, true, false);
    }

    @Nullable
    public static e8.p sniffUnfragmented(e8.f fVar, boolean z10) throws IOException {
        return b(fVar, false, z10);
    }
}
