package com.google.android.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class Sniffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f22295a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, androidx.media3.extractor.mp4.Atom.TYPE_avc1, androidx.media3.extractor.mp4.Atom.TYPE_hvc1, androidx.media3.extractor.mp4.Atom.TYPE_hev1, androidx.media3.extractor.mp4.Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, androidx.media3.extractor.mp4.Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f22295a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(l2.g gVar, boolean z10, boolean z11) throws IOException {
        boolean z12;
        boolean z13;
        boolean z14;
        int i10;
        boolean z15;
        boolean z16;
        long length = gVar.getLength();
        long j10 = -1;
        int i11 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j11 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i11 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j11 = length;
        }
        int i12 = (int) j11;
        q qVar = new q(64);
        boolean z17 = false;
        int i13 = 0;
        boolean z18 = false;
        while (i13 < i12) {
            qVar.reset(8);
            if (!gVar.peekFully(qVar.getData(), z17 ? 1 : 0, 8, true)) {
                break;
            }
            long unsignedInt = qVar.readUnsignedInt();
            int i14 = qVar.readInt();
            if (unsignedInt == 1) {
                gVar.peekFully(qVar.getData(), 8, 8);
                qVar.setLimit(16);
                i10 = 16;
                unsignedInt = qVar.readLong();
            } else {
                if (unsignedInt == 0) {
                    long length2 = gVar.getLength();
                    if (length2 != j10) {
                        unsignedInt = (length2 - gVar.getPeekPosition()) + ((long) 8);
                    }
                }
                i10 = 8;
            }
            long j12 = i10;
            if (unsignedInt < j12) {
                return z17;
            }
            i13 += i10;
            if (i14 == 1836019574) {
                i12 += (int) unsignedInt;
                if (i11 != 0 && i12 > length) {
                    i12 = (int) length;
                }
            } else {
                if (i14 == 1836019558 || i14 == 1836475768) {
                    z12 = z17 ? 1 : 0;
                    z13 = true;
                    z14 = true;
                    break;
                }
                int i15 = i11;
                if ((((long) i13) + unsignedInt) - j12 >= i12) {
                    z12 = false;
                    z13 = true;
                    break;
                }
                int i16 = (int) (unsignedInt - j12);
                i13 += i16;
                if (i14 != 1718909296) {
                    z15 = false;
                    z18 = z18;
                    if (i16 != 0) {
                        gVar.advancePeekPosition(i16);
                        z18 = z18;
                    }
                } else {
                    if (i16 < 8) {
                        return false;
                    }
                    qVar.reset(i16);
                    gVar.peekFully(qVar.getData(), 0, i16);
                    int i17 = i16 / 4;
                    int i18 = 0;
                    while (true) {
                        if (i18 >= i17) {
                            z16 = z18;
                            break;
                        }
                        if (i18 == 1) {
                            qVar.skipBytes(4);
                        } else if (a(qVar.readInt(), z11)) {
                            z16 = true;
                            break;
                        }
                        i18++;
                    }
                    if (!z16) {
                        return false;
                    }
                    z15 = false;
                    z18 = z16;
                }
                z17 = z15;
                i11 = i15;
            }
            j10 = -1;
            z18 = z18;
        }
        z12 = z17 ? 1 : 0;
        z13 = true;
        z14 = z12 ? 1 : 0;
        return (z18 && z10 == z14) ? z13 : z12;
    }

    public static boolean sniffFragmented(l2.g gVar) throws IOException {
        return b(gVar, true, false);
    }

    public static boolean sniffUnfragmented(l2.g gVar) throws IOException {
        return b(gVar, false, false);
    }

    public static boolean sniffUnfragmented(l2.g gVar, boolean z10) throws IOException {
        return b(gVar, false, z10);
    }
}
