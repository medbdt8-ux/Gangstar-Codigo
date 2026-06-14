package io.ktor.http.cio.internals;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f69575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69576b;

    public e(int i10, int i11) {
        this.f69575a = i10;
        this.f69576b = i11;
    }

    public final int getEnd() {
        return this.f69576b;
    }

    public final int getStart() {
        return this.f69575a;
    }

    public final void setEnd(int i10) {
        this.f69576b = i10;
    }

    public final void setStart(int i10) {
        this.f69575a = i10;
    }

    @NotNull
    public String toString() {
        return "MutableRange(start=" + this.f69575a + ", end=" + this.f69576b + ')';
    }
}
