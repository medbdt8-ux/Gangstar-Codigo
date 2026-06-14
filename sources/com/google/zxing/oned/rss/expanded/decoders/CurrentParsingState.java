package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes7.dex */
final class CurrentParsingState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30703a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private State f30704b = State.NUMERIC;

    private enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    CurrentParsingState() {
    }

    int a() {
        return this.f30703a;
    }

    void b(int i10) {
        this.f30703a += i10;
    }

    boolean c() {
        return this.f30704b == State.ALPHA;
    }

    boolean d() {
        return this.f30704b == State.ISO_IEC_646;
    }

    void e() {
        this.f30704b = State.ALPHA;
    }

    void f() {
        this.f30704b = State.ISO_IEC_646;
    }

    void g() {
        this.f30704b = State.NUMERIC;
    }

    void h(int i10) {
        this.f30703a = i10;
    }
}
