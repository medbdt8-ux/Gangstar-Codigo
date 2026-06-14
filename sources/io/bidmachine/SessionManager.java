package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.bidmachine.core.Logger;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.internal.version.VersionManager;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
public class SessionManager {

    @NonNull
    public static final String SESSION_ID_EMPTY = "";

    @NonNull
    private static final String TAG = "SessionManager";

    @Nullable
    private static volatile SessionManager instance;

    @Nullable
    private volatile Context applicationContext;
    private long pauseTime;
    private long resumeTime;
    private long sessionResetAfterSec;
    private long sessionStartTime;

    @NonNull
    private final VersionManager versionManager = new VersionManager();

    @NonNull
    private final SessionManagerKtWrapper sessionManagerKtWrapper = new SessionManagerKtWrapper(this);

    @NonNull
    private String sessionId = "";

    @NonNull
    private final CopyOnWriteArraySet<a> observers = new CopyOnWriteArraySet<>();

    enum Status {
        START,
        RESUME,
        PAUSE
    }

    interface a {
        void onSessionEvent(@NonNull Status status);
    }

    private SessionManager() {
        startNewSession();
    }

    @NonNull
    static SessionManager get() {
        SessionManager sessionManager = instance;
        if (sessionManager == null) {
            synchronized (SessionManager.class) {
                try {
                    sessionManager = instance;
                    if (sessionManager == null) {
                        sessionManager = new SessionManager();
                        instance = sessionManager;
                    }
                } finally {
                }
            }
        }
        return sessionManager;
    }

    private long getLastSessionDurationMs() {
        Context context = this.applicationContext;
        if (context != null) {
            return k2.r(context);
        }
        Logger.w(TAG, "Context not attached");
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewSessionStarted$0(Context context) {
        this.versionManager.onSessionStarted(context, this.sessionManagerKtWrapper);
        k2.z(context);
        k2.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSessionPaused$1(Context context) {
        this.versionManager.onSessionPaused(context, this.sessionManagerKtWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveCurrentSessionDuration$2(Context context) {
        k2.P(context, getSessionDurationMs());
    }

    private void notifyObservers(@NonNull Status status) {
        Iterator<a> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().onSessionEvent(status);
        }
    }

    private void onContextAttached() {
        onNewSessionStarted();
    }

    private void onNewSessionStarted() {
        Utils.ifNotNull(this.applicationContext, new Executable() { // from class: io.bidmachine.a5
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                this.f55475a.lambda$onNewSessionStarted$0((Context) obj);
            }
        });
    }

    private void onSessionPaused() {
        Utils.ifNotNull(this.applicationContext, new Executable() { // from class: io.bidmachine.c5
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                this.f56411a.lambda$onSessionPaused$1((Context) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveCurrentSessionDuration(@NonNull final Context context) {
        Utils.onBackgroundThread(new Runnable() { // from class: io.bidmachine.d5
            @Override // java.lang.Runnable
            public final void run() {
                this.f56452a.lambda$saveCurrentSessionDuration$2(context);
            }
        });
    }

    void addObserver(@NonNull a aVar) {
        this.observers.add(aVar);
    }

    synchronized void attachContext(@NonNull Context context) {
        boolean z10 = this.applicationContext == null;
        this.applicationContext = context.getApplicationContext();
        if (z10) {
            onContextAttached();
        }
    }

    int getLastSessionDurationSec() {
        return (int) (getLastSessionDurationMs() / 1000);
    }

    @WorkerThread
    int getSessionCount() {
        Context context = this.applicationContext;
        if (context != null) {
            return k2.t(context);
        }
        Logger.w(TAG, "Context not attached");
        return 0;
    }

    long getSessionDurationMs() {
        if (this.resumeTime == 0) {
            return 0L;
        }
        return TimeManager.currentTimeMillis() - this.sessionStartTime;
    }

    int getSessionDurationSec() {
        return (int) (getSessionDurationMs() / 1000);
    }

    @NonNull
    String getSessionId() {
        return this.sessionId;
    }

    long getSessionStartTime() {
        return this.sessionStartTime;
    }

    void pause() {
        if (this.resumeTime == 0) {
            return;
        }
        this.pauseTime = TimeManager.currentTimeMillis();
        onSessionPaused();
        notifyObservers(Status.PAUSE);
        Utils.ifNotNull(this.applicationContext, new Executable() { // from class: io.bidmachine.b5
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                this.f56387a.saveCurrentSessionDuration((Context) obj);
            }
        });
        Logger.d(TAG, "Session paused: " + getSessionDurationSec() + " sec.");
    }

    void removeObserver(@NonNull a aVar) {
        this.observers.remove(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void resume() {
        /*
            r8 = this;
            long r0 = io.bidmachine.core.TimeManager.currentTimeMillis()
            long r2 = r8.sessionResetAfterSec
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L1f
            long r6 = r8.pauseTime
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1f
            long r4 = r0 - r6
            r6 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r6
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 < 0) goto L1f
            r8.startNewSession()
            goto L2b
        L1f:
            io.bidmachine.SessionManager$Status r2 = io.bidmachine.SessionManager.Status.RESUME
            r8.notifyObservers(r2)
            java.lang.String r2 = "SessionManager"
            java.lang.String r3 = "Session resumed"
            io.bidmachine.core.Logger.d(r2, r3)
        L2b:
            r8.resumeTime = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.SessionManager.resume():void");
    }

    void setSessionResetAfter(long j10) {
        this.sessionResetAfterSec = j10;
    }

    @VisibleForTesting
    void startNewSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.sessionStartTime = TimeManager.currentTimeMillis();
        this.pauseTime = 0L;
        this.resumeTime = 0L;
        onNewSessionStarted();
        notifyObservers(Status.START);
        Logger.d(TAG, "New session started");
    }
}
