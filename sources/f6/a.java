package f6;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;

/* JADX INFO: loaded from: classes8.dex */
public class a extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b6.a f54740c;

    public a(String str, b6.a aVar) {
        this.f54739b = str;
        this.f54740c = aVar;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f54740c.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f54740c.onSuccess(this.f54739b, queryInfo.getQuery(), queryInfo);
    }
}
