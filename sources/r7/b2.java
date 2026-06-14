package r7;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b2 f82171d = new b2("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f82173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f82174c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LogSessionId f82175a = LogSessionId.LOG_SESSION_ID_NONE;

        public void setLogSessionId(LogSessionId logSessionId) {
            Assertions.checkState(this.f82175a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.f82175a = logSessionId;
        }
    }

    public b2(String str) {
        this.f82172a = str;
        this.f82173b = Util.f58026a >= 31 ? new a() : null;
        this.f82174c = new Object();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Objects.equals(this.f82172a, b2Var.f82172a) && Objects.equals(this.f82173b, b2Var.f82173b) && Objects.equals(this.f82174c, b2Var.f82174c);
    }

    @RequiresApi(31)
    public synchronized LogSessionId getLogSessionId() {
        return ((a) Assertions.checkNotNull(this.f82173b)).f82175a;
    }

    public int hashCode() {
        return Objects.hash(this.f82172a, this.f82173b, this.f82174c);
    }

    @RequiresApi(31)
    public synchronized void setLogSessionId(LogSessionId logSessionId) {
        ((a) Assertions.checkNotNull(this.f82173b)).setLogSessionId(logSessionId);
    }
}
