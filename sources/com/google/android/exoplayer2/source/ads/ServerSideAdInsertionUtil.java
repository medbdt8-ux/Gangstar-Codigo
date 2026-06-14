package com.google.android.exoplayer2.source.ads;

import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class ServerSideAdInsertionUtil {
    private static AdPlaybackState a(AdPlaybackState adPlaybackState, int i10, long j10, long j11) {
        long j12 = (-j10) + j11;
        while (true) {
            i10++;
            if (i10 >= adPlaybackState.f23675b) {
                return adPlaybackState;
            }
            long j13 = adPlaybackState.getAdGroup(i10).f23681a;
            if (j13 != Long.MIN_VALUE) {
                adPlaybackState = adPlaybackState.withAdGroupTimeUs(i10, j13 + j12);
            }
        }
    }

    @CheckResult
    public static AdPlaybackState addAdGroupToAdPlaybackState(AdPlaybackState adPlaybackState, long j10, long j11, long... jArr) {
        long mediaPeriodPositionUsForContent = getMediaPeriodPositionUsForContent(j10, -1, adPlaybackState);
        int i10 = adPlaybackState.f23678f;
        while (i10 < adPlaybackState.f23675b && adPlaybackState.getAdGroup(i10).f23681a != Long.MIN_VALUE && adPlaybackState.getAdGroup(i10).f23681a <= mediaPeriodPositionUsForContent) {
            i10++;
        }
        AdPlaybackState adPlaybackStateWithContentResumeOffsetUs = adPlaybackState.withNewAdGroup(i10, mediaPeriodPositionUsForContent).withIsServerSideInserted(i10, true).withAdCount(i10, jArr.length).withAdDurationsUs(i10, jArr).withContentResumeOffsetUs(i10, j11);
        AdPlaybackState adPlaybackStateWithSkippedAd = adPlaybackStateWithContentResumeOffsetUs;
        for (int i11 = 0; i11 < jArr.length && jArr[i11] == 0; i11++) {
            adPlaybackStateWithSkippedAd = adPlaybackStateWithSkippedAd.withSkippedAd(i10, i11);
        }
        return a(adPlaybackStateWithSkippedAd, i10, Util.sum(jArr), j11);
    }

    public static int getAdCountInGroup(AdPlaybackState adPlaybackState, int i10) {
        int i11 = adPlaybackState.getAdGroup(i10).f23682b;
        if (i11 == -1) {
            return 0;
        }
        return i11;
    }

    public static long getMediaPeriodPositionUs(long j10, v vVar, AdPlaybackState adPlaybackState) {
        return vVar.isAd() ? getMediaPeriodPositionUsForAd(j10, vVar.f23925b, vVar.f23926c, adPlaybackState) : getMediaPeriodPositionUsForContent(j10, vVar.f23928e, adPlaybackState);
    }

    public static long getMediaPeriodPositionUsForAd(long j10, int i10, int i11, AdPlaybackState adPlaybackState) {
        int i12;
        AdPlaybackState.b adGroup = adPlaybackState.getAdGroup(i10);
        long j11 = j10 - adGroup.f23681a;
        int i13 = adPlaybackState.f23678f;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            AdPlaybackState.b adGroup2 = adPlaybackState.getAdGroup(i13);
            while (i12 < getAdCountInGroup(adPlaybackState, i13)) {
                j11 -= adGroup2.f23686g[i12];
                i12++;
            }
            j11 += adGroup2.f23687h;
            i13++;
        }
        if (i11 < getAdCountInGroup(adPlaybackState, i10)) {
            while (i12 < i11) {
                j11 -= adGroup.f23686g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long getMediaPeriodPositionUsForContent(long j10, int i10, AdPlaybackState adPlaybackState) {
        if (i10 == -1) {
            i10 = adPlaybackState.f23675b;
        }
        long j11 = 0;
        for (int i11 = adPlaybackState.f23678f; i11 < i10; i11++) {
            AdPlaybackState.b adGroup = adPlaybackState.getAdGroup(i11);
            long j12 = adGroup.f23681a;
            if (j12 == Long.MIN_VALUE || j12 > j10 - j11) {
                break;
            }
            for (int i12 = 0; i12 < getAdCountInGroup(adPlaybackState, i11); i12++) {
                j11 += adGroup.f23686g[i12];
            }
            long j13 = adGroup.f23687h;
            j11 -= j13;
            long j14 = adGroup.f23681a;
            long j15 = j10 - j11;
            if (j13 + j14 > j15) {
                return Math.max(j14, j15);
            }
        }
        return j10 - j11;
    }

    public static long getStreamPositionUs(a3 a3Var, AdPlaybackState adPlaybackState) {
        s3 currentTimeline = a3Var.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        s3.b period = currentTimeline.getPeriod(a3Var.getCurrentPeriodIndex(), new s3.b());
        if (!Util.areEqual(period.getAdsId(), adPlaybackState.f23674a)) {
            return -9223372036854775807L;
        }
        if (!a3Var.isPlayingAd()) {
            return getStreamPositionUsForContent(Util.msToUs(a3Var.getCurrentPosition()) - period.getPositionInWindowUs(), -1, adPlaybackState);
        }
        return getStreamPositionUsForAd(Util.msToUs(a3Var.getCurrentPosition()), a3Var.getCurrentAdGroupIndex(), a3Var.getCurrentAdIndexInAdGroup(), adPlaybackState);
    }

    public static long getStreamPositionUsForAd(long j10, int i10, int i11, AdPlaybackState adPlaybackState) {
        int i12;
        AdPlaybackState.b adGroup = adPlaybackState.getAdGroup(i10);
        long j11 = j10 + adGroup.f23681a;
        int i13 = adPlaybackState.f23678f;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            AdPlaybackState.b adGroup2 = adPlaybackState.getAdGroup(i13);
            while (i12 < getAdCountInGroup(adPlaybackState, i13)) {
                j11 += adGroup2.f23686g[i12];
                i12++;
            }
            j11 -= adGroup2.f23687h;
            i13++;
        }
        if (i11 < getAdCountInGroup(adPlaybackState, i10)) {
            while (i12 < i11) {
                j11 += adGroup.f23686g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long getStreamPositionUsForContent(long j10, int i10, AdPlaybackState adPlaybackState) {
        if (i10 == -1) {
            i10 = adPlaybackState.f23675b;
        }
        long j11 = 0;
        for (int i11 = adPlaybackState.f23678f; i11 < i10; i11++) {
            AdPlaybackState.b adGroup = adPlaybackState.getAdGroup(i11);
            long j12 = adGroup.f23681a;
            if (j12 == Long.MIN_VALUE || j12 > j10) {
                break;
            }
            long j13 = j12 + j11;
            for (int i12 = 0; i12 < getAdCountInGroup(adPlaybackState, i11); i12++) {
                j11 += adGroup.f23686g[i12];
            }
            long j14 = adGroup.f23687h;
            j11 -= j14;
            if (adGroup.f23681a + j14 > j10) {
                return Math.max(j13, j10 + j11);
            }
        }
        return j10 + j11;
    }

    public static long getStreamPositionUs(long j10, v vVar, AdPlaybackState adPlaybackState) {
        if (vVar.isAd()) {
            return getStreamPositionUsForAd(j10, vVar.f23925b, vVar.f23926c, adPlaybackState);
        }
        return getStreamPositionUsForContent(j10, vVar.f23928e, adPlaybackState);
    }
}
