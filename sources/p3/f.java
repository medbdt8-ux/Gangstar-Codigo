package p3;

/* JADX INFO: loaded from: classes7.dex */
abstract class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final f f81540b = new d(null, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f81541a;

    f(f fVar) {
        this.f81541a = fVar;
    }

    final f a(int i10, int i11) {
        return new d(this, i10, i11);
    }

    abstract void appendTo(r3.a aVar, byte[] bArr);

    final f b(int i10, int i11) {
        return new b(this, i10, i11);
    }

    final f c() {
        return this.f81541a;
    }
}
