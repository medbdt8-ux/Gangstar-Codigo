package ta;

import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f82671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f82672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f82673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f82674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Month f82675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f82676f;

    @NotNull
    public final GMTDate build() {
        Integer num = this.f82671a;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        Integer num2 = this.f82672b;
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = num2.intValue();
        Integer num3 = this.f82673c;
        Intrinsics.checkNotNull(num3);
        int iIntValue3 = num3.intValue();
        Integer num4 = this.f82674d;
        Intrinsics.checkNotNull(num4);
        int iIntValue4 = num4.intValue();
        Month month = getMonth();
        Integer num5 = this.f82676f;
        Intrinsics.checkNotNull(num5);
        return DateJvmKt.GMTDate(iIntValue, iIntValue2, iIntValue3, iIntValue4, month, num5.intValue());
    }

    @Nullable
    public final Integer getDayOfMonth() {
        return this.f82674d;
    }

    @Nullable
    public final Integer getHours() {
        return this.f82673c;
    }

    @Nullable
    public final Integer getMinutes() {
        return this.f82672b;
    }

    @NotNull
    public final Month getMonth() {
        Month month = this.f82675e;
        if (month != null) {
            return month;
        }
        Intrinsics.throwUninitializedPropertyAccessException("month");
        return null;
    }

    @Nullable
    public final Integer getSeconds() {
        return this.f82671a;
    }

    @Nullable
    public final Integer getYear() {
        return this.f82676f;
    }

    public final void setDayOfMonth(@Nullable Integer num) {
        this.f82674d = num;
    }

    public final void setHours(@Nullable Integer num) {
        this.f82673c = num;
    }

    public final void setMinutes(@Nullable Integer num) {
        this.f82672b = num;
    }

    public final void setMonth(@NotNull Month month) {
        Intrinsics.checkNotNullParameter(month, "<set-?>");
        this.f82675e = month;
    }

    public final void setSeconds(@Nullable Integer num) {
        this.f82671a = num;
    }

    public final void setYear(@Nullable Integer num) {
        this.f82676f = num;
    }
}
