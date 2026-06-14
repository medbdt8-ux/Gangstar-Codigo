package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.container.MdtaMetadataEntry;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.Mp4Box;
import io.bidmachine.media3.extractor.metadata.id3.Id3Util;

/* JADX INFO: loaded from: classes9.dex */
final class MetadataUtil {
    private static q8.e a(int i10, v vVar) {
        int i11 = vVar.readInt();
        if (vVar.readInt() == 1684108385) {
            vVar.skipBytes(8);
            String nullTerminatedString = vVar.readNullTerminatedString(i11 - 16);
            return new q8.e("und", nullTerminatedString, nullTerminatedString);
        }
        Log.w("MetadataUtil", "Failed to parse comment attribute: " + Mp4Box.getBoxTypeString(i10));
        return null;
    }

    private static q8.a b(v vVar) {
        int i10 = vVar.readInt();
        if (vVar.readInt() != 1684108385) {
            Log.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int fullBoxFlags = BoxParser.parseFullBoxFlags(vVar.readInt());
        String str = fullBoxFlags == 13 ? MimeTypes.IMAGE_JPEG : fullBoxFlags == 14 ? MimeTypes.IMAGE_PNG : null;
        if (str == null) {
            Log.w("MetadataUtil", "Unrecognized cover art flags: " + fullBoxFlags);
            return null;
        }
        vVar.skipBytes(4);
        int i11 = i10 - 16;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        return new q8.a(str, null, 3, bArr);
    }

    private static q8.m c(int i10, String str, v vVar) {
        int i11 = vVar.readInt();
        if (vVar.readInt() == 1684108385 && i11 >= 22) {
            vVar.skipBytes(10);
            int unsignedShort = vVar.readUnsignedShort();
            if (unsignedShort > 0) {
                String str2 = "" + unsignedShort;
                int unsignedShort2 = vVar.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    str2 = str2 + "/" + unsignedShort2;
                }
                return new q8.m(str, (String) null, ImmutableList.of(str2));
            }
        }
        Log.w("MetadataUtil", "Failed to parse index/count attribute: " + Mp4Box.getBoxTypeString(i10));
        return null;
    }

    private static int d(v vVar) {
        int i10 = vVar.readInt();
        if (vVar.readInt() == 1684108385) {
            vVar.skipBytes(8);
            int i11 = i10 - 16;
            if (i11 == 1) {
                return vVar.readUnsignedByte();
            }
            if (i11 == 2) {
                return vVar.readUnsignedShort();
            }
            if (i11 == 3) {
                return vVar.readUnsignedInt24();
            }
            if (i11 == 4 && (vVar.peekUnsignedByte() & 128) == 0) {
                return vVar.readUnsignedIntToInt();
            }
        }
        Log.w("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static q8.i e(int i10, String str, v vVar, boolean z10, boolean z11) {
        int iD = d(vVar);
        if (z11) {
            iD = Math.min(1, iD);
        }
        if (iD >= 0) {
            return z10 ? new q8.m(str, (String) null, ImmutableList.of(Integer.toString(iD))) : new q8.e("und", str, Integer.toString(iD));
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute: " + Mp4Box.getBoxTypeString(i10));
        return null;
    }

    private static q8.i f(v vVar, int i10) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i11 = -1;
        int i12 = -1;
        while (vVar.getPosition() < i10) {
            int position = vVar.getPosition();
            int i13 = vVar.readInt();
            int i14 = vVar.readInt();
            vVar.skipBytes(4);
            if (i14 == 1835360622) {
                nullTerminatedString = vVar.readNullTerminatedString(i13 - 12);
            } else if (i14 == 1851878757) {
                nullTerminatedString2 = vVar.readNullTerminatedString(i13 - 12);
            } else {
                if (i14 == 1684108385) {
                    i11 = position;
                    i12 = i13;
                }
                vVar.skipBytes(i13 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i11 == -1) {
            return null;
        }
        vVar.setPosition(i11);
        vVar.skipBytes(16);
        return new q8.j(nullTerminatedString, nullTerminatedString2, vVar.readNullTerminatedString(i12 - 16));
    }

    @Nullable
    public static n7.a findMdtaMetadataEntryWithKey(r rVar, String str) {
        for (int i10 = 0; i10 < rVar.length(); i10++) {
            r.a aVar = rVar.get(i10);
            if (aVar instanceof n7.a) {
                n7.a aVar2 = (n7.a) aVar;
                if (aVar2.f79999a.equals(str)) {
                    return aVar2;
                }
            }
        }
        return null;
    }

    private static q8.m g(v vVar) {
        String strResolveV1Genre = Id3Util.resolveV1Genre(d(vVar) - 1);
        if (strResolveV1Genre != null) {
            return new q8.m("TCON", (String) null, ImmutableList.of(strResolveV1Genre));
        }
        Log.w("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static q8.m h(int i10, String str, v vVar) {
        int i11 = vVar.readInt();
        if (vVar.readInt() == 1684108385) {
            vVar.skipBytes(8);
            return new q8.m(str, (String) null, ImmutableList.of(vVar.readNullTerminatedString(i11 - 16)));
        }
        Log.w("MetadataUtil", "Failed to parse text attribute: " + Mp4Box.getBoxTypeString(i10));
        return null;
    }

    @Nullable
    public static r.a parseIlstElement(v vVar) {
        int position = vVar.getPosition() + vVar.readInt();
        int i10 = vVar.readInt();
        int i11 = (i10 >> 24) & 255;
        try {
            if (i11 == 169 || i11 == 253) {
                int i12 = 16777215 & i10;
                if (i12 == 6516084) {
                    return a(i10, vVar);
                }
                if (i12 == 7233901 || i12 == 7631467) {
                    return h(i10, "TIT2", vVar);
                }
                if (i12 == 6516589 || i12 == 7828084) {
                    return h(i10, "TCOM", vVar);
                }
                if (i12 == 6578553) {
                    return h(i10, "TDRC", vVar);
                }
                if (i12 == 4280916) {
                    return h(i10, "TPE1", vVar);
                }
                if (i12 == 7630703) {
                    return h(i10, "TSSE", vVar);
                }
                if (i12 == 6384738) {
                    return h(i10, "TALB", vVar);
                }
                if (i12 == 7108978) {
                    return h(i10, "USLT", vVar);
                }
                if (i12 == 6776174) {
                    return h(i10, "TCON", vVar);
                }
                if (i12 == 6779504) {
                    return h(i10, "TIT1", vVar);
                }
            } else {
                if (i10 == 1735291493) {
                    return g(vVar);
                }
                if (i10 == 1684632427) {
                    return c(i10, "TPOS", vVar);
                }
                if (i10 == 1953655662) {
                    return c(i10, "TRCK", vVar);
                }
                if (i10 == 1953329263) {
                    return e(i10, "TBPM", vVar, true, false);
                }
                if (i10 == 1668311404) {
                    return e(i10, "TCMP", vVar, true, true);
                }
                if (i10 == 1668249202) {
                    return b(vVar);
                }
                if (i10 == 1631670868) {
                    return h(i10, "TPE2", vVar);
                }
                if (i10 == 1936682605) {
                    return h(i10, "TSOT", vVar);
                }
                if (i10 == 1936679276) {
                    return h(i10, "TSOA", vVar);
                }
                if (i10 == 1936679282) {
                    return h(i10, "TSOP", vVar);
                }
                if (i10 == 1936679265) {
                    return h(i10, "TSO2", vVar);
                }
                if (i10 == 1936679791) {
                    return h(i10, "TSOC", vVar);
                }
                if (i10 == 1920233063) {
                    return e(i10, "ITUNESADVISORY", vVar, false, false);
                }
                if (i10 == 1885823344) {
                    return e(i10, "ITUNESGAPLESS", vVar, false, true);
                }
                if (i10 == 1936683886) {
                    return h(i10, "TVSHOWSORT", vVar);
                }
                if (i10 == 1953919848) {
                    return h(i10, "TVSHOW", vVar);
                }
                if (i10 == 757935405) {
                    return f(vVar, position);
                }
            }
            Log.d("MetadataUtil", "Skipped unknown metadata entry: " + Mp4Box.getBoxTypeString(i10));
            vVar.setPosition(position);
            return null;
        } finally {
            vVar.setPosition(position);
        }
    }

    @Nullable
    public static n7.a parseMdtaMetadataEntryFromIlst(v vVar, int i10, String str) {
        while (true) {
            int position = vVar.getPosition();
            if (position >= i10) {
                return null;
            }
            int i11 = vVar.readInt();
            if (vVar.readInt() == 1684108385) {
                int i12 = vVar.readInt();
                int i13 = vVar.readInt();
                int i14 = i11 - 16;
                byte[] bArr = new byte[i14];
                vVar.readBytes(bArr, 0, i14);
                return new n7.a(str, bArr, i13, i12);
            }
            vVar.setPosition(position + i11);
        }
    }

    public static void setFormatGaplessInfo(int i10, e8.k kVar, Format.b bVar) {
        if (i10 == 1 && kVar.hasGaplessInfo()) {
            bVar.setEncoderDelay(kVar.f54614a).setEncoderPadding(kVar.f54615b);
        }
    }

    public static void setFormatMetadata(int i10, @Nullable r rVar, Format.b bVar, @Nullable r rVar2, r... rVarArr) {
        if (rVar2 == null) {
            rVar2 = new r(new r.a[0]);
        }
        if (rVar != null) {
            for (int i11 = 0; i11 < rVar.length(); i11++) {
                r.a aVar = rVar.get(i11);
                if (aVar instanceof n7.a) {
                    n7.a aVar2 = (n7.a) aVar;
                    if (!aVar2.f79999a.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                        rVar2 = rVar2.copyWithAppendedEntries(aVar2);
                    } else if (i10 == 2) {
                        rVar2 = rVar2.copyWithAppendedEntries(aVar2);
                    }
                }
            }
        }
        for (r rVar3 : rVarArr) {
            rVar2 = rVar2.copyWithAppendedEntriesFrom(rVar3);
        }
        if (rVar2.length() > 0) {
            bVar.setMetadata(rVar2);
        }
    }
}
