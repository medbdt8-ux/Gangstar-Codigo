package b3;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.work.WorkInfo;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import z2.b;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final q f4879o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q f4880p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0114a f4881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Inflater f4882r;

    /* JADX INFO: renamed from: b3.a$a, reason: collision with other inner class name */
    private static final class C0114a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f4883a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f4884b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f4888f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f4889g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f4890h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f4891i;

        /* JADX INFO: Access modifiers changed from: private */
        public void d(q qVar, int i10) {
            int unsignedInt24;
            if (i10 < 4) {
                return;
            }
            qVar.skipBytes(3);
            int i11 = i10 - 4;
            if ((qVar.readUnsignedByte() & 128) != 0) {
                if (i11 < 7 || (unsignedInt24 = qVar.readUnsignedInt24()) < 4) {
                    return;
                }
                this.f4890h = qVar.readUnsignedShort();
                this.f4891i = qVar.readUnsignedShort();
                this.f4883a.reset(unsignedInt24 - 4);
                i11 = i10 - 11;
            }
            int position = this.f4883a.getPosition();
            int iLimit = this.f4883a.limit();
            if (position >= iLimit || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iLimit - position);
            qVar.readBytes(this.f4883a.getData(), position, iMin);
            this.f4883a.setPosition(position + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(q qVar, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f4886d = qVar.readUnsignedShort();
            this.f4887e = qVar.readUnsignedShort();
            qVar.skipBytes(11);
            this.f4888f = qVar.readUnsignedShort();
            this.f4889g = qVar.readUnsignedShort();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(q qVar, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            qVar.skipBytes(2);
            Arrays.fill(this.f4884b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int unsignedByte = qVar.readUnsignedByte();
                int unsignedByte2 = qVar.readUnsignedByte();
                int unsignedByte3 = qVar.readUnsignedByte();
                int unsignedByte4 = qVar.readUnsignedByte();
                int unsignedByte5 = qVar.readUnsignedByte();
                double d10 = unsignedByte2;
                double d11 = unsignedByte3 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                double d12 = unsignedByte4 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                this.f4884b[unsignedByte] = (Util.constrainValue((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (unsignedByte5 << 24) | (Util.constrainValue((int) ((1.402d * d11) + d10), 0, 255) << 16) | Util.constrainValue((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f4885c = true;
        }

        @Nullable
        public z2.b build() {
            int unsignedByte;
            if (this.f4886d == 0 || this.f4887e == 0 || this.f4890h == 0 || this.f4891i == 0 || this.f4883a.limit() == 0 || this.f4883a.getPosition() != this.f4883a.limit() || !this.f4885c) {
                return null;
            }
            this.f4883a.setPosition(0);
            int i10 = this.f4890h * this.f4891i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int unsignedByte2 = this.f4883a.readUnsignedByte();
                if (unsignedByte2 != 0) {
                    unsignedByte = i11 + 1;
                    iArr[i11] = this.f4884b[unsignedByte2];
                } else {
                    int unsignedByte3 = this.f4883a.readUnsignedByte();
                    if (unsignedByte3 != 0) {
                        unsignedByte = ((unsignedByte3 & 64) == 0 ? unsignedByte3 & 63 : ((unsignedByte3 & 63) << 8) | this.f4883a.readUnsignedByte()) + i11;
                        Arrays.fill(iArr, i11, unsignedByte, (unsignedByte3 & 128) == 0 ? 0 : this.f4884b[this.f4883a.readUnsignedByte()]);
                    }
                }
                i11 = unsignedByte;
            }
            return new b.C1140b().setBitmap(Bitmap.createBitmap(iArr, this.f4890h, this.f4891i, Bitmap.Config.ARGB_8888)).setPosition(this.f4888f / this.f4886d).setPositionAnchor(0).setLine(this.f4889g / this.f4887e, 0).setLineAnchor(0).setSize(this.f4890h / this.f4886d).setBitmapHeight(this.f4891i / this.f4887e).build();
        }

        public void reset() {
            this.f4886d = 0;
            this.f4887e = 0;
            this.f4888f = 0;
            this.f4889g = 0;
            this.f4890h = 0;
            this.f4891i = 0;
            this.f4883a.reset(0);
            this.f4885c = false;
        }
    }

    public a() {
        super("PgsDecoder");
        this.f4879o = new q();
        this.f4880p = new q();
        this.f4881q = new C0114a();
    }

    private void u(q qVar) {
        if (qVar.bytesLeft() <= 0 || qVar.peekUnsignedByte() != 120) {
            return;
        }
        if (this.f4882r == null) {
            this.f4882r = new Inflater();
        }
        if (Util.inflate(qVar, this.f4880p, this.f4882r)) {
            qVar.reset(this.f4880p.getData(), this.f4880p.limit());
        }
    }

    private static z2.b v(q qVar, C0114a c0114a) {
        int iLimit = qVar.limit();
        int unsignedByte = qVar.readUnsignedByte();
        int unsignedShort = qVar.readUnsignedShort();
        int position = qVar.getPosition() + unsignedShort;
        z2.b bVarBuild = null;
        if (position > iLimit) {
            qVar.setPosition(iLimit);
            return null;
        }
        if (unsignedByte != 128) {
            switch (unsignedByte) {
                case 20:
                    c0114a.f(qVar, unsignedShort);
                    break;
                case 21:
                    c0114a.d(qVar, unsignedShort);
                    break;
                case 22:
                    c0114a.e(qVar, unsignedShort);
                    break;
            }
        } else {
            bVarBuild = c0114a.build();
            c0114a.reset();
        }
        qVar.setPosition(position);
        return bVarBuild;
    }

    @Override // z2.h
    protected i t(byte[] bArr, int i10, boolean z10) {
        this.f4879o.reset(bArr, i10);
        u(this.f4879o);
        this.f4881q.reset();
        ArrayList arrayList = new ArrayList();
        while (this.f4879o.bytesLeft() >= 3) {
            z2.b bVarV = v(this.f4879o, this.f4881q);
            if (bVarV != null) {
                arrayList.add(bVarV);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }
}
