package ad;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3441c;

    public a() {
        this(false, false, 0L, 7, null);
    }

    public final long getSize() {
        return this.f3441c;
    }

    public final boolean isDirectory() {
        return this.f3440b;
    }

    public final boolean isRegularFile() {
        return this.f3439a;
    }

    public a(boolean z10, boolean z11, long j10) {
        this.f3439a = z10;
        this.f3440b = z11;
        this.f3441c = j10;
    }

    public /* synthetic */ a(boolean z10, boolean z11, long j10, int i10, l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? 0L : j10);
    }
}
