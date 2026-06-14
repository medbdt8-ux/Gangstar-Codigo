package io.odeeo.internal.i0;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.work.WorkInfo;
import io.odeeo.internal.f0.a;
import io.odeeo.internal.f0.e;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.f0.h;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f72588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final x f72589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0975a f72590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public Inflater f72591r;

    /* JADX INFO: renamed from: io.odeeo.internal.i0.a$a, reason: collision with other inner class name */
    public static final class C0975a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f72592a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f72593b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f72594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f72595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72596e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f72597f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f72598g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f72599h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f72600i;

        @Nullable
        public io.odeeo.internal.f0.a build() {
            int unsignedByte;
            if (this.f72595d == 0 || this.f72596e == 0 || this.f72599h == 0 || this.f72600i == 0 || this.f72592a.limit() == 0 || this.f72592a.getPosition() != this.f72592a.limit() || !this.f72594c) {
                return null;
            }
            this.f72592a.setPosition(0);
            int i10 = this.f72599h * this.f72600i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int unsignedByte2 = this.f72592a.readUnsignedByte();
                if (unsignedByte2 != 0) {
                    unsignedByte = i11 + 1;
                    iArr[i11] = this.f72593b[unsignedByte2];
                } else {
                    int unsignedByte3 = this.f72592a.readUnsignedByte();
                    if (unsignedByte3 != 0) {
                        unsignedByte = ((unsignedByte3 & 64) == 0 ? unsignedByte3 & 63 : ((unsignedByte3 & 63) << 8) | this.f72592a.readUnsignedByte()) + i11;
                        Arrays.fill(iArr, i11, unsignedByte, (unsignedByte3 & 128) == 0 ? 0 : this.f72593b[this.f72592a.readUnsignedByte()]);
                    }
                }
                i11 = unsignedByte;
            }
            return new a.b().setBitmap(Bitmap.createBitmap(iArr, this.f72599h, this.f72600i, Bitmap.Config.ARGB_8888)).setPosition(this.f72597f / this.f72595d).setPositionAnchor(0).setLine(this.f72598g / this.f72596e, 0).setLineAnchor(0).setSize(this.f72599h / this.f72595d).setBitmapHeight(this.f72600i / this.f72596e).build();
        }

        public void reset() {
            this.f72595d = 0;
            this.f72596e = 0;
            this.f72597f = 0;
            this.f72598g = 0;
            this.f72599h = 0;
            this.f72600i = 0;
            this.f72592a.reset(0);
            this.f72594c = false;
        }

        public final void a(x xVar, int i10) {
            int unsignedInt24;
            if (i10 < 4) {
                return;
            }
            xVar.skipBytes(3);
            int i11 = i10 - 4;
            if ((xVar.readUnsignedByte() & 128) != 0) {
                if (i11 < 7 || (unsignedInt24 = xVar.readUnsignedInt24()) < 4) {
                    return;
                }
                this.f72599h = xVar.readUnsignedShort();
                this.f72600i = xVar.readUnsignedShort();
                this.f72592a.reset(unsignedInt24 - 4);
                i11 = i10 - 11;
            }
            int position = this.f72592a.getPosition();
            int iLimit = this.f72592a.limit();
            if (position >= iLimit || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iLimit - position);
            xVar.readBytes(this.f72592a.getData(), position, iMin);
            this.f72592a.setPosition(position + iMin);
        }

        public final void b(x xVar, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f72595d = xVar.readUnsignedShort();
            this.f72596e = xVar.readUnsignedShort();
            xVar.skipBytes(11);
            this.f72597f = xVar.readUnsignedShort();
            this.f72598g = xVar.readUnsignedShort();
        }

        public final void c(x xVar, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            xVar.skipBytes(2);
            Arrays.fill(this.f72593b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int unsignedByte = xVar.readUnsignedByte();
                int unsignedByte2 = xVar.readUnsignedByte();
                int unsignedByte3 = xVar.readUnsignedByte();
                int unsignedByte4 = xVar.readUnsignedByte();
                int unsignedByte5 = xVar.readUnsignedByte();
                double d10 = unsignedByte2;
                double d11 = unsignedByte3 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                double d12 = unsignedByte4 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                this.f72593b[unsignedByte] = (g0.constrainValue((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (unsignedByte5 << 24) | (g0.constrainValue((int) ((1.402d * d11) + d10), 0, 255) << 16) | g0.constrainValue((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f72594c = true;
        }
    }

    public a() {
        super("PgsDecoder");
        this.f72588o = new x();
        this.f72589p = new x();
        this.f72590q = new C0975a();
    }

    @Override // io.odeeo.internal.f0.e
    public f a(byte[] bArr, int i10, boolean z10) throws h {
        this.f72588o.reset(bArr, i10);
        a(this.f72588o);
        this.f72590q.reset();
        ArrayList arrayList = new ArrayList();
        while (this.f72588o.bytesLeft() >= 3) {
            io.odeeo.internal.f0.a aVarA = a(this.f72588o, this.f72590q);
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }

    public final void a(x xVar) {
        if (xVar.bytesLeft() <= 0 || xVar.peekUnsignedByte() != 120) {
            return;
        }
        if (this.f72591r == null) {
            this.f72591r = new Inflater();
        }
        if (g0.inflate(xVar, this.f72589p, this.f72591r)) {
            xVar.reset(this.f72589p.getData(), this.f72589p.limit());
        }
    }

    @Nullable
    public static io.odeeo.internal.f0.a a(x xVar, C0975a c0975a) {
        int iLimit = xVar.limit();
        int unsignedByte = xVar.readUnsignedByte();
        int unsignedShort = xVar.readUnsignedShort();
        int position = xVar.getPosition() + unsignedShort;
        io.odeeo.internal.f0.a aVarBuild = null;
        if (position > iLimit) {
            xVar.setPosition(iLimit);
            return null;
        }
        if (unsignedByte != 128) {
            switch (unsignedByte) {
                case 20:
                    c0975a.c(xVar, unsignedShort);
                    break;
                case 21:
                    c0975a.a(xVar, unsignedShort);
                    break;
                case 22:
                    c0975a.b(xVar, unsignedShort);
                    break;
            }
        } else {
            aVarBuild = c0975a.build();
            c0975a.reset();
        }
        xVar.setPosition(position);
        return aVarBuild;
    }
}
