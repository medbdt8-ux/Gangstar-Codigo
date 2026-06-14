package s1;

import android.app.Application;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.a0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.fyber.inneractive.sdk.util.r;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements IAConfigManager.OnConfigurationReadyAndValidListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1.f f82388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f82389b;

    public g(h hVar, r1.f fVar, r1.a aVar) {
        this.f82389b = hVar;
        this.f82388a = fVar;
    }

    @Override // com.fyber.inneractive.sdk.config.IAConfigManager.OnConfigurationReadyAndValidListener
    public final void onConfigurationReadyAndValid(IAConfigManager iAConfigManager, boolean z10, Exception exc) {
        IAConfigManager.removeListener(this);
        if (IAConfigManager.e()) {
            this.f82389b.getClass();
            IAlog.a("maybeInitOmidSdk", new Object[0]);
            IAConfigManager iAConfigManager2 = IAConfigManager.O;
            com.fyber.inneractive.sdk.measurement.e eVar = iAConfigManager2.K;
            if (eVar == null || !eVar.f16028a) {
                Application application = o.f18820a;
                IAlog.c("initOmidSdk", new Object[0]);
                r.f18827a.execute(new a0(iAConfigManager2, application));
            }
            this.f82388a.load();
        }
    }
}
