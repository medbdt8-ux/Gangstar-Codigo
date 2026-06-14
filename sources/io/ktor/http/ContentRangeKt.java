package io.ktor.http;

import androidx.webkit.ProxyConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentRangeKt {
    @NotNull
    public static final String contentRangeHeaderValue(@Nullable LongRange longRange, @Nullable Long l10, @NotNull RangeUnits unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return contentRangeHeaderValue(longRange, l10, unit.getUnitToken());
    }

    public static /* synthetic */ String contentRangeHeaderValue$default(LongRange longRange, Long l10, RangeUnits rangeUnits, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        if ((i10 & 4) != 0) {
            rangeUnits = RangeUnits.f69483a;
        }
        return contentRangeHeaderValue(longRange, l10, rangeUnits);
    }

    @NotNull
    public static final String contentRangeHeaderValue(@Nullable LongRange longRange, @Nullable Long l10, @NotNull String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(unit);
        sb2.append(" ");
        if (longRange != null) {
            sb2.append(longRange.getFirst());
            sb2.append('-');
            sb2.append(longRange.getLast());
        } else {
            sb2.append('*');
        }
        sb2.append('/');
        Object obj = l10;
        if (l10 == null) {
            obj = ProxyConfig.MATCH_ALL_SCHEMES;
        }
        sb2.append(obj);
        return sb2.toString();
    }

    public static /* synthetic */ String contentRangeHeaderValue$default(LongRange longRange, Long l10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        if ((i10 & 4) != 0) {
            str = RangeUnits.f69483a.getUnitToken();
        }
        return contentRangeHeaderValue(longRange, l10, str);
    }
}
