package io.bidmachine.media3.extractor.avi;

import androidx.annotation.Nullable;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
final class ListChunk implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList f61610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61611b;

    private ListChunk(int i10, ImmutableList immutableList) {
        this.f61611b = i10;
        this.f61610a = immutableList;
    }

    private static a a(int i10, int i11, v vVar) {
        switch (i10) {
            case AviExtractor.FOURCC_strf /* 1718776947 */:
                return StreamFormatChunk.parseFrom(i11, vVar);
            case AviExtractor.FOURCC_avih /* 1751742049 */:
                return AviMainHeaderChunk.parseFrom(vVar);
            case AviExtractor.FOURCC_strh /* 1752331379 */:
                return AviStreamHeaderChunk.parseFrom(vVar);
            case AviExtractor.FOURCC_strn /* 1852994675 */:
                return StreamNameChunk.parseFrom(vVar);
            default:
                return null;
        }
    }

    public static ListChunk parseFrom(int i10, v vVar) {
        ImmutableList.a aVar = new ImmutableList.a();
        int iLimit = vVar.limit();
        int trackType = -2;
        while (vVar.bytesLeft() > 8) {
            int littleEndianInt = vVar.readLittleEndianInt();
            int position = vVar.getPosition() + vVar.readLittleEndianInt();
            vVar.setLimit(position);
            a from = littleEndianInt == 1414744396 ? parseFrom(vVar.readLittleEndianInt(), vVar) : a(littleEndianInt, trackType, vVar);
            if (from != null) {
                if (from.getType() == 1752331379) {
                    trackType = ((AviStreamHeaderChunk) from).getTrackType();
                }
                aVar.add((Object) from);
            }
            vVar.setPosition(position);
            vVar.setLimit(iLimit);
        }
        return new ListChunk(i10, aVar.build());
    }

    @Nullable
    public <T extends a> T getChild(Class<T> cls) {
        z5 it = this.f61610a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    @Override // io.bidmachine.media3.extractor.avi.a
    public int getType() {
        return this.f61611b;
    }
}
