package com.tapjoy.internal;

import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements Observer, TJPlacementListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f53359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f53360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJPlacement f53361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f53362d;

    public k0(l0 l0Var) {
        f2 f2Var = new f2(WorkRequest.MIN_BACKOFF_MILLIS);
        this.f53362d = l0Var;
        this.f53359a = f2Var;
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.f53360b) {
                    return;
                }
                f2 f2Var = this.f53359a;
                f2Var.getClass();
                try {
                    if (SystemClock.elapsedRealtime() - f2Var.f53303b <= f2Var.f53302a) {
                        if (!TapjoyConnectCore.getInstance().isConnected()) {
                            o oVar = p.f53393a;
                            oVar.addObserver(this);
                            if (!TapjoyConnectCore.getInstance().isConnected()) {
                                return;
                            } else {
                                oVar.deleteObserver(this);
                            }
                        }
                        TJPlacement tJPlacement = this.f53361c;
                        if (tJPlacement == null) {
                            if (!this.f53362d.a()) {
                                a("Cannot request");
                                return;
                            }
                            TJPlacement tJPlacementA = this.f53362d.a(TapjoyConnectCore.getInstance().getContext(), this);
                            this.f53361c = tJPlacementA;
                            tJPlacementA.requestContent();
                            return;
                        }
                        if (tJPlacement.isContentReady()) {
                            this.f53362d.getClass();
                            if (TapjoyConnectCore.getInstance().isViewOpen()) {
                                o oVar2 = p.f53396d;
                                oVar2.addObserver(this);
                                if (TapjoyConnectCore.getInstance().isViewOpen()) {
                                    return;
                                } else {
                                    oVar2.deleteObserver(this);
                                }
                            }
                            this.f53361c.showContent();
                            a(null);
                            return;
                        }
                        return;
                    }
                } catch (NullPointerException unused) {
                }
                a("Timed out");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentDismiss(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentReady(TJPlacement tJPlacement) {
        a();
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentShow(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        a(tJError.message);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestSuccess(TJPlacement tJPlacement) {
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        a();
    }

    public final void a(String str) {
        synchronized (this) {
            try {
                String strB = this.f53362d.b();
                if (str == null) {
                    TapjoyLog.d("Placement " + strB + " is presented now");
                } else {
                    TapjoyLog.d("Cannot show placement " + strB + " now (" + str + ")");
                }
                this.f53360b = true;
                this.f53361c = null;
                p.f53393a.deleteObserver(this);
                p.f53396d.deleteObserver(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f53362d.a(this);
    }
}
