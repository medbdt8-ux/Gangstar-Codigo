package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected c f8803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f8804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected SpannedString f8805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SpannedString f8806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f8807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f8808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f8809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f8810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f8811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f8812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f8813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f8814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f8815m;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f8816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SpannedString f8818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        SpannedString f8819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f8820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f8821f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8822g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f8823h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f8824i = ViewCompat.MEASURED_STATE_MASK;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f8825j = ViewCompat.MEASURED_STATE_MASK;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f8826k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f8827l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f8828m;

        public b(c cVar) {
            this.f8816a = cVar;
        }

        public b a(boolean z10) {
            this.f8817b = z10;
            return this;
        }

        public b b(SpannedString spannedString) {
            this.f8818c = spannedString;
            return this;
        }

        public b c(String str) {
            return a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b d(String str) {
            return b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        public b a(SpannedString spannedString) {
            this.f8819d = spannedString;
            return this;
        }

        public b b(String str) {
            this.f8820e = str;
            return this;
        }

        public b a(String str) {
            this.f8821f = str;
            return this;
        }

        public b b(int i10) {
            this.f8827l = i10;
            return this;
        }

        public b c(int i10) {
            this.f8825j = i10;
            return this;
        }

        public b d(int i10) {
            this.f8824i = i10;
            return this;
        }

        public b a(int i10) {
            this.f8823h = i10;
            return this;
        }

        public b b(boolean z10) {
            this.f8828m = z10;
            return this;
        }

        public b a(Context context) {
            this.f8823h = R.drawable.applovin_ic_disclosure_arrow;
            this.f8827l = m0.a(R.color.applovin_sdk_disclosureButtonColor, context);
            return this;
        }

        public r2 a() {
            return new r2(this);
        }
    }

    public enum c {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8836a;

        c(int i10) {
            this.f8836a = i10;
        }

        public int b() {
            return this == SECTION ? R.layout.mediation_debugger_list_section : this == SECTION_CENTERED ? R.layout.mediation_debugger_list_section_centered : this == SIMPLE ? android.R.layout.simple_list_item_1 : this == DETAIL ? R.layout.applovin_debugger_list_item_detail : R.layout.mediation_debugger_list_item_right_detail;
        }

        public int c() {
            return this.f8836a;
        }
    }

    public static b a() {
        return a(c.RIGHT_DETAIL);
    }

    public static int n() {
        return c.COUNT.c();
    }

    public String b() {
        return this.f8808f;
    }

    public String c() {
        return this.f8807e;
    }

    public int d() {
        return this.f8810h;
    }

    public int e() {
        return this.f8814l;
    }

    public SpannedString f() {
        return this.f8806d;
    }

    public int g() {
        return this.f8812j;
    }

    public int h() {
        return this.f8809g;
    }

    public int i() {
        return this.f8813k;
    }

    public int j() {
        return this.f8803a.b();
    }

    public SpannedString k() {
        return this.f8805c;
    }

    public int l() {
        return this.f8811i;
    }

    public int m() {
        return this.f8803a.c();
    }

    public boolean o() {
        return this.f8804b;
    }

    public boolean p() {
        return this.f8815m;
    }

    protected r2(c cVar) {
        this.f8809g = 0;
        this.f8810h = 0;
        this.f8811i = ViewCompat.MEASURED_STATE_MASK;
        this.f8812j = ViewCompat.MEASURED_STATE_MASK;
        this.f8813k = 0;
        this.f8814l = 0;
        this.f8803a = cVar;
    }

    public static b a(c cVar) {
        return new b(cVar);
    }

    private r2(b bVar) {
        this.f8809g = 0;
        this.f8810h = 0;
        this.f8811i = ViewCompat.MEASURED_STATE_MASK;
        this.f8812j = ViewCompat.MEASURED_STATE_MASK;
        this.f8813k = 0;
        this.f8814l = 0;
        this.f8803a = bVar.f8816a;
        this.f8804b = bVar.f8817b;
        this.f8805c = bVar.f8818c;
        this.f8806d = bVar.f8819d;
        this.f8807e = bVar.f8820e;
        this.f8808f = bVar.f8821f;
        this.f8809g = bVar.f8822g;
        this.f8810h = bVar.f8823h;
        this.f8811i = bVar.f8824i;
        this.f8812j = bVar.f8825j;
        this.f8813k = bVar.f8826k;
        this.f8814l = bVar.f8827l;
        this.f8815m = bVar.f8828m;
    }
}
