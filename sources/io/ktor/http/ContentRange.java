package io.ktor.http;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ContentRange {

    public static final class Bounded extends ContentRange {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f69269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f69270b;

        public Bounded(long j10, long j11) {
            super(null);
            this.f69269a = j10;
            this.f69270b = j11;
        }

        public static /* synthetic */ Bounded copy$default(Bounded bounded, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = bounded.f69269a;
            }
            if ((i10 & 2) != 0) {
                j11 = bounded.f69270b;
            }
            return bounded.copy(j10, j11);
        }

        public final long component1() {
            return this.f69269a;
        }

        public final long component2() {
            return this.f69270b;
        }

        @NotNull
        public final Bounded copy(long j10, long j11) {
            return new Bounded(j10, j11);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bounded)) {
                return false;
            }
            Bounded bounded = (Bounded) obj;
            return this.f69269a == bounded.f69269a && this.f69270b == bounded.f69270b;
        }

        public final long getFrom() {
            return this.f69269a;
        }

        public final long getTo() {
            return this.f69270b;
        }

        public int hashCode() {
            return (Long.hashCode(this.f69269a) * 31) + Long.hashCode(this.f69270b);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f69269a);
            sb2.append('-');
            sb2.append(this.f69270b);
            return sb2.toString();
        }
    }

    public static final class Suffix extends ContentRange {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f69271a;

        public Suffix(long j10) {
            super(null);
            this.f69271a = j10;
        }

        public static /* synthetic */ Suffix copy$default(Suffix suffix, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = suffix.f69271a;
            }
            return suffix.copy(j10);
        }

        public final long component1() {
            return this.f69271a;
        }

        @NotNull
        public final Suffix copy(long j10) {
            return new Suffix(j10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Suffix) && this.f69271a == ((Suffix) obj).f69271a;
        }

        public final long getLastCount() {
            return this.f69271a;
        }

        public int hashCode() {
            return Long.hashCode(this.f69271a);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('-');
            sb2.append(this.f69271a);
            return sb2.toString();
        }
    }

    public static final class TailFrom extends ContentRange {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f69272a;

        public TailFrom(long j10) {
            super(null);
            this.f69272a = j10;
        }

        public static /* synthetic */ TailFrom copy$default(TailFrom tailFrom, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = tailFrom.f69272a;
            }
            return tailFrom.copy(j10);
        }

        public final long component1() {
            return this.f69272a;
        }

        @NotNull
        public final TailFrom copy(long j10) {
            return new TailFrom(j10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TailFrom) && this.f69272a == ((TailFrom) obj).f69272a;
        }

        public final long getFrom() {
            return this.f69272a;
        }

        public int hashCode() {
            return Long.hashCode(this.f69272a);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f69272a);
            sb2.append('-');
            return sb2.toString();
        }
    }

    public /* synthetic */ ContentRange(l lVar) {
        this();
    }

    private ContentRange() {
    }
}
