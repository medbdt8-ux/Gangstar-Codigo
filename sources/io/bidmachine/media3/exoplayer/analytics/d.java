package io.bidmachine.media3.exoplayer.analytics;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.analytics.a;
import io.bidmachine.media3.exoplayer.source.z;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public interface a {
        void onAdPlaybackStarted(a.C0837a c0837a, String str, String str2);

        void onSessionActive(a.C0837a c0837a, String str);

        void onSessionCreated(a.C0837a c0837a, String str);

        void onSessionFinished(a.C0837a c0837a, String str, boolean z10);
    }

    boolean belongsToSession(a.C0837a c0837a, String str);

    void finishAllSessions(a.C0837a c0837a);

    @Nullable
    String getActiveSessionId();

    String getSessionForMediaPeriodId(Timeline timeline, z.b bVar);

    void setListener(a aVar);

    void updateSessions(a.C0837a c0837a);

    void updateSessionsWithDiscontinuity(a.C0837a c0837a, int i10);

    void updateSessionsWithTimelineChange(a.C0837a c0837a);
}
