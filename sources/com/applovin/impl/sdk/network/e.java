package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.u4;
import com.applovin.impl.x4;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e extends com.applovin.impl.sdk.network.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f9442s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9443t;

    public static class a extends a.C0149a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f9444r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f9445s;

        public a(k kVar) {
            super(kVar);
            this.f9391h = ((Integer) kVar.a(x4.H2)).intValue();
            this.f9392i = ((Integer) kVar.a(x4.G2)).intValue();
            this.f9393j = ((Integer) kVar.a(x4.S2)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(String str) {
            this.f9386c = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(int i10) {
            this.f9393j = i10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a b(String str) {
            this.f9385b = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(String str) {
            this.f9384a = str;
            return this;
        }

        public a h(boolean z10) {
            this.f9445s = z10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a b(boolean z10) {
            this.f9399p = z10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a b(Map map) {
            this.f9387d = map;
            return this;
        }

        public a e(String str) {
            this.f9444r = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a c(int i10) {
            this.f9392i = i10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a a(boolean z10) {
            this.f9397n = z10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a(Map map) {
            this.f9388e = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a(int i10) {
            this.f9391h = i10;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(JSONObject jSONObject) {
            this.f9389f = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            this.f9390g = obj;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(u4.a aVar) {
            this.f9400q = aVar;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.a.C0149a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a() {
            return new e(this);
        }
    }

    protected e(a aVar) {
        super(aVar);
        this.f9442s = aVar.f9444r;
        this.f9443t = aVar.f9445s;
    }

    public static a b(k kVar) {
        return new a(kVar);
    }

    public String s() {
        return this.f9442s;
    }

    public boolean t() {
        return this.f9442s != null;
    }

    public boolean u() {
        return this.f9443t;
    }
}
