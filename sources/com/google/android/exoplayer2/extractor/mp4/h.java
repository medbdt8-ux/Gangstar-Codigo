package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.util.q;
import com.google.common.base.Splitter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Splitter f22372d = Splitter.on(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Splitter f22373e = Splitter.on('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22374a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22375b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22376c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22379c;

        public a(int i10, long j10, int i11) {
            this.f22377a = i10;
            this.f22378b = j10;
            this.f22379c = i11;
        }
    }

    private void a(l2.g gVar, n nVar) throws IOException {
        q qVar = new q(8);
        gVar.readFully(qVar.getData(), 0, 8);
        this.f22376c = qVar.readLittleEndianInt() + 8;
        if (qVar.readInt() != 1397048916) {
            nVar.f79715a = 0L;
        } else {
            nVar.f79715a = gVar.getPosition() - ((long) (this.f22376c - 12));
            this.f22375b = 2;
        }
    }

    private static int b(String str) throws ParserException {
        str.hashCode();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.createForMalformedContainer("Invalid SEF name", null);
        }
    }

    private void c(l2.g gVar, n nVar) throws IOException {
        long length = gVar.getLength();
        int i10 = this.f22376c - 20;
        q qVar = new q(i10);
        gVar.readFully(qVar.getData(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            qVar.skipBytes(2);
            short littleEndianShort = qVar.readLittleEndianShort();
            if (littleEndianShort == 2192 || littleEndianShort == 2816 || littleEndianShort == 2817 || littleEndianShort == 2819 || littleEndianShort == 2820) {
                this.f22374a.add(new a(littleEndianShort, (length - ((long) this.f22376c)) - ((long) qVar.readLittleEndianInt()), qVar.readLittleEndianInt()));
            } else {
                qVar.skipBytes(8);
            }
        }
        if (this.f22374a.isEmpty()) {
            nVar.f79715a = 0L;
        } else {
            this.f22375b = 3;
            nVar.f79715a = ((a) this.f22374a.get(0)).f22378b;
        }
    }

    private void d(l2.g gVar, List list) throws IOException {
        long position = gVar.getPosition();
        int length = (int) ((gVar.getLength() - gVar.getPosition()) - ((long) this.f22376c));
        q qVar = new q(length);
        gVar.readFully(qVar.getData(), 0, length);
        for (int i10 = 0; i10 < this.f22374a.size(); i10++) {
            a aVar = (a) this.f22374a.get(i10);
            qVar.setPosition((int) (aVar.f22378b - position));
            qVar.skipBytes(4);
            int littleEndianInt = qVar.readLittleEndianInt();
            int iB = b(qVar.readString(littleEndianInt));
            int i11 = aVar.f22379c - (littleEndianInt + 8);
            if (iB == 2192) {
                list.add(e(qVar, i11));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static SlowMotionData e(q qVar, int i10) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = f22373e.splitToList(qVar.readString(i10));
        for (int i11 = 0; i11 < listSplitToList.size(); i11++) {
            List<String> listSplitToList2 = f22372d.splitToList(listSplitToList.get(i11));
            if (listSplitToList2.size() != 3) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw ParserException.createForMalformedContainer(null, e10);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int read(l2.g gVar, n nVar, List<Metadata.Entry> list) throws IOException {
        int i10 = this.f22375b;
        long j10 = 0;
        if (i10 == 0) {
            long length = gVar.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            nVar.f79715a = j10;
            this.f22375b = 1;
        } else if (i10 == 1) {
            a(gVar, nVar);
        } else if (i10 == 2) {
            c(gVar, nVar);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            d(gVar, list);
            nVar.f79715a = 0L;
        }
        return 1;
    }

    public void reset() {
        this.f22374a.clear();
        this.f22375b = 0;
    }
}
