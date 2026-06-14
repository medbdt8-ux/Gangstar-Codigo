package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.r;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    public static final String[] f73709a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    @Nullable
    public static io.odeeo.internal.z.e a(int i10, x xVar) {
        int i11 = xVar.readInt();
        if (xVar.readInt() == 1684108385) {
            xVar.skipBytes(8);
            String nullTerminatedString = xVar.readNullTerminatedString(i11 - 16);
            return new io.odeeo.internal.z.e("und", nullTerminatedString, nullTerminatedString);
        }
        p.w("MetadataUtil", "Failed to parse comment attribute: " + a.getAtomTypeString(i10));
        return null;
    }

    @Nullable
    public static io.odeeo.internal.z.l b(int i10, String str, x xVar) {
        int i11 = xVar.readInt();
        if (xVar.readInt() == 1684108385) {
            xVar.skipBytes(8);
            return new io.odeeo.internal.z.l(str, null, xVar.readNullTerminatedString(i11 - 16));
        }
        p.w("MetadataUtil", "Failed to parse text attribute: " + a.getAtomTypeString(i10));
        return null;
    }

    public static int c(x xVar) {
        xVar.skipBytes(4);
        if (xVar.readInt() == 1684108385) {
            xVar.skipBytes(8);
            return xVar.readUnsignedByte();
        }
        p.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    @Nullable
    public static a.b parseIlstElement(x xVar) {
        int position = xVar.getPosition() + xVar.readInt();
        int i10 = xVar.readInt();
        int i11 = (i10 >> 24) & 255;
        try {
            if (i11 == 169 || i11 == 253) {
                int i12 = 16777215 & i10;
                if (i12 == 6516084) {
                    return a(i10, xVar);
                }
                if (i12 == 7233901 || i12 == 7631467) {
                    return b(i10, "TIT2", xVar);
                }
                if (i12 == 6516589 || i12 == 7828084) {
                    return b(i10, "TCOM", xVar);
                }
                if (i12 == 6578553) {
                    return b(i10, "TDRC", xVar);
                }
                if (i12 == 4280916) {
                    return b(i10, "TPE1", xVar);
                }
                if (i12 == 7630703) {
                    return b(i10, "TSSE", xVar);
                }
                if (i12 == 6384738) {
                    return b(i10, "TALB", xVar);
                }
                if (i12 == 7108978) {
                    return b(i10, "USLT", xVar);
                }
                if (i12 == 6776174) {
                    return b(i10, "TCON", xVar);
                }
                if (i12 == 6779504) {
                    return b(i10, "TIT1", xVar);
                }
            } else {
                if (i10 == 1735291493) {
                    return b(xVar);
                }
                if (i10 == 1684632427) {
                    return a(i10, "TPOS", xVar);
                }
                if (i10 == 1953655662) {
                    return a(i10, "TRCK", xVar);
                }
                if (i10 == 1953329263) {
                    return a(i10, "TBPM", xVar, true, false);
                }
                if (i10 == 1668311404) {
                    return a(i10, "TCMP", xVar, true, true);
                }
                if (i10 == 1668249202) {
                    return a(xVar);
                }
                if (i10 == 1631670868) {
                    return b(i10, "TPE2", xVar);
                }
                if (i10 == 1936682605) {
                    return b(i10, "TSOT", xVar);
                }
                if (i10 == 1936679276) {
                    return b(i10, "TSO2", xVar);
                }
                if (i10 == 1936679282) {
                    return b(i10, "TSOA", xVar);
                }
                if (i10 == 1936679265) {
                    return b(i10, "TSOP", xVar);
                }
                if (i10 == 1936679791) {
                    return b(i10, "TSOC", xVar);
                }
                if (i10 == 1920233063) {
                    return a(i10, "ITUNESADVISORY", xVar, false, false);
                }
                if (i10 == 1885823344) {
                    return a(i10, "ITUNESGAPLESS", xVar, false, true);
                }
                if (i10 == 1936683886) {
                    return b(i10, "TVSHOWSORT", xVar);
                }
                if (i10 == 1953919848) {
                    return b(i10, "TVSHOW", xVar);
                }
                if (i10 == 757935405) {
                    return a(xVar, position);
                }
            }
            p.d("MetadataUtil", "Skipped unknown metadata entry: " + a.getAtomTypeString(i10));
            xVar.setPosition(position);
            return null;
        } finally {
            xVar.setPosition(position);
        }
    }

    @Nullable
    public static io.odeeo.internal.a0.a parseMdtaMetadataEntryFromIlst(x xVar, int i10, String str) {
        while (true) {
            int position = xVar.getPosition();
            if (position >= i10) {
                return null;
            }
            int i11 = xVar.readInt();
            if (xVar.readInt() == 1684108385) {
                int i12 = xVar.readInt();
                int i13 = xVar.readInt();
                int i14 = i11 - 16;
                byte[] bArr = new byte[i14];
                xVar.readBytes(bArr, 0, i14);
                return new io.odeeo.internal.a0.a(str, bArr, i13, i12);
            }
            xVar.setPosition(position + i11);
        }
    }

    public static void setFormatGaplessInfo(int i10, r rVar, t.b bVar) {
        if (i10 == 1 && rVar.hasGaplessInfo()) {
            bVar.setEncoderDelay(rVar.f72558a).setEncoderPadding(rVar.f72559b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setFormatMetadata(int r5, @androidx.annotation.Nullable io.odeeo.internal.u.a r6, @androidx.annotation.Nullable io.odeeo.internal.u.a r7, io.odeeo.internal.d.t.b r8, io.odeeo.internal.u.a... r9) {
        /*
            io.odeeo.internal.u.a r0 = new io.odeeo.internal.u.a
            r1 = 0
            io.odeeo.internal.u.a$b[] r2 = new io.odeeo.internal.u.a.b[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3b
            goto L3c
        Le:
            r6 = 2
            if (r5 != r6) goto L3b
            if (r7 == 0) goto L3b
            r5 = r1
        L14:
            int r6 = r7.length()
            if (r5 >= r6) goto L3b
            io.odeeo.internal.u.a$b r6 = r7.get(r5)
            boolean r3 = r6 instanceof io.odeeo.internal.a0.a
            if (r3 == 0) goto L39
            io.odeeo.internal.a0.a r6 = (io.odeeo.internal.a0.a) r6
            java.lang.String r3 = r6.f70274a
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            io.odeeo.internal.u.a r5 = new io.odeeo.internal.u.a
            io.odeeo.internal.u.a$b[] r7 = new io.odeeo.internal.u.a.b[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3c
        L39:
            int r5 = r5 + r2
            goto L14
        L3b:
            r6 = r0
        L3c:
            int r5 = r9.length
        L3d:
            if (r1 >= r5) goto L47
            r7 = r9[r1]
            io.odeeo.internal.u.a r6 = r6.copyWithAppendedEntriesFrom(r7)
            int r1 = r1 + r2
            goto L3d
        L47:
            int r5 = r6.length()
            if (r5 <= 0) goto L50
            r8.setMetadata(r6)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p.f.setFormatMetadata(int, io.odeeo.internal.u.a, io.odeeo.internal.u.a, io.odeeo.internal.d.t$b, io.odeeo.internal.u.a[]):void");
    }

    @Nullable
    public static io.odeeo.internal.z.h a(int i10, String str, x xVar, boolean z10, boolean z11) {
        int iC = c(xVar);
        if (z11) {
            iC = Math.min(1, iC);
        }
        if (iC >= 0) {
            if (z10) {
                return new io.odeeo.internal.z.l(str, null, Integer.toString(iC));
            }
            return new io.odeeo.internal.z.e("und", str, Integer.toString(iC));
        }
        p.w("MetadataUtil", "Failed to parse uint8 attribute: " + a.getAtomTypeString(i10));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.z.l b(io.odeeo.internal.s0.x r3) {
        /*
            int r3 = c(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = io.odeeo.internal.p.f.f73709a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            io.odeeo.internal.z.l r1 = new io.odeeo.internal.z.l
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            io.odeeo.internal.s0.p.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.p.f.b(io.odeeo.internal.s0.x):io.odeeo.internal.z.l");
    }

    @Nullable
    public static io.odeeo.internal.z.l a(int i10, String str, x xVar) {
        int i11 = xVar.readInt();
        if (xVar.readInt() == 1684108385 && i11 >= 22) {
            xVar.skipBytes(10);
            int unsignedShort = xVar.readUnsignedShort();
            if (unsignedShort > 0) {
                String str2 = "" + unsignedShort;
                int unsignedShort2 = xVar.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    str2 = str2 + "/" + unsignedShort2;
                }
                return new io.odeeo.internal.z.l(str, null, str2);
            }
        }
        p.w("MetadataUtil", "Failed to parse index/count attribute: " + a.getAtomTypeString(i10));
        return null;
    }

    @Nullable
    public static io.odeeo.internal.z.a a(x xVar) {
        String str;
        int i10 = xVar.readInt();
        if (xVar.readInt() == 1684108385) {
            int fullAtomFlags = a.parseFullAtomFlags(xVar.readInt());
            if (fullAtomFlags == 13) {
                str = MimeTypes.IMAGE_JPEG;
            } else {
                str = fullAtomFlags == 14 ? MimeTypes.IMAGE_PNG : null;
            }
            if (str == null) {
                p.w("MetadataUtil", "Unrecognized cover art flags: " + fullAtomFlags);
                return null;
            }
            xVar.skipBytes(4);
            int i11 = i10 - 16;
            byte[] bArr = new byte[i11];
            xVar.readBytes(bArr, 0, i11);
            return new io.odeeo.internal.z.a(str, null, 3, bArr);
        }
        p.w("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    @Nullable
    public static io.odeeo.internal.z.h a(x xVar, int i10) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i11 = -1;
        int i12 = -1;
        while (xVar.getPosition() < i10) {
            int position = xVar.getPosition();
            int i13 = xVar.readInt();
            int i14 = xVar.readInt();
            xVar.skipBytes(4);
            if (i14 == 1835360622) {
                nullTerminatedString = xVar.readNullTerminatedString(i13 - 12);
            } else if (i14 == 1851878757) {
                nullTerminatedString2 = xVar.readNullTerminatedString(i13 - 12);
            } else {
                if (i14 == 1684108385) {
                    i11 = position;
                    i12 = i13;
                }
                xVar.skipBytes(i13 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i11 == -1) {
            return null;
        }
        xVar.setPosition(i11);
        xVar.skipBytes(16);
        return new io.odeeo.internal.z.i(nullTerminatedString, nullTerminatedString2, xVar.readNullTerminatedString(i12 - 16));
    }
}
