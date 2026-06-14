package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes10.dex */
public interface v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f72566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w f72567b;

        public a(w wVar) {
            this(wVar, wVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f72566a.equals(aVar.f72566a) && this.f72567b.equals(aVar.f72567b);
        }

        public int hashCode() {
            return (this.f72566a.hashCode() * 31) + this.f72567b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C3411b4.j.f36700d);
            sb2.append(this.f72566a);
            if (this.f72566a.equals(this.f72567b)) {
                str = "";
            } else {
                str = ", " + this.f72567b;
            }
            sb2.append(str);
            sb2.append(C3411b4.j.f36702e);
            return sb2.toString();
        }

        public a(w wVar, w wVar2) {
            this.f72566a = (w) io.odeeo.internal.s0.a.checkNotNull(wVar);
            this.f72567b = (w) io.odeeo.internal.s0.a.checkNotNull(wVar2);
        }
    }

    public static class b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f72568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f72569b;

        public b(long j10) {
            this(j10, 0L);
        }

        @Override // io.odeeo.internal.i.v
        public long getDurationUs() {
            return this.f72568a;
        }

        @Override // io.odeeo.internal.i.v
        public a getSeekPoints(long j10) {
            return this.f72569b;
        }

        @Override // io.odeeo.internal.i.v
        public boolean isSeekable() {
            return false;
        }

        public b(long j10, long j11) {
            this.f72568a = j10;
            this.f72569b = new a(j11 == 0 ? w.f72570c : new w(0L, j11));
        }
    }

    long getDurationUs();

    a getSeekPoints(long j10);

    boolean isSeekable();
}
