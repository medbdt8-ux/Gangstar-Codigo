package com.google.android.exoplayer2.analytics;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.analytics.a;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public interface a {
        void onAdPlaybackStarted(a.C0302a c0302a, String str, String str2);

        void onSessionActive(a.C0302a c0302a, String str);

        void onSessionCreated(a.C0302a c0302a, String str);

        void onSessionFinished(a.C0302a c0302a, String str, boolean z10);
    }

    boolean belongsToSession(a.C0302a c0302a, String str);

    void finishAllSessions(a.C0302a c0302a);

    @Nullable
    String getActiveSessionId();

    String getSessionForMediaPeriodId(s3 s3Var, w.b bVar);

    void setListener(a aVar);

    void updateSessions(a.C0302a c0302a);

    void updateSessionsWithDiscontinuity(a.C0302a c0302a, int i10);

    void updateSessionsWithTimelineChange(a.C0302a c0302a);
}
