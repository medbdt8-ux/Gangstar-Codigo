package b6;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f4910a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4911b = null;

    public void addToSignalsMap(String str, String str2) {
        this.f4910a.put(str, str2);
    }

    public String getErrorMessage() {
        return this.f4911b;
    }

    public Map<String, String> getSignalsMap() {
        return this.f4910a;
    }

    public void setErrorMessage(String str) {
        this.f4911b = str;
    }
}
