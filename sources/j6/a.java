package j6;

import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;

/* JADX INFO: loaded from: classes8.dex */
public class a extends QueryInfoGenerationCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f77330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b6.a f77331c;

    public a(String str, b6.a aVar) {
        this.f77330b = str;
        this.f77331c = aVar;
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onFailure(String str) {
        this.f77331c.onFailure(str);
    }

    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
    public void onSuccess(QueryInfo queryInfo) {
        this.f77331c.onSuccess(this.f77330b, queryInfo.getQuery(), queryInfo);
    }
}
