package io.odeeo.internal.o0;

import io.odeeo.internal.f0.a;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends io.odeeo.internal.f0.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f73533o;

    public a() {
        super("Mp4WebvttDecoder");
        this.f73533o = new x();
    }

    @Override // io.odeeo.internal.f0.e
    public io.odeeo.internal.f0.f a(byte[] bArr, int i10, boolean z10) throws io.odeeo.internal.f0.h {
        this.f73533o.reset(bArr, i10);
        ArrayList arrayList = new ArrayList();
        while (this.f73533o.bytesLeft() > 0) {
            if (this.f73533o.bytesLeft() < 8) {
                throw new io.odeeo.internal.f0.h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int i11 = this.f73533o.readInt();
            if (this.f73533o.readInt() == 1987343459) {
                arrayList.add(a(this.f73533o, i11 - 8));
            } else {
                this.f73533o.skipBytes(i11 - 8);
            }
        }
        return new b(arrayList);
    }

    public static io.odeeo.internal.f0.a a(x xVar, int i10) throws io.odeeo.internal.f0.h {
        CharSequence charSequenceA = null;
        a.b bVarC = null;
        while (i10 > 0) {
            if (i10 >= 8) {
                int i11 = xVar.readInt();
                int i12 = xVar.readInt();
                int i13 = i11 - 8;
                String strFromUtf8Bytes = g0.fromUtf8Bytes(xVar.getData(), xVar.getPosition(), i13);
                xVar.skipBytes(i13);
                i10 = (i10 - 8) - i13;
                if (i12 == 1937011815) {
                    bVarC = f.c(strFromUtf8Bytes);
                } else if (i12 == 1885436268) {
                    charSequenceA = f.a((String) null, strFromUtf8Bytes.trim(), (List<d>) Collections.emptyList());
                }
            } else {
                throw new io.odeeo.internal.f0.h("Incomplete vtt cue box header found.");
            }
        }
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        if (bVarC != null) {
            return bVarC.setText(charSequenceA).build();
        }
        return f.a(charSequenceA);
    }
}
