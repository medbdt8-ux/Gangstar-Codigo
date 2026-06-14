package c6;

import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.Utils;
import com.unity3d.scar.adapter.common.d;
import com.unity3d.scar.adapter.common.f;
import com.unity3d.scar.adapter.common.i;
import e6.e;
import e6.g;

/* JADX INFO: loaded from: classes8.dex */
public class a extends i implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d6.a f5066e;

    /* JADX INFO: renamed from: c6.a$a, reason: collision with other inner class name */
    class RunnableC0116a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f5067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a6.d f5068b;

        /* JADX INFO: renamed from: c6.a$a$a, reason: collision with other inner class name */
        class C0117a implements a6.c {
            C0117a() {
            }

            @Override // a6.c
            public void onAdLoaded() {
                ((i) a.this).f54035b.put(RunnableC0116a.this.f5068b.getPlacementId(), RunnableC0116a.this.f5067a);
            }
        }

        RunnableC0116a(e eVar, a6.d dVar) {
            this.f5067a = eVar;
            this.f5068b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5067a.loadAd(new C0117a());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f5071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a6.d f5072b;

        /* JADX INFO: renamed from: c6.a$b$a, reason: collision with other inner class name */
        class C0118a implements a6.c {
            C0118a() {
            }

            @Override // a6.c
            public void onAdLoaded() {
                ((i) a.this).f54035b.put(b.this.f5072b.getPlacementId(), b.this.f5071a);
            }
        }

        b(g gVar, a6.d dVar) {
            this.f5071a = gVar;
            this.f5072b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5071a.loadAd(new C0118a());
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e6.c f5075a;

        c(e6.c cVar) {
            this.f5075a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5075a.loadAd(null);
        }
    }

    public a(com.unity3d.scar.adapter.common.b bVar, String str) {
        super(bVar);
        d6.a aVar = new d6.a(new z5.a(str));
        this.f5066e = aVar;
        this.f54034a = new f6.b(aVar);
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadBannerAd(Context context, RelativeLayout relativeLayout, a6.d dVar, int i10, int i11, com.unity3d.scar.adapter.common.e eVar) {
        Utils.runOnUiThread(new c(new e6.c(context, relativeLayout, this.f5066e, dVar, i10, i11, this.f54037d, eVar)));
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadInterstitialAd(Context context, a6.d dVar, f fVar) {
        Utils.runOnUiThread(new RunnableC0116a(new e(context, this.f5066e, dVar, this.f54037d, fVar), dVar));
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadRewardedAd(Context context, a6.d dVar, com.unity3d.scar.adapter.common.g gVar) {
        Utils.runOnUiThread(new b(new g(context, this.f5066e, dVar, this.f54037d, gVar), dVar));
    }
}
