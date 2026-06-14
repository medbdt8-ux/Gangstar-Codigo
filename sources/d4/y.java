package d4;

import com.helpshift.HelpshiftAuthenticationFailureReason;
import com.helpshift.log.HSLogger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y3.z f54294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e4.e f54295b;

    public y(e4.e eVar) {
        this.f54295b = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        if (this.f54294a == null) {
            return;
        }
        HelpshiftAuthenticationFailureReason helpshiftAuthenticationFailureReason = HelpshiftAuthenticationFailureReason.UNKNOWN;
        if ("missing user auth token".equals(str)) {
            helpshiftAuthenticationFailureReason = HelpshiftAuthenticationFailureReason.REASON_AUTH_TOKEN_NOT_PROVIDED;
        } else if ("invalid user auth token".equals(str)) {
            helpshiftAuthenticationFailureReason = HelpshiftAuthenticationFailureReason.REASON_INVALID_AUTH_TOKEN;
        }
        this.f54294a.onUserAuthenticationFailure(helpshiftAuthenticationFailureReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Map map, String str) {
        if (this.f54294a == null) {
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        this.f54294a.onEventOccurred(str, map2);
    }

    public void sendAuthFailureEvent(final String str) {
        HSLogger.d("HSEvntPrxy", "Authentication failure, reason: " + str);
        this.f54295b.runOnUIThread(new Runnable() { // from class: d4.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f54292a.c(str);
            }
        });
    }

    public void sendEvent(final String str, final Map<String, Object> map) {
        HSLogger.d("HSEvntPrxy", "Event occurred: " + str);
        this.f54295b.runOnUIThread(new Runnable() { // from class: d4.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f54289a.d(map, str);
            }
        });
    }

    public void setHelpshiftEventsListener(y3.z zVar) {
        this.f54294a = zVar;
    }
}
