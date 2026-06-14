package c8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5083c;

    public interface a {
    }

    public interface b {
    }

    public c(@Nullable String str, @Nullable String str2, b bVar) {
        this(str, str2, bVar, 0);
    }

    public boolean isBitrateLoggingAllowed() {
        throw null;
    }

    public boolean isBufferLengthLoggingAllowed() {
        throw null;
    }

    public boolean isBufferStarvationLoggingAllowed() {
        throw null;
    }

    public boolean isContentIdLoggingAllowed() {
        throw null;
    }

    public boolean isDeadlineLoggingAllowed() {
        throw null;
    }

    public boolean isMaximumRequestThroughputLoggingAllowed() {
        throw null;
    }

    public boolean isMeasuredThroughputLoggingAllowed() {
        throw null;
    }

    public boolean isNextObjectRequestLoggingAllowed() {
        throw null;
    }

    public boolean isNextRangeRequestLoggingAllowed() {
        throw null;
    }

    public boolean isObjectDurationLoggingAllowed() {
        throw null;
    }

    public boolean isObjectTypeLoggingAllowed() {
        throw null;
    }

    public boolean isPlaybackRateLoggingAllowed() {
        throw null;
    }

    public boolean isSessionIdLoggingAllowed() {
        throw null;
    }

    public boolean isStartupLoggingAllowed() {
        throw null;
    }

    public boolean isStreamTypeLoggingAllowed() {
        throw null;
    }

    public boolean isStreamingFormatLoggingAllowed() {
        throw null;
    }

    public boolean isTopBitrateLoggingAllowed() {
        throw null;
    }

    public c(@Nullable String str, @Nullable String str2, b bVar, int i10) {
        boolean z10 = true;
        Assertions.checkArgument(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z10 = false;
        }
        Assertions.checkArgument(z10);
        Assertions.checkNotNull(bVar);
        this.f5081a = str;
        this.f5082b = str2;
        this.f5083c = i10;
    }
}
