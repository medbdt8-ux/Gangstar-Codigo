package z9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f83569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f83570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f83571c;

    public j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f83569a = jCurrentTimeMillis;
        this.f83570b = jCurrentTimeMillis;
    }

    @Nullable
    public Map<String, Object> getEventParameters() {
        return this.f83571c;
    }

    public long getFinishTimeMs() {
        return this.f83570b;
    }

    public long getStartTimeMs() {
        return this.f83569a;
    }

    public void setFinishTimeMs(long j10) {
        this.f83570b = Math.max(j10, this.f83569a);
    }

    @NonNull
    public j withParameter(@NonNull String str, @NonNull Object obj) {
        if (this.f83571c == null) {
            this.f83571c = new HashMap();
        }
        this.f83571c.put(str, obj);
        return this;
    }
}
