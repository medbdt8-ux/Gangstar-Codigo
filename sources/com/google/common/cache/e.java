package com.google.common.cache;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f26344f;

    public e(long j10, long j11, long j12, long j13, long j14, long j15) {
        Preconditions.checkArgument(j10 >= 0);
        Preconditions.checkArgument(j11 >= 0);
        Preconditions.checkArgument(j12 >= 0);
        Preconditions.checkArgument(j13 >= 0);
        Preconditions.checkArgument(j14 >= 0);
        Preconditions.checkArgument(j15 >= 0);
        this.f26339a = j10;
        this.f26340b = j11;
        this.f26341c = j12;
        this.f26342d = j13;
        this.f26343e = j14;
        this.f26344f = j15;
    }

    public double averageLoadPenalty() {
        long jSaturatedAdd = LongMath.saturatedAdd(this.f26341c, this.f26342d);
        if (jSaturatedAdd == 0) {
            return 0.0d;
        }
        return this.f26343e / jSaturatedAdd;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f26339a == eVar.f26339a && this.f26340b == eVar.f26340b && this.f26341c == eVar.f26341c && this.f26342d == eVar.f26342d && this.f26343e == eVar.f26343e && this.f26344f == eVar.f26344f;
    }

    public long evictionCount() {
        return this.f26344f;
    }

    public int hashCode() {
        return Objects.hashCode(Long.valueOf(this.f26339a), Long.valueOf(this.f26340b), Long.valueOf(this.f26341c), Long.valueOf(this.f26342d), Long.valueOf(this.f26343e), Long.valueOf(this.f26344f));
    }

    public long hitCount() {
        return this.f26339a;
    }

    public double hitRate() {
        long jRequestCount = requestCount();
        if (jRequestCount == 0) {
            return 1.0d;
        }
        return this.f26339a / jRequestCount;
    }

    public long loadCount() {
        return LongMath.saturatedAdd(this.f26341c, this.f26342d);
    }

    public long loadExceptionCount() {
        return this.f26342d;
    }

    public double loadExceptionRate() {
        long jSaturatedAdd = LongMath.saturatedAdd(this.f26341c, this.f26342d);
        if (jSaturatedAdd == 0) {
            return 0.0d;
        }
        return this.f26342d / jSaturatedAdd;
    }

    public long loadSuccessCount() {
        return this.f26341c;
    }

    public e minus(e eVar) {
        return new e(Math.max(0L, LongMath.saturatedSubtract(this.f26339a, eVar.f26339a)), Math.max(0L, LongMath.saturatedSubtract(this.f26340b, eVar.f26340b)), Math.max(0L, LongMath.saturatedSubtract(this.f26341c, eVar.f26341c)), Math.max(0L, LongMath.saturatedSubtract(this.f26342d, eVar.f26342d)), Math.max(0L, LongMath.saturatedSubtract(this.f26343e, eVar.f26343e)), Math.max(0L, LongMath.saturatedSubtract(this.f26344f, eVar.f26344f)));
    }

    public long missCount() {
        return this.f26340b;
    }

    public double missRate() {
        long jRequestCount = requestCount();
        if (jRequestCount == 0) {
            return 0.0d;
        }
        return this.f26340b / jRequestCount;
    }

    public e plus(e eVar) {
        return new e(LongMath.saturatedAdd(this.f26339a, eVar.f26339a), LongMath.saturatedAdd(this.f26340b, eVar.f26340b), LongMath.saturatedAdd(this.f26341c, eVar.f26341c), LongMath.saturatedAdd(this.f26342d, eVar.f26342d), LongMath.saturatedAdd(this.f26343e, eVar.f26343e), LongMath.saturatedAdd(this.f26344f, eVar.f26344f));
    }

    public long requestCount() {
        return LongMath.saturatedAdd(this.f26339a, this.f26340b);
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("hitCount", this.f26339a).add("missCount", this.f26340b).add("loadSuccessCount", this.f26341c).add("loadExceptionCount", this.f26342d).add("totalLoadTime", this.f26343e).add("evictionCount", this.f26344f).toString();
    }

    public long totalLoadTime() {
        return this.f26343e;
    }
}
