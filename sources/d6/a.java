package d6;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z5.a f54300a;

    public a(z5.a aVar) {
        this.f54300a = aVar;
    }

    public AdRequest buildAdRequest() {
        return getAdRequest().build();
    }

    public AdRequest buildAdRequestWithAdString(String str) {
        return str.isEmpty() ? buildAdRequest() : getAdRequest().setAdString(str).build();
    }

    public AdRequest.Builder getAdRequest() {
        return new AdRequest.Builder().setRequestAgent(this.f54300a.getVersionName()).addNetworkExtrasBundle(AdMobAdapter.class, this.f54300a.getExtras());
    }
}
