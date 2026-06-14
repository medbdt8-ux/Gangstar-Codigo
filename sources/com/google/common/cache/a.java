package com.google.common.cache;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f26330a = LongAddables.create();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f26331b = LongAddables.create();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f26332c = LongAddables.create();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f26333d = LongAddables.create();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f26334e = LongAddables.create();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f26335f = LongAddables.create();

    private static long a(long j10) {
        if (j10 >= 0) {
            return j10;
        }
        return Long.MAX_VALUE;
    }

    public void incrementBy(b bVar) {
        e eVarSnapshot = bVar.snapshot();
        this.f26330a.add(eVarSnapshot.hitCount());
        this.f26331b.add(eVarSnapshot.missCount());
        this.f26332c.add(eVarSnapshot.loadSuccessCount());
        this.f26333d.add(eVarSnapshot.loadExceptionCount());
        this.f26334e.add(eVarSnapshot.totalLoadTime());
        this.f26335f.add(eVarSnapshot.evictionCount());
    }

    @Override // com.google.common.cache.b
    public void recordEviction() {
        this.f26335f.increment();
    }

    @Override // com.google.common.cache.b
    public void recordHits(int i10) {
        this.f26330a.add(i10);
    }

    @Override // com.google.common.cache.b
    public void recordLoadException(long j10) {
        this.f26333d.increment();
        this.f26334e.add(j10);
    }

    @Override // com.google.common.cache.b
    public void recordLoadSuccess(long j10) {
        this.f26332c.increment();
        this.f26334e.add(j10);
    }

    @Override // com.google.common.cache.b
    public void recordMisses(int i10) {
        this.f26331b.add(i10);
    }

    @Override // com.google.common.cache.b
    public e snapshot() {
        return new e(a(this.f26330a.sum()), a(this.f26331b.sum()), a(this.f26332c.sum()), a(this.f26333d.sum()), a(this.f26334e.sum()), a(this.f26335f.sum()));
    }
}
