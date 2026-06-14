package i2;

import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u1 f55202b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f55203a;

    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f55204b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f55205a;

        public a(LogSessionId logSessionId) {
            this.f55205a = logSessionId;
        }
    }

    static {
        f55202b = Util.f25287a < 31 ? new u1() : new u1(a.f55204b);
    }

    public u1() {
        this((a) null);
        Assertions.checkState(Util.f25287a < 31);
    }

    @RequiresApi(31)
    public LogSessionId getLogSessionId() {
        return ((a) Assertions.checkNotNull(this.f55203a)).f55205a;
    }

    @RequiresApi(31)
    public u1(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    private u1(a aVar) {
        this.f55203a = aVar;
    }
}
