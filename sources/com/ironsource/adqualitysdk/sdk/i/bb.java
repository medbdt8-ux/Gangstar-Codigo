package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.i.az;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bb {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Map<String, az> f729 = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$1, reason: invalid class name */
    final class AnonymousClass1 extends it {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private /* synthetic */ az.e f730;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private /* synthetic */ String f731;

        AnonymousClass1(String str, az.e eVar) {
            this.f731 = str;
            this.f730 = eVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            az azVarM5364 = bb.m5364(bb.this, this.f731);
            if (azVarM5364 != null) {
                azVarM5364.m5282(this.f730);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.bb$5, reason: invalid class name */
    final class AnonymousClass5 extends it {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ az.d f739;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private /* synthetic */ String f740;

        AnonymousClass5(String str, az.d dVar) {
            this.f740 = str;
            this.f739 = dVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            az azVarM5364 = bb.m5364(bb.this, this.f740);
            if (azVarM5364 != null) {
                azVarM5364.m5284(this.f739);
            }
        }
    }

    public interface e extends r {
    }

    public bb() {
        new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ az m5364(bb bbVar, String str) {
        Map<String, az> map = bbVar.f729;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final String m5367(String str) {
        Map<String, az> map = this.f729;
        az azVar = map != null ? map.get(str) : null;
        if (azVar != null) {
            return azVar.m5281();
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m5368() {
        Iterator it = new ArrayList(this.f729.values()).iterator();
        while (it.hasNext()) {
            if (((az) it.next()).m5285()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final void m5369(String str) {
        this.f729.put(str, new az(str));
    }
}
