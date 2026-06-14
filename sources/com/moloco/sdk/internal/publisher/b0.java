package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f48516e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48517f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdFormatType f48518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f48519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f48520c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ b0(AdFormatType adFormatType, long j10, kotlin.jvm.internal.l lVar) {
        this(adFormatType, j10);
    }

    public final long a(long j10) {
        long createAdObjectStartTime = j10 - getCreateAdObjectStartTime();
        long duration = DurationKt.toDuration(Duration.m8709getInWholeMillisecondsimpl(this.f48519b) - createAdObjectStartTime, DurationUnit.f78320c);
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdCreateLoadTimeoutManager", this.f48518a + " timeout: " + ((Object) Duration.m8733toStringimpl(this.f48519b)) + " , create ad duration: " + createAdObjectStartTime + " ms (createTime: " + getCreateAdObjectStartTime() + " ms, loadStartTime: " + j10 + " ms). Return value: " + ((Object) Duration.m8733toStringimpl(duration)), false, 4, null);
        return duration;
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public long getCreateAdObjectStartTime() {
        return this.f48520c;
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public void setCreateAdObjectStartTime(long j10) {
        this.f48520c = j10;
    }

    public b0(AdFormatType adFormatType, long j10) {
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        this.f48518a = adFormatType;
        this.f48519b = j10;
    }
}
