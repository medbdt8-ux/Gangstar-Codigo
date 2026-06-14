package x8;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.work.WorkInfo;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.h;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import v8.d;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements SubtitleParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f83256a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f83257b = new v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1135a f83258c = new C1135a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Inflater f83259d;

    /* JADX INFO: renamed from: x8.a$a, reason: collision with other inner class name */
    private static final class C1135a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f83260a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f83261b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f83262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f83263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f83264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f83265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f83266g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f83267h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f83268i;

        /* JADX INFO: Access modifiers changed from: private */
        public void d(v vVar, int i10) {
            int unsignedInt24;
            if (i10 < 4) {
                return;
            }
            vVar.skipBytes(3);
            int i11 = i10 - 4;
            if ((vVar.readUnsignedByte() & 128) != 0) {
                if (i11 < 7 || (unsignedInt24 = vVar.readUnsignedInt24()) < 4) {
                    return;
                }
                this.f83267h = vVar.readUnsignedShort();
                this.f83268i = vVar.readUnsignedShort();
                this.f83260a.reset(unsignedInt24 - 4);
                i11 = i10 - 11;
            }
            int position = this.f83260a.getPosition();
            int iLimit = this.f83260a.limit();
            if (position >= iLimit || i11 <= 0) {
                return;
            }
            int iMin = Math.min(i11, iLimit - position);
            vVar.readBytes(this.f83260a.getData(), position, iMin);
            this.f83260a.setPosition(position + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(v vVar, int i10) {
            if (i10 < 19) {
                return;
            }
            this.f83263d = vVar.readUnsignedShort();
            this.f83264e = vVar.readUnsignedShort();
            vVar.skipBytes(11);
            this.f83265f = vVar.readUnsignedShort();
            this.f83266g = vVar.readUnsignedShort();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(v vVar, int i10) {
            if (i10 % 5 != 2) {
                return;
            }
            vVar.skipBytes(2);
            Arrays.fill(this.f83261b, 0);
            int i11 = i10 / 5;
            for (int i12 = 0; i12 < i11; i12++) {
                int unsignedByte = vVar.readUnsignedByte();
                int unsignedByte2 = vVar.readUnsignedByte();
                int unsignedByte3 = vVar.readUnsignedByte();
                int unsignedByte4 = vVar.readUnsignedByte();
                int unsignedByte5 = vVar.readUnsignedByte();
                double d10 = unsignedByte2;
                double d11 = unsignedByte3 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                double d12 = unsignedByte4 + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                this.f83261b[unsignedByte] = (Util.constrainValue((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 0, 255) << 8) | (unsignedByte5 << 24) | (Util.constrainValue((int) ((1.402d * d11) + d10), 0, 255) << 16) | Util.constrainValue((int) (d10 + (d12 * 1.772d)), 0, 255);
            }
            this.f83262c = true;
        }

        @Nullable
        public Cue build() {
            int unsignedByte;
            if (this.f83263d == 0 || this.f83264e == 0 || this.f83267h == 0 || this.f83268i == 0 || this.f83260a.limit() == 0 || this.f83260a.getPosition() != this.f83260a.limit() || !this.f83262c) {
                return null;
            }
            this.f83260a.setPosition(0);
            int i10 = this.f83267h * this.f83268i;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int unsignedByte2 = this.f83260a.readUnsignedByte();
                if (unsignedByte2 != 0) {
                    unsignedByte = i11 + 1;
                    iArr[i11] = this.f83261b[unsignedByte2];
                } else {
                    int unsignedByte3 = this.f83260a.readUnsignedByte();
                    if (unsignedByte3 != 0) {
                        unsignedByte = ((unsignedByte3 & 64) == 0 ? unsignedByte3 & 63 : ((unsignedByte3 & 63) << 8) | this.f83260a.readUnsignedByte()) + i11;
                        Arrays.fill(iArr, i11, unsignedByte, (unsignedByte3 & 128) == 0 ? this.f83261b[0] : this.f83261b[this.f83260a.readUnsignedByte()]);
                    }
                }
                i11 = unsignedByte;
            }
            return new Cue.b().setBitmap(Bitmap.createBitmap(iArr, this.f83267h, this.f83268i, Bitmap.Config.ARGB_8888)).setPosition(this.f83265f / this.f83263d).setPositionAnchor(0).setLine(this.f83266g / this.f83264e, 0).setLineAnchor(0).setSize(this.f83267h / this.f83263d).setBitmapHeight(this.f83268i / this.f83264e).build();
        }

        public void reset() {
            this.f83263d = 0;
            this.f83264e = 0;
            this.f83265f = 0;
            this.f83266g = 0;
            this.f83267h = 0;
            this.f83268i = 0;
            this.f83260a.reset(0);
            this.f83262c = false;
        }
    }

    private static Cue a(v vVar, C1135a c1135a) {
        int iLimit = vVar.limit();
        int unsignedByte = vVar.readUnsignedByte();
        int unsignedShort = vVar.readUnsignedShort();
        int position = vVar.getPosition() + unsignedShort;
        Cue cueBuild = null;
        if (position > iLimit) {
            vVar.setPosition(iLimit);
            return null;
        }
        if (unsignedByte != 128) {
            switch (unsignedByte) {
                case 20:
                    c1135a.f(vVar, unsignedShort);
                    break;
                case 21:
                    c1135a.d(vVar, unsignedShort);
                    break;
                case 22:
                    c1135a.e(vVar, unsignedShort);
                    break;
            }
        } else {
            cueBuild = c1135a.build();
            c1135a.reset();
        }
        vVar.setPosition(position);
        return cueBuild;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void parse(byte[] bArr, SubtitleParser.OutputOptions outputOptions, h hVar) {
        super.parse(bArr, outputOptions, hVar);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ v8.h parseToLegacySubtitle(byte[] bArr, int i10, int i11) {
        return super.parseToLegacySubtitle(bArr, i10, i11);
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // io.bidmachine.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i10, int i11, SubtitleParser.OutputOptions outputOptions, h hVar) {
        this.f83256a.reset(bArr, i11 + i10);
        this.f83256a.setPosition(i10);
        if (this.f83259d == null) {
            this.f83259d = new Inflater();
        }
        if (Util.maybeInflate(this.f83256a, this.f83257b, this.f83259d)) {
            this.f83256a.reset(this.f83257b.getData(), this.f83257b.limit());
        }
        this.f83258c.reset();
        ArrayList arrayList = new ArrayList();
        while (this.f83256a.bytesLeft() >= 3) {
            Cue cueA = a(this.f83256a, this.f83258c);
            if (cueA != null) {
                arrayList.add(cueA);
            }
        }
        hVar.accept(new d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
