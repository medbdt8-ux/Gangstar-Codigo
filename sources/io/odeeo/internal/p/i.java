package io.odeeo.internal.p;

import io.odeeo.internal.a0.c;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.u;
import io.odeeo.internal.s0.x;
import io.odeeo.internal.u.a;
import io.odeeo.internal.v0.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f73743d = z.on(':');

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f73744e = z.on('*');

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a> f73745a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73746b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73747c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f73748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f73749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f73750c;

        public a(int i10, long j10, int i11) {
            this.f73748a = i10;
            this.f73749b = j10;
            this.f73750c = i11;
        }
    }

    public final void a(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        x xVar = new x(8);
        iVar.readFully(xVar.getData(), 0, 8);
        this.f73747c = xVar.readLittleEndianInt() + 8;
        if (xVar.readInt() != 1397048916) {
            uVar.f72565a = 0L;
        } else {
            uVar.f72565a = iVar.getPosition() - ((long) (this.f73747c - 12));
            this.f73746b = 2;
        }
    }

    public final void b(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        long length = iVar.getLength();
        int i10 = this.f73747c - 20;
        x xVar = new x(i10);
        iVar.readFully(xVar.getData(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            xVar.skipBytes(2);
            short littleEndianShort = xVar.readLittleEndianShort();
            if (littleEndianShort == 2192 || littleEndianShort == 2816 || littleEndianShort == 2817 || littleEndianShort == 2819 || littleEndianShort == 2820) {
                this.f73745a.add(new a(littleEndianShort, (length - ((long) this.f73747c)) - ((long) xVar.readLittleEndianInt()), xVar.readLittleEndianInt()));
            } else {
                xVar.skipBytes(8);
            }
        }
        if (this.f73745a.isEmpty()) {
            uVar.f72565a = 0L;
        } else {
            this.f73746b = 3;
            uVar.f72565a = this.f73745a.get(0).f73749b;
        }
    }

    public int read(io.odeeo.internal.i.i iVar, u uVar, List<a.b> list) throws IOException {
        int i10 = this.f73746b;
        long j10 = 0;
        if (i10 == 0) {
            long length = iVar.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            uVar.f72565a = j10;
            this.f73746b = 1;
        } else if (i10 == 1) {
            a(iVar, uVar);
        } else if (i10 == 2) {
            b(iVar, uVar);
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            a(iVar, list);
            uVar.f72565a = 0L;
        }
        return 1;
    }

    public void reset() {
        this.f73745a.clear();
        this.f73746b = 0;
    }

    public final void a(io.odeeo.internal.i.i iVar, List<a.b> list) throws IOException {
        long position = iVar.getPosition();
        int length = (int) ((iVar.getLength() - iVar.getPosition()) - ((long) this.f73747c));
        x xVar = new x(length);
        iVar.readFully(xVar.getData(), 0, length);
        for (int i10 = 0; i10 < this.f73745a.size(); i10++) {
            a aVar = this.f73745a.get(i10);
            xVar.setPosition((int) (aVar.f73749b - position));
            xVar.skipBytes(4);
            int littleEndianInt = xVar.readLittleEndianInt();
            int iA = a(xVar.readString(littleEndianInt));
            int i11 = aVar.f73750c - (littleEndianInt + 8);
            if (iA == 2192) {
                list.add(a(xVar, i11));
            } else if (iA != 2816 && iA != 2817 && iA != 2819 && iA != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    public static io.odeeo.internal.a0.c a(x xVar, int i10) throws g0 {
        ArrayList arrayList = new ArrayList();
        List<String> listSplitToList = f73744e.splitToList(xVar.readString(i10));
        for (int i11 = 0; i11 < listSplitToList.size(); i11++) {
            List<String> listSplitToList2 = f73743d.splitToList(listSplitToList.get(i11));
            if (listSplitToList2.size() == 3) {
                try {
                    arrayList.add(new c.b(Long.parseLong(listSplitToList2.get(0)), Long.parseLong(listSplitToList2.get(1)), 1 << (Integer.parseInt(listSplitToList2.get(2)) - 1)));
                } catch (NumberFormatException e10) {
                    throw g0.createForMalformedContainer(null, e10);
                }
            } else {
                throw g0.createForMalformedContainer(null, null);
            }
        }
        return new io.odeeo.internal.a0.c(arrayList);
    }

    public static int a(String str) throws g0 {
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
                throw g0.createForMalformedContainer("Invalid SEF name", null);
        }
    }
}
