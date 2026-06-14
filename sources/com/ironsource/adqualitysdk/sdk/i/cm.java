package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cm {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private a f1354;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private du f1355;

    static abstract class a {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private Class f1356;

        a(Class cls) {
            this.f1356 = cls;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        final Class m6181() {
            return this.f1356;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        abstract boolean mo6182(hu huVar);
    }

    static class b extends a {
        b(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.cm.a
        /* JADX INFO: renamed from: ﾇ */
        final boolean mo6182(hu huVar) {
            return m6181().isInstance(huVar.mo6916());
        }
    }

    public static class c {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private cm f1357 = new cm();

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final c m6184(Class cls) {
            this.f1357.f1354 = new e(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final c m6185(Class cls) {
            this.f1357.f1354 = new d(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final c m6186(Class cls) {
            this.f1357.f1354 = new b(cls);
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final cm m6187() {
            return this.f1357;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final c m6183(du duVar) {
            this.f1357.f1355 = duVar;
            return this;
        }
    }

    static class d extends a {
        d(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.cm.a
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo6182(hu huVar) {
            return m6181().equals(huVar.mo6917().getType());
        }
    }

    static class e extends a {
        e(Class cls) {
            super(cls);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.cm.a
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo6182(hu huVar) {
            return m6181().isAssignableFrom(huVar.mo6917().getType());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6180(hu huVar, ds dsVar, cq cqVar, List<Object> list) {
        a aVar = this.f1354;
        if (aVar != null && !aVar.mo6182(huVar)) {
            return false;
        }
        if (this.f1355 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, huVar);
        return this.f1355.m6699(dsVar, cqVar, arrayList).m6631();
    }
}
