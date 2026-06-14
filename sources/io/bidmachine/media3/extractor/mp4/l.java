package io.bidmachine.media3.extractor.mp4;

import com.google.common.base.Splitter;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import r8.c;

/* JADX INFO: loaded from: classes9.dex */
final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Splitter f62046d = Splitter.on(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Splitter f62047e = Splitter.on('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f62048a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f62049b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62050c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f62052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f62053c;

        public a(int i10, long j10, int i11) {
            this.f62051a = i10;
            this.f62052b = j10;
            this.f62053c = i11;
        }
    }

    private void a(e8.f fVar, e8.n nVar) throws IOException {
        v vVar = new v(8);
        fVar.readFully(vVar.getData(), 0, 8);
        this.f62050c = vVar.readLittleEndianInt() + 8;
        if (vVar.readInt() != 1397048916) {
            nVar.f54617a = 0L;
        } else {
            nVar.f54617a = fVar.getPosition() - ((long) (this.f62050c - 12));
            this.f62049b = 2;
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

    private void c(e8.f fVar, e8.n nVar) throws IOException {
        long length = fVar.getLength();
        int i10 = this.f62050c - 20;
        v vVar = new v(i10);
        fVar.readFully(vVar.getData(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            vVar.skipBytes(2);
            short littleEndianShort = vVar.readLittleEndianShort();
            if (littleEndianShort == 2192 || littleEndianShort == 2816 || littleEndianShort == 2817 || littleEndianShort == 2819 || littleEndianShort == 2820) {
                this.f62048a.add(new a(littleEndianShort, (length - ((long) this.f62050c)) - ((long) vVar.readLittleEndianInt()), vVar.readLittleEndianInt()));
            } else {
                vVar.skipBytes(8);
            }
        }
        if (this.f62048a.isEmpty()) {
            nVar.f54617a = 0L;
        } else {
            this.f62049b = 3;
            nVar.f54617a = ((a) this.f62048a.get(0)).f62052b;
        }
    }

    private void d(e8.f fVar, List list) throws IOException {
        long position = fVar.getPosition();
        int length = (int) ((fVar.getLength() - fVar.getPosition()) - ((long) this.f62050c));
        v vVar = new v(length);
        fVar.readFully(vVar.getData(), 0, length);
        for (int i10 = 0; i10 < this.f62048a.size(); i10++) {
            a aVar = (a) this.f62048a.get(i10);
            vVar.setPosition((int) (aVar.f62052b - position));
            vVar.skipBytes(4);
            int littleEndianInt = vVar.readLittleEndianInt();
            int iB = b(vVar.readString(littleEndianInt));
            int i11 = aVar.f62053c - (littleEndianInt + 8);
            if (iB == 2192) {
                list.add(e(vVar, i11));
            } else if (iB != 2816 && iB != 2817 && iB != 2819 && iB != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static r8.c e(v vVar, int i10) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = f62047e.splitToList(vVar.readString(i10));
        for (int i11 = 0; i11 < listSplitToList.size(); i11++) {
            List<String> listSplitToList2 = f62046d.splitToList(listSplitToList.get(i11));
            if (listSplitToList2.size() != 3) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            try {
                arrayList.add(new c.a(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw ParserException.createForMalformedContainer(null, e10);
            }
        }
        return new r8.c(arrayList);
    }

    public int read(e8.f fVar, e8.n nVar, List<r.a> list) throws IOException {
        int i10 = this.f62049b;
        long j10 = 0;
        if (i10 == 0) {
            long length = fVar.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            nVar.f54617a = j10;
            this.f62049b = 1;
        } else if (i10 == 1) {
            a(fVar, nVar);
        } else if (i10 == 2) {
            c(fVar, nVar);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            d(fVar, list);
            nVar.f54617a = 0L;
        }
        return 1;
    }

    public void reset() {
        this.f62048a.clear();
        this.f62049b = 0;
    }
}
