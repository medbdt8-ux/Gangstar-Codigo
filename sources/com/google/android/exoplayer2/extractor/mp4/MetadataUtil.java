package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
final class MetadataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f22291a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    private static CommentFrame a(int i10, q qVar) {
        int i11 = qVar.readInt();
        if (qVar.readInt() == 1684108385) {
            qVar.skipBytes(8);
            String nullTerminatedString = qVar.readNullTerminatedString(i11 - 16);
            return new CommentFrame("und", nullTerminatedString, nullTerminatedString);
        }
        Log.w("MetadataUtil", "Failed to parse comment attribute: " + Atom.getAtomTypeString(i10));
        return null;
    }

    private static ApicFrame b(q qVar) {
        int i10 = qVar.readInt();
        if (qVar.readInt() != 1684108385) {
            Log.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int fullAtomFlags = Atom.parseFullAtomFlags(qVar.readInt());
        String str = fullAtomFlags == 13 ? MimeTypes.IMAGE_JPEG : fullAtomFlags == 14 ? MimeTypes.IMAGE_PNG : null;
        if (str == null) {
            Log.w("MetadataUtil", "Unrecognized cover art flags: " + fullAtomFlags);
            return null;
        }
        qVar.skipBytes(4);
        int i11 = i10 - 16;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        return new ApicFrame(str, null, 3, bArr);
    }

    private static TextInformationFrame c(int i10, String str, q qVar) {
        int i11 = qVar.readInt();
        if (qVar.readInt() == 1684108385 && i11 >= 22) {
            qVar.skipBytes(10);
            int unsignedShort = qVar.readUnsignedShort();
            if (unsignedShort > 0) {
                String str2 = "" + unsignedShort;
                int unsignedShort2 = qVar.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    str2 = str2 + "/" + unsignedShort2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w("MetadataUtil", "Failed to parse index/count attribute: " + Atom.getAtomTypeString(i10));
        return null;
    }

    private static Id3Frame d(q qVar, int i10) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i11 = -1;
        int i12 = -1;
        while (qVar.getPosition() < i10) {
            int position = qVar.getPosition();
            int i13 = qVar.readInt();
            int i14 = qVar.readInt();
            qVar.skipBytes(4);
            if (i14 == 1835360622) {
                nullTerminatedString = qVar.readNullTerminatedString(i13 - 12);
            } else if (i14 == 1851878757) {
                nullTerminatedString2 = qVar.readNullTerminatedString(i13 - 12);
            } else {
                if (i14 == 1684108385) {
                    i11 = position;
                    i12 = i13;
                }
                qVar.skipBytes(i13 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i11 == -1) {
            return null;
        }
        qVar.setPosition(i11);
        qVar.skipBytes(16);
        return new InternalFrame(nullTerminatedString, nullTerminatedString2, qVar.readNullTerminatedString(i12 - 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame e(com.google.android.exoplayer2.util.q r3) {
        /*
            int r3 = h(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.google.android.exoplayer2.extractor.mp4.MetadataUtil.f22291a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.google.android.exoplayer2.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.MetadataUtil.e(com.google.android.exoplayer2.util.q):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    private static TextInformationFrame f(int i10, String str, q qVar) {
        int i11 = qVar.readInt();
        if (qVar.readInt() == 1684108385) {
            qVar.skipBytes(8);
            return new TextInformationFrame(str, null, qVar.readNullTerminatedString(i11 - 16));
        }
        Log.w("MetadataUtil", "Failed to parse text attribute: " + Atom.getAtomTypeString(i10));
        return null;
    }

    private static Id3Frame g(int i10, String str, q qVar, boolean z10, boolean z11) {
        int iH = h(qVar);
        if (z11) {
            iH = Math.min(1, iH);
        }
        if (iH >= 0) {
            return z10 ? new TextInformationFrame(str, null, Integer.toString(iH)) : new CommentFrame("und", str, Integer.toString(iH));
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute: " + Atom.getAtomTypeString(i10));
        return null;
    }

    private static int h(q qVar) {
        qVar.skipBytes(4);
        if (qVar.readInt() == 1684108385) {
            qVar.skipBytes(8);
            return qVar.readUnsignedByte();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    @Nullable
    public static Metadata.Entry parseIlstElement(q qVar) {
        int position = qVar.getPosition() + qVar.readInt();
        int i10 = qVar.readInt();
        int i11 = (i10 >> 24) & 255;
        try {
            if (i11 == 169 || i11 == 253) {
                int i12 = 16777215 & i10;
                if (i12 == 6516084) {
                    return a(i10, qVar);
                }
                if (i12 == 7233901 || i12 == 7631467) {
                    return f(i10, "TIT2", qVar);
                }
                if (i12 == 6516589 || i12 == 7828084) {
                    return f(i10, "TCOM", qVar);
                }
                if (i12 == 6578553) {
                    return f(i10, "TDRC", qVar);
                }
                if (i12 == 4280916) {
                    return f(i10, "TPE1", qVar);
                }
                if (i12 == 7630703) {
                    return f(i10, "TSSE", qVar);
                }
                if (i12 == 6384738) {
                    return f(i10, "TALB", qVar);
                }
                if (i12 == 7108978) {
                    return f(i10, "USLT", qVar);
                }
                if (i12 == 6776174) {
                    return f(i10, "TCON", qVar);
                }
                if (i12 == 6779504) {
                    return f(i10, "TIT1", qVar);
                }
            } else {
                if (i10 == 1735291493) {
                    return e(qVar);
                }
                if (i10 == 1684632427) {
                    return c(i10, "TPOS", qVar);
                }
                if (i10 == 1953655662) {
                    return c(i10, "TRCK", qVar);
                }
                if (i10 == 1953329263) {
                    return g(i10, "TBPM", qVar, true, false);
                }
                if (i10 == 1668311404) {
                    return g(i10, "TCMP", qVar, true, true);
                }
                if (i10 == 1668249202) {
                    return b(qVar);
                }
                if (i10 == 1631670868) {
                    return f(i10, "TPE2", qVar);
                }
                if (i10 == 1936682605) {
                    return f(i10, "TSOT", qVar);
                }
                if (i10 == 1936679276) {
                    return f(i10, "TSO2", qVar);
                }
                if (i10 == 1936679282) {
                    return f(i10, "TSOA", qVar);
                }
                if (i10 == 1936679265) {
                    return f(i10, "TSOP", qVar);
                }
                if (i10 == 1936679791) {
                    return f(i10, "TSOC", qVar);
                }
                if (i10 == 1920233063) {
                    return g(i10, "ITUNESADVISORY", qVar, false, false);
                }
                if (i10 == 1885823344) {
                    return g(i10, "ITUNESGAPLESS", qVar, false, true);
                }
                if (i10 == 1936683886) {
                    return f(i10, "TVSHOWSORT", qVar);
                }
                if (i10 == 1953919848) {
                    return f(i10, "TVSHOW", qVar);
                }
                if (i10 == 757935405) {
                    return d(qVar, position);
                }
            }
            Log.d("MetadataUtil", "Skipped unknown metadata entry: " + Atom.getAtomTypeString(i10));
            qVar.setPosition(position);
            return null;
        } finally {
            qVar.setPosition(position);
        }
    }

    @Nullable
    public static MdtaMetadataEntry parseMdtaMetadataEntryFromIlst(q qVar, int i10, String str) {
        while (true) {
            int position = qVar.getPosition();
            if (position >= i10) {
                return null;
            }
            int i11 = qVar.readInt();
            if (qVar.readInt() == 1684108385) {
                int i12 = qVar.readInt();
                int i13 = qVar.readInt();
                int i14 = i11 - 16;
                byte[] bArr = new byte[i14];
                qVar.readBytes(bArr, 0, i14);
                return new MdtaMetadataEntry(str, bArr, i13, i12);
            }
            qVar.setPosition(position + i11);
        }
    }

    public static void setFormatGaplessInfo(int i10, l2.l lVar, Format.b bVar) {
        if (i10 == 1 && lVar.hasGaplessInfo()) {
            bVar.setEncoderDelay(lVar.f79712a).setEncoderPadding(lVar.f79713b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setFormatMetadata(int r5, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r6, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r7, com.google.android.exoplayer2.Format.b r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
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
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.get(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = r6.f23207a
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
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
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.copyWithAppendedEntriesFrom(r7)
            int r1 = r1 + r2
            goto L3d
        L47:
            int r5 = r6.length()
            if (r5 <= 0) goto L50
            r8.setMetadata(r6)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.MetadataUtil.setFormatMetadata(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.Format$b, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }
}
