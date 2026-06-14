package s5;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f82429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f82430b;

    public c(JSONObject jSONObject, long j10) {
        this.f82429a = jSONObject;
        this.f82430b = j10;
    }

    public JSONObject getProp() {
        return this.f82429a;
    }

    public long getTs() {
        return this.f82430b;
    }

    public void setProp(JSONObject jSONObject) {
        this.f82429a = jSONObject;
    }

    public void setTs(long j10) {
        this.f82430b = j10;
    }
}
