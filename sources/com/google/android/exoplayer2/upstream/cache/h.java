package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet f25137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f25138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f25139e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f25140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f25141b;

        public a(long j10, long j11) {
            this.f25140a = j10;
            this.f25141b = j11;
        }

        public boolean contains(long j10, long j11) {
            long j12 = this.f25141b;
            if (j12 == -1) {
                return j10 >= this.f25140a;
            }
            if (j11 == -1) {
                return false;
            }
            long j13 = this.f25140a;
            return j13 <= j10 && j10 + j11 <= j13 + j12;
        }

        public boolean intersects(long j10, long j11) {
            long j12 = this.f25140a;
            if (j12 > j10) {
                return j11 == -1 || j10 + j11 > j12;
            }
            long j13 = this.f25141b;
            return j13 == -1 || j12 + j13 > j10;
        }
    }

    public h(int i10, String str) {
        this(i10, str, i.f25142c);
    }

    public void addSpan(SimpleCacheSpan simpleCacheSpan) {
        this.f25137c.add(simpleCacheSpan);
    }

    public boolean applyMetadataMutations(ContentMetadataMutations contentMetadataMutations) {
        this.f25139e = this.f25139e.copyWithMutationsApplied(contentMetadataMutations);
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
        return this.f25135a == hVar.f25135a && this.f25136b.equals(hVar.f25136b) && this.f25137c.equals(hVar.f25137c) && this.f25139e.equals(hVar.f25139e);
    }

    public long getCachedBytesLength(long j10, long j11) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(j11 >= 0);
        SimpleCacheSpan span = getSpan(j10, j11);
        if (span.isHoleSpan()) {
            return -Math.min(span.isOpenEnded() ? Long.MAX_VALUE : span.f25121c, j11);
        }
        long j12 = j10 + j11;
        long j13 = j12 >= 0 ? j12 : Long.MAX_VALUE;
        long jMax = span.f25120b + span.f25121c;
        if (jMax < j13) {
            for (SimpleCacheSpan simpleCacheSpan : this.f25137c.tailSet(span, false)) {
                long j14 = simpleCacheSpan.f25120b;
                if (j14 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j14 + simpleCacheSpan.f25121c);
                if (jMax >= j13) {
                    break;
                }
            }
        }
        return Math.min(jMax - j10, j11);
    }

    public i getMetadata() {
        return this.f25139e;
    }

    public SimpleCacheSpan getSpan(long j10, long j11) {
        SimpleCacheSpan simpleCacheSpanCreateLookup = SimpleCacheSpan.createLookup(this.f25136b, j10);
        SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) this.f25137c.floor(simpleCacheSpanCreateLookup);
        if (simpleCacheSpan != null && simpleCacheSpan.f25120b + simpleCacheSpan.f25121c > j10) {
            return simpleCacheSpan;
        }
        SimpleCacheSpan simpleCacheSpan2 = (SimpleCacheSpan) this.f25137c.ceiling(simpleCacheSpanCreateLookup);
        if (simpleCacheSpan2 != null) {
            long j12 = simpleCacheSpan2.f25120b - j10;
            j11 = j11 == -1 ? j12 : Math.min(j12, j11);
        }
        return SimpleCacheSpan.createHole(this.f25136b, j10, j11);
    }

    public TreeSet<SimpleCacheSpan> getSpans() {
        return this.f25137c;
    }

    public int hashCode() {
        return (((this.f25135a * 31) + this.f25136b.hashCode()) * 31) + this.f25139e.hashCode();
    }

    public boolean isEmpty() {
        return this.f25137c.isEmpty();
    }

    public boolean isFullyLocked(long j10, long j11) {
        for (int i10 = 0; i10 < this.f25138d.size(); i10++) {
            if (((a) this.f25138d.get(i10)).contains(j10, j11)) {
                return true;
            }
        }
        return false;
    }

    public boolean isFullyUnlocked() {
        return this.f25138d.isEmpty();
    }

    public boolean lockRange(long j10, long j11) {
        for (int i10 = 0; i10 < this.f25138d.size(); i10++) {
            if (((a) this.f25138d.get(i10)).intersects(j10, j11)) {
                return false;
            }
        }
        this.f25138d.add(new a(j10, j11));
        return true;
    }

    public boolean removeSpan(f fVar) {
        if (!this.f25137c.remove(fVar)) {
            return false;
        }
        File file = fVar.f25123f;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public SimpleCacheSpan setLastTouchTimestamp(SimpleCacheSpan simpleCacheSpan, long j10, boolean z10) {
        Assertions.checkState(this.f25137c.remove(simpleCacheSpan));
        File file = (File) Assertions.checkNotNull(simpleCacheSpan.f25123f);
        if (z10) {
            File cacheFile = SimpleCacheSpan.getCacheFile((File) Assertions.checkNotNull(file.getParentFile()), this.f25135a, simpleCacheSpan.f25120b, j10);
            if (file.renameTo(cacheFile)) {
                file = cacheFile;
            } else {
                Log.w("CachedContent", "Failed to rename " + file + " to " + cacheFile);
            }
        }
        SimpleCacheSpan simpleCacheSpanCopyWithFileAndLastTouchTimestamp = simpleCacheSpan.copyWithFileAndLastTouchTimestamp(file, j10);
        this.f25137c.add(simpleCacheSpanCopyWithFileAndLastTouchTimestamp);
        return simpleCacheSpanCopyWithFileAndLastTouchTimestamp;
    }

    public void unlockRange(long j10) {
        for (int i10 = 0; i10 < this.f25138d.size(); i10++) {
            if (((a) this.f25138d.get(i10)).f25140a == j10) {
                this.f25138d.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public h(int i10, String str, i iVar) {
        this.f25135a = i10;
        this.f25136b = str;
        this.f25139e = iVar;
        this.f25137c = new TreeSet();
        this.f25138d = new ArrayList();
    }
}
