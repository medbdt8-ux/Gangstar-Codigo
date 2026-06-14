package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.p0;
import com.applovin.impl.r2;

/* JADX INFO: loaded from: classes3.dex */
public class r4 extends r2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p0.a f8877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f8878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f8879p;

    public r4(p0.a aVar, boolean z10, Context context) {
        super(r2.c.RIGHT_DETAIL);
        this.f8877n = aVar;
        this.f8878o = context;
        this.f8805c = new SpannedString(aVar.a());
        this.f8879p = z10;
    }

    @Override // com.applovin.impl.r2
    public SpannedString f() {
        return new SpannedString(this.f8877n.a(this.f8878o));
    }

    @Override // com.applovin.impl.r2
    public boolean o() {
        return false;
    }

    @Override // com.applovin.impl.r2
    public boolean p() {
        Boolean boolB = this.f8877n.b(this.f8878o);
        if (boolB != null) {
            return boolB.equals(Boolean.valueOf(this.f8879p));
        }
        return false;
    }
}
