package io.bidmachine.media3.exoplayer.source.ads;

import androidx.annotation.CheckResult;
import io.bidmachine.media3.common.AdPlaybackState;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class ServerSideAdInsertionUtil {
    private static AdPlaybackState a(AdPlaybackState adPlaybackState, int i10, long j10, long j11) {
        long j12 = (-j10) + j11;
        while (true) {
            i10++;
            if (i10 >= adPlaybackState.f57175b) {
                return adPlaybackState;
            }
            long j13 = adPlaybackState.getAdGroup(i10).f57191a;
            if (j13 != Long.MIN_VALUE) {
                adPlaybackState = adPlaybackState.withAdGroupTimeUs(i10, j13 + j12);
            }
        }
    }

    @CheckResult
    public static AdPlaybackState addAdGroupToAdPlaybackState(AdPlaybackState adPlaybackState, long j10, long j11, long... jArr) {
        long mediaPeriodPositionUsForContent = getMediaPeriodPositionUsForContent(j10, -1, adPlaybackState);
        int i10 = adPlaybackState.f57178e;
        while (i10 < adPlaybackState.f57175b && adPlaybackState.getAdGroup(i10).f57191a != Long.MIN_VALUE && adPlaybackState.getAdGroup(i10).f57191a <= mediaPeriodPositionUsForContent) {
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
        int i11 = adPlaybackState.getAdGroup(i10).f57192b;
        if (i11 == -1) {
            return 0;
        }
        return i11;
    }

    public static long getMediaPeriodPositionUs(long j10, z.b bVar, AdPlaybackState adPlaybackState) {
        return bVar.isAd() ? getMediaPeriodPositionUsForAd(j10, bVar.f60801b, bVar.f60802c, adPlaybackState) : getMediaPeriodPositionUsForContent(j10, bVar.f60804e, adPlaybackState);
    }

    public static long getMediaPeriodPositionUsForAd(long j10, int i10, int i11, AdPlaybackState adPlaybackState) {
        int i12;
        AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i10);
        long j11 = j10 - adGroup.f57191a;
        int i13 = adPlaybackState.f57178e;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            AdPlaybackState.AdGroup adGroup2 = adPlaybackState.getAdGroup(i13);
            while (i12 < getAdCountInGroup(adPlaybackState, i13)) {
                j11 -= adGroup2.f57197g[i12];
                i12++;
            }
            j11 += adGroup2.f57199i;
            i13++;
        }
        if (i11 < getAdCountInGroup(adPlaybackState, i10)) {
            while (i12 < i11) {
                j11 -= adGroup.f57197g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long getMediaPeriodPositionUsForContent(long j10, int i10, AdPlaybackState adPlaybackState) {
        if (i10 == -1) {
            i10 = adPlaybackState.f57175b;
        }
        long j11 = 0;
        for (int i11 = adPlaybackState.f57178e; i11 < i10; i11++) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i11);
            long j12 = adGroup.f57191a;
            if (j12 == Long.MIN_VALUE || j12 > j10 - j11) {
                break;
            }
            for (int i12 = 0; i12 < getAdCountInGroup(adPlaybackState, i11); i12++) {
                j11 += adGroup.f57197g[i12];
            }
            long j13 = adGroup.f57199i;
            j11 -= j13;
            long j14 = adGroup.f57191a;
            long j15 = j10 - j11;
            if (j13 + j14 > j15) {
                return Math.max(j14, j15);
            }
        }
        return j10 - j11;
    }

    public static long getStreamPositionUs(Player player, AdPlaybackState adPlaybackState) {
        Timeline currentTimeline = player.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return -9223372036854775807L;
        }
        Timeline.Period period = currentTimeline.getPeriod(player.getCurrentPeriodIndex(), new Timeline.Period());
        if (!Objects.equals(period.getAdsId(), adPlaybackState.f57174a)) {
            return -9223372036854775807L;
        }
        if (!player.isPlayingAd()) {
            return getStreamPositionUsForContent(Util.msToUs(player.getCurrentPosition()) - period.getPositionInWindowUs(), -1, adPlaybackState);
        }
        return getStreamPositionUsForAd(Util.msToUs(player.getCurrentPosition()), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adPlaybackState);
    }

    public static long getStreamPositionUsForAd(long j10, int i10, int i11, AdPlaybackState adPlaybackState) {
        int i12;
        AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i10);
        long j11 = j10 + adGroup.f57191a;
        int i13 = adPlaybackState.f57178e;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            AdPlaybackState.AdGroup adGroup2 = adPlaybackState.getAdGroup(i13);
            while (i12 < getAdCountInGroup(adPlaybackState, i13)) {
                j11 += adGroup2.f57197g[i12];
                i12++;
            }
            j11 -= adGroup2.f57199i;
            i13++;
        }
        if (i11 < getAdCountInGroup(adPlaybackState, i10)) {
            while (i12 < i11) {
                j11 += adGroup.f57197g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long getStreamPositionUsForContent(long j10, int i10, AdPlaybackState adPlaybackState) {
        if (i10 == -1) {
            i10 = adPlaybackState.f57175b;
        }
        long j11 = 0;
        for (int i11 = adPlaybackState.f57178e; i11 < i10; i11++) {
            AdPlaybackState.AdGroup adGroup = adPlaybackState.getAdGroup(i11);
            long j12 = adGroup.f57191a;
            if (j12 == Long.MIN_VALUE || j12 > j10) {
                break;
            }
            long j13 = j12 + j11;
            for (int i12 = 0; i12 < getAdCountInGroup(adPlaybackState, i11); i12++) {
                j11 += adGroup.f57197g[i12];
            }
            long j14 = adGroup.f57199i;
            j11 -= j14;
            if (adGroup.f57191a + j14 > j10) {
                return Math.max(j13, j10 + j11);
            }
        }
        return j10 + j11;
    }

    public static long getStreamPositionUs(long j10, z.b bVar, AdPlaybackState adPlaybackState) {
        if (bVar.isAd()) {
            return getStreamPositionUsForAd(j10, bVar.f60801b, bVar.f60802c, adPlaybackState);
        }
        return getStreamPositionUsForContent(j10, bVar.f60804e, adPlaybackState);
    }
}
