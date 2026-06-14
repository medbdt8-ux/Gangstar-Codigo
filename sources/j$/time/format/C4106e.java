package j$.time.format;

import com.ironsource.C3411b4;
import java.util.ArrayList;

/* JADX INFO: renamed from: j$.time.format.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4106e implements InterfaceC4107f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC4107f[] f77083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f77084b;

    C4106e(ArrayList arrayList, boolean z10) {
        this((InterfaceC4107f[]) arrayList.toArray(new InterfaceC4107f[arrayList.size()]), z10);
    }

    C4106e(InterfaceC4107f[] interfaceC4107fArr, boolean z10) {
        this.f77083a = interfaceC4107fArr;
        this.f77084b = z10;
    }

    public final C4106e a() {
        return !this.f77084b ? this : new C4106e(this.f77083a, false);
    }

    @Override // j$.time.format.InterfaceC4107f
    public final boolean p(z zVar, StringBuilder sb2) {
        int length = sb2.length();
        boolean z10 = this.f77084b;
        if (z10) {
            zVar.g();
        }
        try {
            for (InterfaceC4107f interfaceC4107f : this.f77083a) {
                if (!interfaceC4107f.p(zVar, sb2)) {
                    sb2.setLength(length);
                    return true;
                }
            }
            if (z10) {
                zVar.a();
            }
            return true;
        } finally {
            if (z10) {
                zVar.a();
            }
        }
    }

    @Override // j$.time.format.InterfaceC4107f
    public final int r(w wVar, CharSequence charSequence, int i10) {
        boolean z10 = this.f77084b;
        InterfaceC4107f[] interfaceC4107fArr = this.f77083a;
        if (z10) {
            wVar.r();
            int iR = i10;
            for (InterfaceC4107f interfaceC4107f : interfaceC4107fArr) {
                iR = interfaceC4107f.r(wVar, charSequence, iR);
                if (iR < 0) {
                    wVar.f(false);
                    return i10;
                }
            }
            wVar.f(true);
            return iR;
        }
        for (InterfaceC4107f interfaceC4107f2 : interfaceC4107fArr) {
            i10 = interfaceC4107f2.r(wVar, charSequence, i10);
            if (i10 < 0) {
                break;
            }
        }
        return i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        InterfaceC4107f[] interfaceC4107fArr = this.f77083a;
        if (interfaceC4107fArr != null) {
            boolean z10 = this.f77084b;
            sb2.append(z10 ? C3411b4.j.f36700d : "(");
            for (InterfaceC4107f interfaceC4107f : interfaceC4107fArr) {
                sb2.append(interfaceC4107f);
            }
            sb2.append(z10 ? C3411b4.j.f36702e : ")");
        }
        return sb2.toString();
    }
}
