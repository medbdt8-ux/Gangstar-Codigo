package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import androidx.annotation.MainThread;
import com.ironsource.adqualitysdk.sdk.i.ja.AnonymousClass2;
import com.ironsource.adqualitysdk.sdk.i.ja.AnonymousClass4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class jf {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static jf f2755;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<View> f2759 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<jl> f2756 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<View> f2758 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private il f2757 = new il() { // from class: com.ironsource.adqualitysdk.sdk.i.jf.4
        @Override // com.ironsource.adqualitysdk.sdk.i.il
        /* JADX INFO: renamed from: ﾇ */
        public final void mo6427() {
            List<View> listM7333 = ju.m7333();
            jf.this.f2758.clear();
            jf.this.f2758.addAll(jf.this.f2759);
            for (int i10 = 0; i10 < listM7333.size(); i10++) {
                View view = listM7333.get(i10);
                jf.this.f2758.remove(view);
                if (!jf.this.f2759.contains(view)) {
                    jf.this.f2759.add(view);
                    jf.this.m7233(view);
                }
            }
            for (int i11 = 0; i11 < jf.this.f2758.size(); i11++) {
                View view2 = (View) jf.this.f2758.get(i11);
                jf.this.f2759.remove(view2);
                jf.this.m7236(view2);
            }
            jf.this.f2758.clear();
        }
    };

    private jf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public synchronized void m7233(View view) {
        Iterator<jl> it = this.f2756.iterator();
        while (it.hasNext()) {
            it.next().mo4877(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public synchronized void m7236(View view) {
        Iterator<jl> it = this.f2756.iterator();
        while (it.hasNext()) {
            it.next().mo4880(view);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized jf m7237() {
        try {
            if (f2755 == null) {
                f2755 = new jf();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2755;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7239(jl jlVar) {
        synchronized (this) {
            try {
                this.f2756.remove(jlVar);
                if (this.f2756.size() == 0) {
                    t.m7577(ja.m7172().new AnonymousClass4(this.f2757));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7240(final jl jlVar) {
        synchronized (this) {
            this.f2756.add(jlVar);
        }
        t.m7577(ja.m7172().new AnonymousClass2(this.f2757));
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jf.2
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                Iterator it = jf.this.f2759.iterator();
                while (it.hasNext()) {
                    jlVar.mo4877((View) it.next());
                }
            }
        });
    }
}
