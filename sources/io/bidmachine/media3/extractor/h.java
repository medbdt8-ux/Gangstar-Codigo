package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import e8.o;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public interface h {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f61708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f61709b;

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
            return this.f61708a.equals(aVar.f61708a) && this.f61709b.equals(aVar.f61709b);
        }

        public int hashCode() {
            return (this.f61708a.hashCode() * 31) + this.f61709b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C3411b4.j.f36700d);
            sb2.append(this.f61708a);
            if (this.f61708a.equals(this.f61709b)) {
                str = "";
            } else {
                str = ", " + this.f61709b;
            }
            sb2.append(str);
            sb2.append(C3411b4.j.f36702e);
            return sb2.toString();
        }

        public a(o oVar, o oVar2) {
            this.f61708a = (o) Assertions.checkNotNull(oVar);
            this.f61709b = (o) Assertions.checkNotNull(oVar2);
        }
    }

    public static class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f61710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f61711b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // io.bidmachine.media3.extractor.h
        public long getDurationUs() {
            return this.f61710a;
        }

        @Override // io.bidmachine.media3.extractor.h
        public a getSeekPoints(long j10) {
            return this.f61711b;
        }

        @Override // io.bidmachine.media3.extractor.h
        public boolean isSeekable() {
            return false;
        }

        public b(long j10, long j11) {
            this.f61710a = j10;
            this.f61711b = new a(j11 == 0 ? o.f54618c : new o(0L, j11));
        }
    }

    long getDurationUs();

    a getSeekPoints(long j10);

    boolean isSeekable();
}
