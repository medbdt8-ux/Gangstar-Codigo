package com.singular.sdk.internal;

import android.app.Application;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.singular.sdk.internal.BroadcastReceivers;

/* JADX INFO: loaded from: classes8.dex */
class SessionManager {
    private static final SingularLog logger = SingularLog.getLogger("Session");
    private final BroadcastReceivers.NetworkChange networkChangeReceiver;
    private final SingularInstance singular;
    private boolean usingForegroundTracking = false;
    private long sessionId = -1;
    private long lastSessionPauseTime = -1;
    private long sequence = 0;
    private boolean inForeground = true;

    SessionManager(SingularInstance singularInstance) {
        this.singular = singularInstance;
        this.networkChangeReceiver = new BroadcastReceivers.NetworkChange(singularInstance);
        load();
        startNewSessionIfNeeded(Utils.getCurrentTimeMillis());
        enableForegroundTracking((Application) singularInstance.getContext());
        registerNetworkChangeReceiver();
    }

    private void enableForegroundTracking(Application application) {
        if (this.usingForegroundTracking) {
            return;
        }
        if (Utils.getWrapperName() == null || !Utils.getWrapperName().equalsIgnoreCase("mParticle")) {
            new SingularLifecycleCallbacks(this).registerSelf(application);
        }
    }

    private long getSessionLengthInMs() {
        return System.currentTimeMillis() - this.sessionId;
    }

    private boolean inSession() {
        return this.sessionId > 0;
    }

    private boolean isWithinMinTimeBetweenSessions(long j10) {
        return j10 - this.lastSessionPauseTime < this.singular.getSingularConfig().sessionTimeoutSec * 1000;
    }

    private void load() {
        SharedPreferences sharedPreferences = this.singular.getContext().getSharedPreferences(Constants.PREF_SESSION, 0);
        this.sessionId = sharedPreferences.getLong("id", -1L);
        long j10 = sharedPreferences.getLong("lastSessionPauseTime", -1L);
        this.lastSessionPauseTime = j10;
        if (j10 < 0) {
            this.lastSessionPauseTime = sharedPreferences.getLong("lastEvent", -1L);
        }
        this.sequence = sharedPreferences.getLong("seq", 0L);
        logger.debug("load() <= %s", toString());
    }

    private void persist() {
        try {
            SharedPreferences.Editor editorEdit = this.singular.getContext().getSharedPreferences(Constants.PREF_SESSION, 0).edit();
            editorEdit.putLong("id", this.sessionId);
            editorEdit.putLong("lastSessionPauseTime", this.lastSessionPauseTime);
            editorEdit.putLong("seq", this.sequence);
            editorEdit.commit();
        } catch (Throwable th) {
            logger.error(Utils.formatException(th));
        }
    }

    private void resetSequence() {
        this.sequence = 0L;
    }

    private void sendSessionStartEvent() {
        if (inSession()) {
            this.singular.logSessionStart(this.sessionId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastSessionPauseTime(long j10) {
        this.lastSessionPauseTime = j10;
        persist();
    }

    private void setSessionId(long j10) {
        this.sessionId = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startNewSessionIfNeeded(long j10) {
        SingularInstance singularInstance = this.singular;
        if (singularInstance != null && singularInstance.getSingularConfig().singularLink != null) {
            startNewSession(j10);
            return true;
        }
        if (DeviceIDManager.getInstance().isCurrentSdidNewComparedToPrevious(this.singular.getContext())) {
            logger.debug("starting new session because current sdid is fresh");
            startNewSession(j10);
            return true;
        }
        if (inSession() && isWithinMinTimeBetweenSessions(j10)) {
            return false;
        }
        startNewSession(j10);
        return true;
    }

    long getNextSequenceNumber() {
        long j10 = this.sequence + 1;
        this.sequence = j10;
        return j10;
    }

    long getSessionId() {
        return this.sessionId;
    }

    void onEnterForeground(final long j10) {
        if (Utils.isOpenedWithDeeplink()) {
            return;
        }
        logger.debug("onEnterForeground() At %d", Long.valueOf(j10));
        this.singular.runOnWorker(new Runnable() { // from class: com.singular.sdk.internal.SessionManager.2
            @Override // java.lang.Runnable
            public void run() {
                SessionManager.this.inForeground = true;
                SessionManager.this.startNewSessionIfNeeded(j10);
                SessionManager.this.registerNetworkChangeReceiver();
            }
        });
    }

    void onExitForeground(final long j10) {
        logger.debug("onExitForeground() At %d", Long.valueOf(j10));
        this.singular.runOnWorker(new Runnable() { // from class: com.singular.sdk.internal.SessionManager.1
            @Override // java.lang.Runnable
            public void run() {
                SessionManager.this.setLastSessionPauseTime(j10);
                SessionManager.this.inForeground = false;
                SessionManager.this.unregisterNetworkChangeReceiver();
                Utils.appMovedToBackground();
            }
        });
    }

    void registerNetworkChangeReceiver() {
        if (this.inForeground || !this.usingForegroundTracking) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.singular.getContext().registerReceiver(this.networkChangeReceiver, intentFilter);
            logger.debug("registerNetworkChangeReceiver()");
        }
    }

    public void startNewSession(long j10) {
        logger.debug("startNewSession() At %d", Long.valueOf(j10));
        setSessionId(j10);
        resetSequence();
        sendSessionStartEvent();
    }

    public String toString() {
        return "{id=" + this.sessionId + ", lastSessionPauseTime=" + this.lastSessionPauseTime + ", seq=" + this.sequence + '}';
    }

    void unregisterNetworkChangeReceiver() {
        if (this.networkChangeReceiver != null) {
            try {
                this.singular.getContext().unregisterReceiver(this.networkChangeReceiver);
                logger.debug("unregisterNetworkChangeReceiver()");
            } catch (Throwable unused) {
            }
        }
    }

    void useForegroundTracking() {
        this.usingForegroundTracking = true;
    }
}
