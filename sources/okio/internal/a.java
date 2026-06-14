package okio.internal;

/* JADX INFO: loaded from: classes10.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f81180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f81181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81182c;

    public a(long j10, long j11, int i10) {
        this.f81180a = j10;
        this.f81181b = j11;
        this.f81182c = i10;
    }

    public final long getCentralDirectoryOffset() {
        return this.f81181b;
    }

    public final int getCommentByteCount() {
        return this.f81182c;
    }

    public final long getEntryCount() {
        return this.f81180a;
    }
}
