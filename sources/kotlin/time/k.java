package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
interface k {

    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f78343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f78344b;

        public a(@NotNull String error, @NotNull CharSequence input) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(input, "input");
            this.f78343a = error;
            this.f78344b = input;
        }

        @NotNull
        public final String getError() {
            return this.f78343a;
        }

        @NotNull
        public final CharSequence getInput() {
            return this.f78344b;
        }

        @Override // kotlin.time.k
        @NotNull
        public Instant toInstant() {
            throw new InstantFormatException(this.f78343a + " when parsing an Instant from \"" + InstantKt.t(this.f78344b, 64) + '\"');
        }

        @Override // kotlin.time.k
        @Nullable
        public Instant toInstantOrNull() {
            return null;
        }
    }

    public static final class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f78345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78346b;

        public b(long j10, int i10) {
            this.f78345a = j10;
            this.f78346b = i10;
        }

        public final long getEpochSeconds() {
            return this.f78345a;
        }

        public final int getNanosecondsOfSecond() {
            return this.f78346b;
        }

        @Override // kotlin.time.k
        @NotNull
        public Instant toInstant() {
            long j10 = this.f78345a;
            Instant.Companion companion = Instant.f78327a;
            if (j10 >= companion.getMIN$kotlin_stdlib().getEpochSeconds() && this.f78345a <= companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return companion.fromEpochSeconds(this.f78345a, this.f78346b);
            }
            throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + this.f78345a + ')');
        }

        @Override // kotlin.time.k
        @Nullable
        public Instant toInstantOrNull() {
            long j10 = this.f78345a;
            Instant.Companion companion = Instant.f78327a;
            if (j10 < companion.getMIN$kotlin_stdlib().getEpochSeconds() || this.f78345a > companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return null;
            }
            return companion.fromEpochSeconds(this.f78345a, this.f78346b);
        }
    }

    @NotNull
    Instant toInstant();

    @Nullable
    Instant toInstantOrNull();
}
