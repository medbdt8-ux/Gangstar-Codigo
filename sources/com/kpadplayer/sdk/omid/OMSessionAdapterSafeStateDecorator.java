package com.kpadplayer.sdk.omid;

import com.kpadplayer.general.utils.KPLogger;

/* JADX INFO: loaded from: classes7.dex */
public class OMSessionAdapterSafeStateDecorator implements OMSessionAdapter {
    public static final String TAG = "OMSessionAdapterSafeStateDecorator";
    private OMSessionAdapter adSession;
    private SessionState sessionState = SessionState.notStarted;

    private enum SessionState {
        notStarted,
        started,
        finished
    }

    public OMSessionAdapterSafeStateDecorator(OMSessionAdapter oMSessionAdapter) {
        this.adSession = oMSessionAdapter;
    }

    @Override // com.kpadplayer.sdk.omid.OMSessionAdapter
    public void finish() {
        if (this.sessionState == SessionState.started) {
            String str = TAG;
            KPLogger.d(str, "OMSDK implementation: OMSessionAdapter.finish() invoked");
            this.adSession.finish();
            KPLogger.d(str, "OMSDK implementation: OMSessionAdapter.finish() complete");
            this.sessionState = SessionState.finished;
            return;
        }
        KPLogger.d(TAG, "OMSDK implementation: OMSessionAdapter.finish() is called, while session state is " + this.sessionState.name() + ", ignoring");
    }

    @Override // com.kpadplayer.sdk.omid.OMSessionAdapter
    public void start() {
        if (this.sessionState == SessionState.notStarted) {
            String str = TAG;
            KPLogger.d(str, "OMSDK implementation: OMSessionAdapter.start() invoked");
            this.adSession.start();
            KPLogger.d(str, "OMSDK implementation: OMSessionAdapter.start() complete");
            this.sessionState = SessionState.started;
            return;
        }
        KPLogger.w(TAG, "OMSDK implementation: OMSessionAdapter.start() is called, while session state is " + this.sessionState.name() + ", ignoring");
    }
}
