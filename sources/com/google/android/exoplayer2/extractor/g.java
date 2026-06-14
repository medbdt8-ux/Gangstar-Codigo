package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.ironsource.C3411b4;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public interface g {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f22096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f22097b;

        public a(o oVar) {
            this(oVar, oVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22096a.equals(aVar.f22096a) && this.f22097b.equals(aVar.f22097b);
        }

        public int hashCode() {
            return (this.f22096a.hashCode() * 31) + this.f22097b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C3411b4.j.f36700d);
            sb2.append(this.f22096a);
            if (this.f22096a.equals(this.f22097b)) {
                str = "";
            } else {
                str = ", " + this.f22097b;
            }
            sb2.append(str);
            sb2.append(C3411b4.j.f36702e);
            return sb2.toString();
        }

        public a(o oVar, o oVar2) {
            this.f22096a = (o) Assertions.checkNotNull(oVar);
            this.f22097b = (o) Assertions.checkNotNull(oVar2);
        }
    }

    public static class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f22098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f22099b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public long getDurationUs() {
            return this.f22098a;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public a getSeekPoints(long j10) {
            return this.f22099b;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public boolean isSeekable() {
            return false;
        }

        public b(long j10, long j11) {
            this.f22098a = j10;
            this.f22099b = new a(j11 == 0 ? o.f79716c : new o(0L, j11));
        }
    }

    long getDurationUs();

    a getSeekPoints(long j10);

    boolean isSeekable();
}
