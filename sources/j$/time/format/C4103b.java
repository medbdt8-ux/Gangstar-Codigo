package j$.time.format;

import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4103b extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ B f77080e;

    C4103b(B b10) {
        this.f77080e = b10;
    }

    @Override // j$.time.format.C
    public final String d(j$.time.chrono.m mVar, j$.time.temporal.q qVar, long j10, H h10, Locale locale) {
        return this.f77080e.a(j10, h10);
    }

    @Override // j$.time.format.C
    public final String e(j$.time.temporal.q qVar, long j10, H h10, Locale locale) {
        return this.f77080e.a(j10, h10);
    }

    @Override // j$.time.format.C
    public final Iterator f(j$.time.chrono.m mVar, j$.time.temporal.q qVar, H h10, Locale locale) {
        return this.f77080e.b(h10);
    }

    @Override // j$.time.format.C
    public final Iterator g(j$.time.temporal.q qVar, H h10, Locale locale) {
        return this.f77080e.b(h10);
    }
}
