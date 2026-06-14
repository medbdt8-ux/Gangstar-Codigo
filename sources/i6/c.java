package i6;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

/* JADX INFO: loaded from: classes8.dex */
public class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RelativeLayout f55283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AdView f55286j;

    public c(Context context, RelativeLayout relativeLayout, h6.a aVar, a6.d dVar, int i10, int i11, com.unity3d.scar.adapter.common.b bVar, com.unity3d.scar.adapter.common.e eVar) {
        super(context, dVar, aVar, bVar);
        this.f55283g = relativeLayout;
        this.f55284h = i10;
        this.f55285i = i11;
        this.f55286j = new AdView(this.f55277b);
        this.f55280e = new d(eVar, this);
    }

    @Override // i6.a
    protected void a(AdRequest adRequest, a6.c cVar) {
        AdView adView;
        RelativeLayout relativeLayout = this.f55283g;
        if (relativeLayout == null || (adView = this.f55286j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f55286j.setAdSize(new AdSize(this.f55284h, this.f55285i));
        this.f55286j.setAdUnitId(this.f55278c.getAdUnitId());
        this.f55286j.setAdListener(((d) this.f55280e).getAdListener());
        this.f55286j.loadAd(adRequest);
    }

    public void removeAdView() {
        AdView adView;
        RelativeLayout relativeLayout = this.f55283g;
        if (relativeLayout == null || (adView = this.f55286j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }
}
