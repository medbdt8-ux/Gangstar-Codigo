package p4;

import com.helpshift.log.HSLogger;
import com.helpshift.user.s;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f81542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f81543b;

    public a(f fVar, s sVar) {
        this.f81542a = fVar;
        this.f81543b = sVar;
    }

    public synchronized void startPoller() {
        boolean zShouldPoll = this.f81543b.shouldPoll();
        boolean zIsPushTokenSynced = this.f81543b.isPushTokenSynced();
        if (zShouldPoll && !zIsPushTokenSynced) {
            HSLogger.d("ConvPolr", "Starting poller.");
            this.f81542a.d();
            return;
        }
        HSLogger.d("ConvPolr", "Not starting poller, shouldPoll: " + zShouldPoll + ",  push synced: " + zIsPushTokenSynced);
    }

    public synchronized void stopPoller() {
        HSLogger.d("ConvPolr", "Stopping poller.");
        this.f81542a.e();
    }
}
