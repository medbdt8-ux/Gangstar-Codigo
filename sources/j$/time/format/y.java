package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC4092b;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
final class y implements TemporalAccessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC4092b f77145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f77146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j$.time.chrono.m f77147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ZoneId f77148d;

    y(InterfaceC4092b interfaceC4092b, TemporalAccessor temporalAccessor, j$.time.chrono.m mVar, ZoneId zoneId) {
        this.f77145a = interfaceC4092b;
        this.f77146b = temporalAccessor;
        this.f77147c = mVar;
        this.f77148d = zoneId;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.time.temporal.TemporalAccessor, java.lang.Object] */
    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        InterfaceC4092b interfaceC4092b = this.f77145a;
        if (interfaceC4092b != null && qVar.W()) {
            return interfaceC4092b.d(qVar);
        }
        return this.f77146b.d(qVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.time.temporal.TemporalAccessor, java.lang.Object] */
    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        InterfaceC4092b interfaceC4092b = this.f77145a;
        if (interfaceC4092b != null && qVar.W()) {
            return interfaceC4092b.k(qVar);
        }
        return this.f77146b.k(qVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.time.temporal.TemporalAccessor, java.lang.Object] */
    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        InterfaceC4092b interfaceC4092b = this.f77145a;
        if (interfaceC4092b != null && qVar.W()) {
            return interfaceC4092b.e(qVar);
        }
        return this.f77146b.e(qVar);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [j$.time.temporal.TemporalAccessor, java.lang.Object] */
    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return this.f77147c;
        }
        if (sVar == j$.time.temporal.r.g()) {
            return this.f77148d;
        }
        if (sVar == j$.time.temporal.r.e()) {
            return this.f77146b.a(sVar);
        }
        return sVar.i(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.m mVar = this.f77147c;
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f77148d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f77146b + str + str2;
    }
}
