package k4;

import com.helpshift.core.HSContext;
import com.helpshift.proactive.ProactiveAnalyticsUtil;
import com.helpshift.user.s;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HSContext f77424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f77425b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f77426c = 0;

    public c(HSContext hSContext) {
        this.f77424a = hSContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() throws JSONException {
        this.f77424a.getConversationPoller().stopPoller();
        this.f77424a.getUserManager().stopIdentityDataSyncPoller("app_background");
        this.f77424a.getAnalyticsEventDM().addEventToStorage(System.currentTimeMillis(), "ab", ProactiveAnalyticsUtil.getBackgroundEventData(this.f77424a.getPersistentStorage(), this.f77426c));
        this.f77424a.setAppBackgroundStatus(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f77426c = System.currentTimeMillis();
        this.f77424a.setAppBackgroundStatus(false);
        this.f77424a.getAnalyticsEventDM().sendAppLaunchEvent(this.f77426c);
        this.f77424a.getAnalyticsEventDM().sendFailedEvents();
        this.f77424a.sendMigrationFailureLogs();
        s userManager = this.f77424a.getUserManager();
        com.helpshift.notification.a notificationManager = this.f77424a.getNotificationManager();
        if (!userManager.retryPushTokenSync() && !this.f77424a.isWebchatUIOpen()) {
            this.f77424a.getConversationPoller().startPoller();
        }
        userManager.scanRefreshTokenExpiry();
        userManager.collectAndStoreSDKCollectibleAttributes();
        userManager.triggerIdentityAttributeSync();
        userManager.startIdentityDataSyncPoller("app_foreground");
        userManager.syncSdkDataWithBackend();
        notificationManager.showProactiveInAppNotificationIfPresent(this.f77425b);
        this.f77425b = false;
    }

    public void onAppBackground() {
        this.f77424a.getHsThreadingService().runSerial(new Runnable() { // from class: k4.a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f77422a.c();
            }
        });
    }

    public void onAppForeground() {
        this.f77424a.getHsThreadingService().runSerial(new Runnable() { // from class: k4.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f77423a.d();
            }
        });
    }
}
