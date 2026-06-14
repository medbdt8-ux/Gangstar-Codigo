package io.bidmachine.iab.mraid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.util.UiUtils;

/* JADX INFO: loaded from: classes9.dex */
public class MraidActivity extends io.bidmachine.rendering.internal.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SparseArray f56526e = new SparseArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f56527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MraidInterstitial f56528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56529c = false;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56530a;

        static {
            int[] iArr = new int[MraidType.values().length];
            f56530a = iArr;
            try {
                iArr[MraidType.Static.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56530a[MraidType.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56530a[MraidType.Rewarded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static Intent e(Context context, MraidType mraidType, int i10) {
        Intent intentA = io.bidmachine.rendering.internal.b.a(context, MraidActivity.class);
        intentA.putExtra("InterstitialId", i10);
        intentA.putExtra("InterstitialType", mraidType);
        return intentA;
    }

    private static void f(MraidInterstitial mraidInterstitial) {
        f56526e.put(mraidInterstitial.f56533a, mraidInterstitial);
    }

    private static void g(Integer num) {
        if (num == null) {
            return;
        }
        f56526e.remove(num.intValue());
    }

    private void h() {
        g(this.f56527a);
    }

    public static void show(@Nullable Context context, @Nullable MraidInterstitial mraidInterstitial, @Nullable MraidType mraidType) {
        if (mraidInterstitial == null) {
            MraidLog.e("MraidActivity", "MraidInterstitial is null during showing MraidActivity", new Object[0]);
            return;
        }
        if (context == null) {
            MraidLog.e("MraidActivity", "Context is null during showing MraidActivity", new Object[0]);
            mraidInterstitial.k(IabError.noRequiredArguments("Context is null during showing MraidActivity"));
            return;
        }
        if (mraidType == null) {
            MraidLog.e("MraidActivity", "MraidType is null during showing MraidActivity", new Object[0]);
            mraidInterstitial.k(IabError.noRequiredArguments("MraidType is null during showing MraidActivity"));
            return;
        }
        try {
            f(mraidInterstitial);
            context.startActivity(e(context, mraidType, mraidInterstitial.f56533a));
        } catch (Throwable th) {
            MraidLog.e("Exception during showing MraidActivity", th);
            mraidInterstitial.k(IabError.throwable("Exception during showing MraidActivity", th));
            g(Integer.valueOf(mraidInterstitial.f56533a));
        }
    }

    @Override // io.bidmachine.rendering.internal.a
    protected void b() {
        if (this.f56529c) {
            MraidInterstitial mraidInterstitial = this.f56528b;
            if (mraidInterstitial != null) {
                mraidInterstitial.dispatchClose();
            } else {
                UiUtils.finishActivityWithoutAnimation(this);
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!getIntent().hasExtra("InterstitialId")) {
            MraidLog.e("MraidActivity", "Mraid display cache id not provided", new Object[0]);
            UiUtils.finishActivityWithoutAnimation(this);
            return;
        }
        int intExtra = getIntent().getIntExtra("InterstitialId", 0);
        this.f56527a = Integer.valueOf(intExtra);
        MraidInterstitial mraidInterstitial = (MraidInterstitial) f56526e.get(intExtra);
        this.f56528b = mraidInterstitial;
        if (mraidInterstitial == null) {
            MraidLog.e("MraidActivity", "Mraid interstitial not found in display cache, id=%s", this.f56527a);
            UiUtils.finishActivityWithoutAnimation(this);
            return;
        }
        MraidType mraidType = (MraidType) getIntent().getSerializableExtra("InterstitialType");
        if (mraidType == null) {
            MraidLog.e("MraidActivity", "MraidType is null", new Object[0]);
            UiUtils.finishActivityWithoutAnimation(this);
            this.f56528b.k(IabError.internal("MraidType is null"));
            return;
        }
        Utils.applyFullscreenActivityFlags(this);
        int i10 = a.f56530a[mraidType.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f56529c = true;
        } else if (i10 == 3) {
            this.f56529c = false;
        }
        try {
            this.f56528b.e(this, false);
        } catch (Exception e10) {
            MraidLog.e("Exception during showing MraidInterstial in MraidActivity", e10);
            UiUtils.finishActivityWithoutAnimation(this);
            this.f56528b.k(IabError.throwable("Exception during showing MraidInterstial in MraidActivity", e10));
            h();
        }
        Utils.applyWindowInsets(this);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f56528b == null || isChangingConfigurations()) {
            return;
        }
        this.f56528b.g();
        h();
    }
}
