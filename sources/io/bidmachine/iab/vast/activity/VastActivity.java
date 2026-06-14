package io.bidmachine.iab.vast.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.d;
import f7.f;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.iab.vast.VastLog;
import io.bidmachine.iab.vast.VastPlaybackListener;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.VastRequestManager;
import io.bidmachine.util.UiUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class VastActivity extends io.bidmachine.rendering.internal.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final Map f56863i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Map f56864j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static WeakReference f56865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static WeakReference f56866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static WeakReference f56867m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VastRequest f56869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private VastView f56870c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f7.a f56871e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f56874h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f56868a = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56872f = false;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private VastRequest f56875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f7.a f56876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private VastView f56877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private VastPlaybackListener f56878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private VastAdMeasurer f56879e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private MraidAdMeasurer f56880f;

        Intent a(Context context) {
            Intent intent = new Intent(context, (Class<?>) VastActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        }

        @Nullable
        public IabError display(Context context) {
            VastRequest vastRequest = this.f56875a;
            if (vastRequest == null) {
                VastLog.e("VastActivity", "VastRequest is null", new Object[0]);
                return IabError.internal("VastRequest is null");
            }
            try {
                VastRequestManager.store(vastRequest);
                Intent intentA = a(context);
                intentA.putExtra("vast_request_id", this.f56875a.getId());
                f7.a aVar = this.f56876b;
                if (aVar != null) {
                    VastActivity.s(this.f56875a, aVar);
                }
                VastView vastView = this.f56877c;
                if (vastView != null) {
                    VastActivity.t(this.f56875a, vastView);
                }
                if (this.f56878d != null) {
                    WeakReference unused = VastActivity.f56865k = new WeakReference(this.f56878d);
                } else {
                    WeakReference unused2 = VastActivity.f56865k = null;
                }
                if (this.f56879e != null) {
                    WeakReference unused3 = VastActivity.f56866l = new WeakReference(this.f56879e);
                } else {
                    WeakReference unused4 = VastActivity.f56866l = null;
                }
                if (this.f56880f != null) {
                    WeakReference unused5 = VastActivity.f56867m = new WeakReference(this.f56880f);
                } else {
                    WeakReference unused6 = VastActivity.f56867m = null;
                }
                context.startActivity(intentA);
                return null;
            } catch (Throwable th) {
                VastLog.e("VastActivity", th);
                VastActivity.y(this.f56875a);
                VastActivity.z(this.f56875a);
                WeakReference unused7 = VastActivity.f56865k = null;
                WeakReference unused8 = VastActivity.f56866l = null;
                WeakReference unused9 = VastActivity.f56867m = null;
                return IabError.throwable("Exception during displaying VastActivity", th);
            }
        }

        public a setAdMeasurer(@Nullable VastAdMeasurer vastAdMeasurer) {
            this.f56879e = vastAdMeasurer;
            return this;
        }

        public a setListener(@Nullable f7.a aVar) {
            this.f56876b = aVar;
            return this;
        }

        public a setPlaybackListener(@Nullable VastPlaybackListener vastPlaybackListener) {
            this.f56878d = vastPlaybackListener;
            return this;
        }

        public a setPostBannerAdMeasurer(@Nullable MraidAdMeasurer mraidAdMeasurer) {
            this.f56880f = mraidAdMeasurer;
            return this;
        }

        public a setRequest(@NonNull VastRequest vastRequest) {
            this.f56875a = vastRequest;
            return this;
        }

        public a setVastView(@Nullable VastView vastView) {
            this.f56877c = vastView;
            return this;
        }
    }

    private class c implements f {
        private c() {
        }

        @Override // f7.f
        public void onClick(VastView vastView, VastRequest vastRequest, d dVar, String str) {
            if (VastActivity.this.f56871e != null) {
                VastActivity.this.f56871e.onVastClick(VastActivity.this, vastRequest, dVar, str);
            }
        }

        @Override // f7.f
        public void onComplete(VastView vastView, VastRequest vastRequest) {
            if (VastActivity.this.f56871e != null) {
                VastActivity.this.f56871e.onVastComplete(VastActivity.this, vastRequest);
            }
        }

        @Override // f7.f
        public void onFinish(VastView vastView, VastRequest vastRequest, boolean z10) {
            VastActivity.this.l(vastRequest, z10);
        }

        @Override // f7.f
        public void onOrientationRequested(VastView vastView, VastRequest vastRequest, int i10) {
            int forceOrientation = vastRequest.getForceOrientation();
            if (forceOrientation > -1) {
                i10 = forceOrientation;
            }
            VastActivity.this.g(i10);
        }

        @Override // f7.f
        public void onShowFailed(VastView vastView, VastRequest vastRequest, IabError iabError) {
            VastActivity.this.j(vastRequest, iabError);
        }

        @Override // f7.f
        public void onShown(VastView vastView, VastRequest vastRequest) {
            if (VastActivity.this.f56871e != null) {
                VastActivity.this.f56871e.onVastShown(VastActivity.this, vastRequest);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i10) {
        setRequestedOrientation(i10 == 1 ? 7 : i10 == 2 ? 6 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(VastRequest vastRequest, IabError iabError) {
        f7.a aVar = this.f56871e;
        if (aVar != null) {
            aVar.onVastShowFailed(vastRequest, iabError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(VastRequest vastRequest, boolean z10) {
        f7.a aVar = this.f56871e;
        if (aVar != null && !this.f56874h) {
            aVar.onVastDismiss(this, vastRequest, z10);
        }
        this.f56874h = true;
        try {
            getWindow().clearFlags(128);
        } catch (Exception e10) {
            VastLog.e("VastActivity", e10.getMessage(), new Object[0]);
        }
        if (vastRequest != null) {
            g(vastRequest.getRequestedOrientation());
        }
        UiUtils.finishActivityWithoutAnimation(this);
    }

    private void p(VastView vastView) {
        Utils.applyFullscreenActivityFlags(this);
        Utils.removeFromParent(vastView);
        setContentView(vastView);
        Utils.applyWindowInsets(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(VastRequest vastRequest, f7.a aVar) {
        f56863i.put(vastRequest.getId(), new WeakReference(aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(VastRequest vastRequest, VastView vastView) {
        f56864j.put(vastRequest.getId(), new WeakReference(vastView));
    }

    private Integer u(VastRequest vastRequest) {
        int forceOrientation = vastRequest.getForceOrientation();
        if (forceOrientation > -1) {
            return Integer.valueOf(forceOrientation);
        }
        int preferredVideoOrientation = vastRequest.getPreferredVideoOrientation();
        if (preferredVideoOrientation == 0 || preferredVideoOrientation == getResources().getConfiguration().orientation) {
            return null;
        }
        return Integer.valueOf(preferredVideoOrientation);
    }

    private static f7.a w(VastRequest vastRequest) {
        WeakReference weakReference = (WeakReference) f56863i.get(vastRequest.getId());
        if (weakReference != null && weakReference.get() != null) {
            return (f7.a) weakReference.get();
        }
        y(vastRequest);
        return null;
    }

    private static VastView x(VastRequest vastRequest) {
        WeakReference weakReference = (WeakReference) f56864j.get(vastRequest.getId());
        if (weakReference != null && weakReference.get() != null) {
            return (VastView) weakReference.get();
        }
        z(vastRequest);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(VastRequest vastRequest) {
        f56863i.remove(vastRequest.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z(VastRequest vastRequest) {
        f56864j.remove(vastRequest.getId());
    }

    @Override // io.bidmachine.rendering.internal.a
    protected void b() {
        VastView vastView = this.f56870c;
        if (vastView != null) {
            vastView.handleBackPress();
        }
    }

    @Override // io.bidmachine.rendering.internal.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Integer numU;
        super.onCreate(bundle);
        this.f56869b = VastRequestManager.get(getIntent().getStringExtra("vast_request_id"));
        if (bundle != null && bundle.getBoolean("isFinishedPerformed")) {
            finish();
            return;
        }
        VastRequest vastRequest = this.f56869b;
        if (vastRequest == null) {
            j(null, IabError.internal("VastRequest is null"));
            l(null, false);
            return;
        }
        if (bundle == null && (numU = u(vastRequest)) != null) {
            g(numU.intValue());
            try {
                if ((getPackageManager().getActivityInfo(getComponentName(), 65536).configChanges & 128) == 0) {
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.f56871e = w(this.f56869b);
        VastView vastViewX = x(this.f56869b);
        this.f56870c = vastViewX;
        if (vastViewX == null) {
            this.f56872f = true;
            this.f56870c = new VastView(this);
        }
        this.f56870c.setId(1);
        this.f56870c.setListener(this.f56868a);
        WeakReference weakReference = f56865k;
        if (weakReference != null) {
            this.f56870c.setPlaybackListener((VastPlaybackListener) weakReference.get());
        }
        WeakReference weakReference2 = f56866l;
        if (weakReference2 != null) {
            this.f56870c.setAdMeasurer((VastAdMeasurer) weakReference2.get());
        }
        WeakReference weakReference3 = f56867m;
        if (weakReference3 != null) {
            this.f56870c.setPostBannerAdMeasurer((MraidAdMeasurer) weakReference3.get());
        }
        if (bundle != null && bundle.getBoolean("isLoadPerformed")) {
            p(this.f56870c);
            return;
        }
        this.f56873g = true;
        if (this.f56870c.display(this.f56869b, Boolean.TRUE)) {
            p(this.f56870c);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        VastRequest vastRequest;
        VastView vastView;
        super.onDestroy();
        if (isChangingConfigurations() || (vastRequest = this.f56869b) == null) {
            return;
        }
        VastView vastView2 = this.f56870c;
        l(vastRequest, vastView2 != null && vastView2.isFinished());
        if (this.f56872f && (vastView = this.f56870c) != null) {
            vastView.destroy();
        }
        y(this.f56869b);
        z(this.f56869b);
        f56865k = null;
        f56866l = null;
        f56867m = null;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isLoadPerformed", this.f56873g);
        bundle.putBoolean("isFinishedPerformed", this.f56874h);
    }
}
