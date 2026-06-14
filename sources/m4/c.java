package m4;

import com.helpshift.log.HSPreInstallLogger;
import com.helpshift.util.Utils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.d f79905a;

    public c(r4.d dVar) {
        this.f79905a = dVar;
    }

    public void d(String str, String str2) {
        HSPreInstallLogger.d(str, str2);
    }

    public void e(String str, String str2) {
        e(str, str2, null);
    }

    public void e(String str, String str2, Throwable th) {
        HSPreInstallLogger.e(str, str2, th);
        try {
            String stackTrace = HSPreInstallLogger.getStackTrace(th);
            String string = this.f79905a.getString("error_logs");
            JSONArray jSONArray = Utils.isEmpty(string) ? new JSONArray() : new JSONArray(string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("message", str2);
            jSONObject.put("error", stackTrace);
            jSONArray.put(jSONObject);
            this.f79905a.putString("error_logs", jSONArray.toString());
        } catch (Exception e10) {
            HSPreInstallLogger.e("Helpshift_mgrtLog", "Error setting error logs in prefs", e10);
        }
    }
}
