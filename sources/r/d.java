package r;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f82070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f82071c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f82069a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82072d = 0;

    private boolean a() {
        return this.f82071c.f82057b != 0;
    }

    private int b() {
        try {
            return this.f82070b.get() & 255;
        } catch (Exception unused) {
            this.f82071c.f82057b = 1;
            return 0;
        }
    }

    private void c() {
        this.f82071c.f82059d.f82045a = l();
        this.f82071c.f82059d.f82046b = l();
        this.f82071c.f82059d.f82047c = l();
        this.f82071c.f82059d.f82048d = l();
        int iB = b();
        boolean z10 = (iB & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iB & 7) + 1);
        b bVar = this.f82071c.f82059d;
        bVar.f82049e = (iB & 64) != 0;
        if (z10) {
            bVar.f82055k = e(iPow);
        } else {
            bVar.f82055k = null;
        }
        this.f82071c.f82059d.f82054j = this.f82070b.position();
        o();
        if (a()) {
            return;
        }
        c cVar = this.f82071c;
        cVar.f82058c++;
        cVar.f82060e.add(cVar.f82059d);
    }

    private void d() {
        int iB = b();
        this.f82072d = iB;
        if (iB <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                i11 = this.f82072d;
                if (i10 >= i11) {
                    return;
                }
                i11 -= i10;
                this.f82070b.get(this.f82069a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f82072d, e10);
                }
                this.f82071c.f82057b = 1;
                return;
            }
        }
    }

    private int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f82070b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i14] & 255);
                i11 = i16;
            }
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f82071c.f82057b = 1;
        }
        return iArr;
    }

    private void f() {
        g(Integer.MAX_VALUE);
    }

    private void g(int i10) {
        boolean z10 = false;
        while (!z10 && !a() && this.f82071c.f82058c <= i10) {
            int iB = b();
            if (iB == 33) {
                int iB2 = b();
                if (iB2 == 1) {
                    n();
                } else if (iB2 == 249) {
                    this.f82071c.f82059d = new b();
                    h();
                } else if (iB2 == 254) {
                    n();
                } else if (iB2 != 255) {
                    n();
                } else {
                    d();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f82069a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        k();
                    } else {
                        n();
                    }
                }
            } else if (iB == 44) {
                c cVar = this.f82071c;
                if (cVar.f82059d == null) {
                    cVar.f82059d = new b();
                }
                c();
            } else if (iB != 59) {
                this.f82071c.f82057b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void h() {
        b();
        int iB = b();
        b bVar = this.f82071c.f82059d;
        int i10 = (iB & 28) >> 2;
        bVar.f82051g = i10;
        if (i10 == 0) {
            bVar.f82051g = 1;
        }
        bVar.f82050f = (iB & 1) != 0;
        int iL = l();
        if (iL < 2) {
            iL = 10;
        }
        b bVar2 = this.f82071c.f82059d;
        bVar2.f82053i = iL * 10;
        bVar2.f82052h = b();
        b();
    }

    private void i() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) b());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f82071c.f82057b = 1;
            return;
        }
        j();
        if (!this.f82071c.f82063h || a()) {
            return;
        }
        c cVar = this.f82071c;
        cVar.f82056a = e(cVar.f82064i);
        c cVar2 = this.f82071c;
        cVar2.f82067l = cVar2.f82056a[cVar2.f82065j];
    }

    private void j() {
        this.f82071c.f82061f = l();
        this.f82071c.f82062g = l();
        int iB = b();
        c cVar = this.f82071c;
        cVar.f82063h = (iB & 128) != 0;
        cVar.f82064i = (int) Math.pow(2.0d, (iB & 7) + 1);
        this.f82071c.f82065j = b();
        this.f82071c.f82066k = b();
    }

    private void k() {
        do {
            d();
            byte[] bArr = this.f82069a;
            if (bArr[0] == 1) {
                this.f82071c.f82068m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f82072d <= 0) {
                return;
            }
        } while (!a());
    }

    private int l() {
        return this.f82070b.getShort();
    }

    private void m() {
        this.f82070b = null;
        Arrays.fill(this.f82069a, (byte) 0);
        this.f82071c = new c();
        this.f82072d = 0;
    }

    private void n() {
        int iB;
        do {
            iB = b();
            this.f82070b.position(Math.min(this.f82070b.position() + iB, this.f82070b.limit()));
        } while (iB > 0);
    }

    private void o() {
        b();
        n();
    }

    public void clear() {
        this.f82070b = null;
        this.f82071c = null;
    }

    public boolean isAnimated() {
        i();
        if (!a()) {
            g(2);
        }
        return this.f82071c.f82058c > 1;
    }

    @NonNull
    public c parseHeader() {
        if (this.f82070b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f82071c;
        }
        i();
        if (!a()) {
            f();
            c cVar = this.f82071c;
            if (cVar.f82058c < 0) {
                cVar.f82057b = 1;
            }
        }
        return this.f82071c;
    }

    public d setData(@NonNull ByteBuffer byteBuffer) {
        m();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f82070b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f82070b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public d setData(@Nullable byte[] bArr) {
        if (bArr != null) {
            setData(ByteBuffer.wrap(bArr));
        } else {
            this.f82070b = null;
            this.f82071c.f82057b = 2;
        }
        return this;
    }
}
