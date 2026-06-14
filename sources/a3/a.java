package a3;

import com.google.android.exoplayer2.util.q;
import java.util.List;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f3241o;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        q qVar = new q(list.get(0));
        this.f3241o = new b(qVar.readUnsignedShort(), qVar.readUnsignedShort());
    }

    @Override // z2.h
    protected i t(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f3241o.reset();
        }
        return new c(this.f3241o.decode(bArr, i10));
    }
}
