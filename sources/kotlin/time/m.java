package kotlin.time;

import com.applovin.sdk.AppLovinErrorCodes;
import com.tapjoy.TapjoyCacheKt;
import io.didomi.sdk.config.app.SyncConfiguration;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f78349h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f78353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f78354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f78355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f78356g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final m fromInstant(@NotNull Instant instant) {
            long j10;
            Intrinsics.checkNotNullParameter(instant, "instant");
            long epochSeconds = instant.getEpochSeconds();
            long j11 = epochSeconds / TapjoyCacheKt.DEFAULT_TIME_TO_LIVE;
            if ((epochSeconds ^ TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) < 0 && j11 * TapjoyCacheKt.DEFAULT_TIME_TO_LIVE != epochSeconds) {
                j11--;
            }
            long j12 = epochSeconds % TapjoyCacheKt.DEFAULT_TIME_TO_LIVE;
            int i10 = (int) (j12 + (TapjoyCacheKt.DEFAULT_TIME_TO_LIVE & (((j12 ^ TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) & ((-j12) | j12)) >> 63)));
            long j13 = (j11 + ((long) 719528)) - ((long) 60);
            if (j13 < 0) {
                long j14 = 146097;
                long j15 = ((j13 + 1) / j14) - 1;
                j10 = ((long) 400) * j15;
                j13 += (-j15) * j14;
            } else {
                j10 = 0;
            }
            long j16 = 400;
            long j17 = ((j16 * j13) + ((long) 591)) / ((long) 146097);
            long j18 = 365;
            long j19 = 4;
            long j20 = 100;
            long j21 = j13 - ((((j18 * j17) + (j17 / j19)) - (j17 / j20)) + (j17 / j16));
            if (j21 < 0) {
                j17--;
                j21 = j13 - ((((j18 * j17) + (j17 / j19)) - (j17 / j20)) + (j17 / j16));
            }
            int i11 = (int) j21;
            int i12 = ((i11 * 5) + 2) / 153;
            int i13 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
            int i14 = i10 / 3600;
            int i15 = i10 - (i14 * 3600);
            int i16 = i15 / 60;
            return new m((int) (j17 + j10 + ((long) (i12 / 10))), ((i12 + 2) % 12) + 1, i13, i14, i16, i15 - (i16 * 60), instant.getNanosecondsOfSecond());
        }

        private a() {
        }
    }

    public m(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f78350a = i10;
        this.f78351b = i11;
        this.f78352c = i12;
        this.f78353d = i13;
        this.f78354e = i14;
        this.f78355f = i15;
        this.f78356g = i16;
    }

    public final int getDay() {
        return this.f78352c;
    }

    public final int getHour() {
        return this.f78353d;
    }

    public final int getMinute() {
        return this.f78354e;
    }

    public final int getMonth() {
        return this.f78351b;
    }

    public final int getNanosecond() {
        return this.f78356g;
    }

    public final int getSecond() {
        return this.f78355f;
    }

    public final int getYear() {
        return this.f78350a;
    }

    public final <T> T toInstant(int i10, @NotNull p buildInstant) {
        Intrinsics.checkNotNullParameter(buildInstant, "buildInstant");
        long year = getYear();
        long j10 = ((long) 365) * year;
        long month = (year >= 0 ? j10 + (((((long) 3) + year) / ((long) 4)) - ((((long) 99) + year) / ((long) 100))) + ((year + ((long) 399)) / ((long) 400)) : j10 - (((year / ((long) (-4))) - (year / ((long) (-100)))) + (year / ((long) AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR)))) + ((long) (((getMonth() * 367) - 362) / 12)) + ((long) (getDay() - 1));
        if (getMonth() > 2) {
            month = !InstantKt.isLeapYear(getYear()) ? month - 2 : (-1) + month;
        }
        return (T) buildInstant.invoke(Long.valueOf((((month - ((long) 719528)) * ((long) SyncConfiguration.DEFAULT_FREQUENCY)) + ((long) (((getHour() * 3600) + (getMinute() * 60)) + getSecond()))) - ((long) i10)), Integer.valueOf(getNanosecond()));
    }

    @NotNull
    public String toString() {
        return "UnboundLocalDateTime(" + this.f78350a + '-' + this.f78351b + '-' + this.f78352c + ' ' + this.f78353d + ':' + this.f78354e + ':' + this.f78355f + '.' + this.f78356g + ')';
    }
}
