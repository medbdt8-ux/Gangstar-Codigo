package com.applovin.impl;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.impl.r2;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class p1 extends r2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final q1 f8601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f8602o;

    public p1(q1 q1Var, Context context) {
        super(r2.c.DETAIL);
        this.f8601n = q1Var;
        this.f8602o = context;
        this.f8805c = r();
        this.f8806d = q();
    }

    private SpannedString q() {
        return new SpannedString("Displayed " + n7.a(this.f8601n.b(), true));
    }

    private SpannedString r() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f8601n.d());
        spannableStringBuilder.append((CharSequence) " - ");
        spannableStringBuilder.append((CharSequence) this.f8601n.f());
        return new SpannedString(spannableStringBuilder);
    }

    @Override // com.applovin.impl.r2
    public int d() {
        return o() ? R.drawable.applovin_ic_disclosure_arrow : super.h();
    }

    @Override // com.applovin.impl.r2
    public int e() {
        return m0.a(R.color.applovin_sdk_disclosureButtonColor, this.f8602o);
    }

    @Override // com.applovin.impl.r2
    public boolean o() {
        return true;
    }
}
