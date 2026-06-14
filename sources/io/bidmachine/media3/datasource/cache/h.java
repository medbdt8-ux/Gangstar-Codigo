package io.bidmachine.media3.datasource.cache;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet f58441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f58442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f58443e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f58444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f58445b;

        public a(long j10, long j11) {
            this.f58444a = j10;
            this.f58445b = j11;
        }

        public boolean contains(long j10, long j11) {
            long j12 = this.f58445b;
            if (j12 == -1) {
                return j10 >= this.f58444a;
            }
            if (j11 == -1) {
                return false;
            }
            long j13 = this.f58444a;
            return j13 <= j10 && j10 + j11 <= j13 + j12;
        }

        public boolean intersects(long j10, long j11) {
            long j12 = this.f58444a;
            if (j12 > j10) {
                return j11 == -1 || j10 + j11 > j12;
            }
            long j13 = this.f58445b;
            return j13 == -1 || j12 + j13 > j10;
        }
    }

    public h(int i10, String str) {
        this(i10, str, i.f58446c);
    }

    public void addSpan(SimpleCacheSpan simpleCacheSpan) {
        this.f58441c.add(simpleCacheSpan);
    }

    public boolean applyMetadataMutations(ContentMetadataMutations contentMetadataMutations) {
        this.f58443e = this.f58443e.copyWithMutationsApplied(contentMetadataMutations);
        return !r2.equals(r0);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f58439a == hVar.f58439a && this.f58440b.equals(hVar.f58440b) && this.f58441c.equals(hVar.f58441c) && this.f58443e.equals(hVar.f58443e);
    }

    public long getCachedBytesLength(long j10, long j11) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(j11 >= 0);
        SimpleCacheSpan span = getSpan(j10, j11);
        if (span.isHoleSpan()) {
            return -Math.min(span.isOpenEnded() ? Long.MAX_VALUE : span.f58425c, j11);
        }
        long j12 = j10 + j11;
        long j13 = j12 >= 0 ? j12 : Long.MAX_VALUE;
        long jMax = span.f58424b + span.f58425c;
        if (jMax < j13) {
            for (SimpleCacheSpan simpleCacheSpan : this.f58441c.tailSet(span, false)) {
                long j14 = simpleCacheSpan.f58424b;
                if (j14 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j14 + simpleCacheSpan.f58425c);
                if (jMax >= j13) {
                    break;
                }
            }
        }
        return Math.min(jMax - j10, j11);
    }

    public i getMetadata() {
        return this.f58443e;
    }

    public SimpleCacheSpan getSpan(long j10, long j11) {
        SimpleCacheSpan simpleCacheSpanCreateLookup = SimpleCacheSpan.createLookup(this.f58440b, j10);
        SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) this.f58441c.floor(simpleCacheSpanCreateLookup);
        if (simpleCacheSpan != null && simpleCacheSpan.f58424b + simpleCacheSpan.f58425c > j10) {
            return simpleCacheSpan;
        }
        SimpleCacheSpan simpleCacheSpan2 = (SimpleCacheSpan) this.f58441c.ceiling(simpleCacheSpanCreateLookup);
        if (simpleCacheSpan2 != null) {
            long j12 = simpleCacheSpan2.f58424b - j10;
            j11 = j11 == -1 ? j12 : Math.min(j12, j11);
        }
        return SimpleCacheSpan.createHole(this.f58440b, j10, j11);
    }

    public TreeSet<SimpleCacheSpan> getSpans() {
        return this.f58441c;
    }

    public int hashCode() {
        return (((this.f58439a * 31) + this.f58440b.hashCode()) * 31) + this.f58443e.hashCode();
    }

    public boolean isEmpty() {
        return this.f58441c.isEmpty();
    }

    public boolean isFullyLocked(long j10, long j11) {
        for (int i10 = 0; i10 < this.f58442d.size(); i10++) {
            if (((a) this.f58442d.get(i10)).contains(j10, j11)) {
                return true;
            }
        }
        return false;
    }

    public boolean isFullyUnlocked() {
        return this.f58442d.isEmpty();
    }

    public boolean lockRange(long j10, long j11) {
        for (int i10 = 0; i10 < this.f58442d.size(); i10++) {
            if (((a) this.f58442d.get(i10)).intersects(j10, j11)) {
                return false;
            }
        }
        this.f58442d.add(new a(j10, j11));
        return true;
    }

    public boolean removeSpan(f fVar) {
        if (!this.f58441c.remove(fVar)) {
            return false;
        }
        File file = fVar.f58427f;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public SimpleCacheSpan setLastTouchTimestamp(SimpleCacheSpan simpleCacheSpan, long j10, boolean z10) {
        Assertions.checkState(this.f58441c.remove(simpleCacheSpan));
        File file = (File) Assertions.checkNotNull(simpleCacheSpan.f58427f);
        if (z10) {
            File cacheFile = SimpleCacheSpan.getCacheFile((File) Assertions.checkNotNull(file.getParentFile()), this.f58439a, simpleCacheSpan.f58424b, j10);
            if (file.renameTo(cacheFile)) {
                file = cacheFile;
            } else {
                Log.w("CachedContent", "Failed to rename " + file + " to " + cacheFile);
            }
        }
        SimpleCacheSpan simpleCacheSpanCopyWithFileAndLastTouchTimestamp = simpleCacheSpan.copyWithFileAndLastTouchTimestamp(file, j10);
        this.f58441c.add(simpleCacheSpanCopyWithFileAndLastTouchTimestamp);
        return simpleCacheSpanCopyWithFileAndLastTouchTimestamp;
    }

    public void unlockRange(long j10) {
        for (int i10 = 0; i10 < this.f58442d.size(); i10++) {
            if (((a) this.f58442d.get(i10)).f58444a == j10) {
                this.f58442d.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public h(int i10, String str, i iVar) {
        this.f58439a = i10;
        this.f58440b = str;
        this.f58443e = iVar;
        this.f58441c = new TreeSet();
        this.f58442d = new ArrayList();
    }
}
