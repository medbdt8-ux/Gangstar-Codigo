package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3402ad extends AbstractC3682r3 {

    @NotNull
    public static final C3402ad P;

    /* JADX INFO: renamed from: com.ironsource.ad$a */
    public static final class a {
        public final void a() throws JSONException {
            new U9().b(ContextProvider.getInstance().getApplicationContext());
            C3402ad.P.a(new C3820z5(A5.INIT_DEFERRED_DATA, new C3398a9().a()));
        }
    }

    static {
        C3402ad c3402ad = new C3402ad();
        P = c3402ad;
        c3402ad.H = "outcome";
        c3402ad.G = 0;
        c3402ad.I = IronSourceConstants.PIXEL_EVENT_TYPE;
        c3402ad.e();
    }

    private C3402ad() {
    }

    @Override // com.ironsource.AbstractC3682r3
    protected void a(@Nullable ArrayList<C3820z5> arrayList) {
    }

    @Override // com.ironsource.AbstractC3682r3
    protected int c(@Nullable C3820z5 c3820z5) {
        return 1;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected void d() {
    }

    @Override // com.ironsource.AbstractC3682r3
    @NotNull
    protected String e(int i10) {
        return "";
    }

    @Override // com.ironsource.AbstractC3682r3
    protected void f(@Nullable C3820z5 c3820z5) {
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean g(@Nullable C3820z5 c3820z5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean h(@Nullable C3820z5 c3820z5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean j(@Nullable C3820z5 c3820z5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3682r3
    protected boolean d(@Nullable C3820z5 c3820z5) {
        return true;
    }
}
