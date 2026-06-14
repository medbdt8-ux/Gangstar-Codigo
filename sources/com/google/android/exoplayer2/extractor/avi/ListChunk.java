package com.google.android.exoplayer2.extractor.avi;

import androidx.annotation.Nullable;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.util.q;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;

/* JADX INFO: loaded from: classes5.dex */
final class ListChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f22002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22003b;

    private ListChunk(int i10, ImmutableList immutableList) {
        this.f22003b = i10;
        this.f22002a = immutableList;
    }

    private static a a(int i10, int i11, q qVar) {
        switch (i10) {
            case AviExtractor.FOURCC_strf /* 1718776947 */:
                return StreamFormatChunk.parseFrom(i11, qVar);
            case AviExtractor.FOURCC_avih /* 1751742049 */:
                return AviMainHeaderChunk.parseFrom(qVar);
            case AviExtractor.FOURCC_strh /* 1752331379 */:
                return AviStreamHeaderChunk.parseFrom(qVar);
            case AviExtractor.FOURCC_strn /* 1852994675 */:
                return StreamNameChunk.parseFrom(qVar);
            default:
                return null;
        }
    }

    public static ListChunk parseFrom(int i10, q qVar) {
        ImmutableList.a aVar = new ImmutableList.a();
        int iLimit = qVar.limit();
        int trackType = -2;
        while (qVar.bytesLeft() > 8) {
            int littleEndianInt = qVar.readLittleEndianInt();
            int position = qVar.getPosition() + qVar.readLittleEndianInt();
            qVar.setLimit(position);
            a from = littleEndianInt == 1414744396 ? parseFrom(qVar.readLittleEndianInt(), qVar) : a(littleEndianInt, trackType, qVar);
            if (from != null) {
                if (from.getType() == 1752331379) {
                    trackType = ((AviStreamHeaderChunk) from).getTrackType();
                }
                aVar.add((Object) from);
            }
            qVar.setPosition(position);
            qVar.setLimit(iLimit);
        }
        return new ListChunk(i10, aVar.build());
    }

    @Nullable
    public <T extends a> T getChild(Class<T> cls) {
        z5 it = this.f22002a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.extractor.avi.a
    public int getType() {
        return this.f22003b;
    }
}
