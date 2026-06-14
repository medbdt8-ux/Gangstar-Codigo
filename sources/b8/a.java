package b8;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.text.Cue;

/* JADX INFO: loaded from: classes9.dex */
interface a {
    boolean addCues(v8.d dVar, long j10);

    void clear();

    void discardCuesBeforeTimeUs(long j10);

    ImmutableList<Cue> getCuesAtTimeUs(long j10);

    long getNextCueChangeTimeUs(long j10);

    long getPreviousCueChangeTimeUs(long j10);
}
