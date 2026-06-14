package io.odeeo.internal.o0;

import android.text.TextUtils;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends io.odeeo.internal.f0.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f73583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f73584p;

    public g() {
        super("WebvttDecoder");
        this.f73583o = new x();
        this.f73584p = new c();
    }

    public static void b(x xVar) {
        while (!TextUtils.isEmpty(xVar.readLine())) {
        }
    }

    @Override // io.odeeo.internal.f0.e
    public io.odeeo.internal.f0.f a(byte[] bArr, int i10, boolean z10) throws io.odeeo.internal.f0.h {
        e cue;
        this.f73583o.reset(bArr, i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.validateWebvttHeaderLine(this.f73583o);
            while (!TextUtils.isEmpty(this.f73583o.readLine())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iA = a(this.f73583o);
                if (iA == 0) {
                    return new i(arrayList2);
                }
                if (iA == 1) {
                    b(this.f73583o);
                } else if (iA == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new io.odeeo.internal.f0.h("A style block was found after the first cue.");
                    }
                    this.f73583o.readLine();
                    arrayList.addAll(this.f73584p.parseBlock(this.f73583o));
                } else if (iA == 3 && (cue = f.parseCue(this.f73583o, arrayList)) != null) {
                    arrayList2.add(cue);
                }
            }
        } catch (g0 e10) {
            throw new io.odeeo.internal.f0.h(e10);
        }
    }

    public static int a(x xVar) {
        int i10 = -1;
        int position = 0;
        while (i10 == -1) {
            position = xVar.getPosition();
            String line = xVar.readLine();
            if (line == null) {
                i10 = 0;
            } else if ("STYLE".equals(line)) {
                i10 = 2;
            } else {
                i10 = line.startsWith("NOTE") ? 1 : 3;
            }
        }
        xVar.setPosition(position);
        return i10;
    }
}
