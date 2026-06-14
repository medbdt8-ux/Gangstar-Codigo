package na;

import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f80051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f80052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f80053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f80054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Month f80055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f80056f;

    @NotNull
    public final GMTDate build() {
        Integer num = this.f80051a;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Integer num2 = this.f80052b;
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = num2.intValue();
        Integer num3 = this.f80053c;
        Intrinsics.checkNotNull(num3);
        int iIntValue3 = num3.intValue();
        Integer num4 = this.f80054d;
        Intrinsics.checkNotNull(num4);
        int iIntValue4 = num4.intValue();
        Month month = this.f80055e;
        Intrinsics.checkNotNull(month);
        Integer num5 = this.f80056f;
        Intrinsics.checkNotNull(num5);
        return DateJvmKt.GMTDate(iIntValue, iIntValue2, iIntValue3, iIntValue4, month, num5.intValue());
    }

    @Nullable
    public final Integer getDayOfMonth() {
        return this.f80054d;
    }

    @Nullable
    public final Integer getHours() {
        return this.f80053c;
    }

    @Nullable
    public final Integer getMinutes() {
        return this.f80052b;
    }

    @Nullable
    public final Month getMonth() {
        return this.f80055e;
    }

    @Nullable
    public final Integer getSeconds() {
        return this.f80051a;
    }

    @Nullable
    public final Integer getYear() {
        return this.f80056f;
    }

    public final void setDayOfMonth(@Nullable Integer num) {
        this.f80054d = num;
    }

    public final void setHours(@Nullable Integer num) {
        this.f80053c = num;
    }

    public final void setMinutes(@Nullable Integer num) {
        this.f80052b = num;
    }

    public final void setMonth(@Nullable Month month) {
        this.f80055e = month;
    }

    public final void setSeconds(@Nullable Integer num) {
        this.f80051a = num;
    }

    public final void setYear(@Nullable Integer num) {
        this.f80056f = num;
    }
}
