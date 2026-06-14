package com.mbridge.msdk.config.component.common.network;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f40634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f40635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.model.a f40636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.monitor.b f40637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f40638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40639f = "HTTP";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.connect.socket.a f40640g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.connect.okhttp.a f40641h = null;

    class a implements com.mbridge.msdk.config.component.common.network.b {
        a() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.b
        public void a() {
            if (c.this.f40640g != null) {
                c.this.f40640g.a();
            }
        }
    }

    class b implements com.mbridge.msdk.config.component.common.network.b {
        b() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.b
        public void a() {
            if (c.this.f40641h != null) {
                c.this.f40641h.a();
            }
        }
    }

    public c(com.mbridge.msdk.config.component.nori.model.a aVar, com.mbridge.msdk.config.component.common.network.result.a aVar2) {
        this.f40636c = aVar;
        this.f40635b = aVar2;
        this.f40637d = aVar2.a();
    }

    private void c() {
        try {
            com.mbridge.msdk.config.component.common.network.connect.socket.a aVar = new com.mbridge.msdk.config.component.common.network.connect.socket.a(this.f40636c, this.f40635b, this.f40634a);
            this.f40640g = aVar;
            aVar.a(this.f40638e);
            this.f40637d.a(new a());
        } catch (Exception e10) {
            q0.b("NetworkRequestTask", e10.getMessage(), e10);
        }
    }

    public void a(String str, com.mbridge.msdk.config.component.common.network.a aVar) {
        this.f40638e = str;
        this.f40634a = aVar;
        this.f40639f = this.f40636c.i();
    }

    public void b() {
        com.mbridge.msdk.config.component.common.network.a aVar = this.f40634a;
        if (aVar != null) {
            aVar.a(this.f40635b);
        }
        if (this.f40639f.equals("TCP")) {
            c();
        } else {
            a();
        }
    }

    private void a() {
        try {
            com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar = new com.mbridge.msdk.config.component.common.network.connect.okhttp.a(this.f40636c, this.f40635b, this.f40634a);
            this.f40641h = aVar;
            aVar.a(this.f40638e);
            this.f40637d.a(new b());
        } catch (Exception e10) {
            q0.b("NetworkRequestTask", e10.getMessage(), e10);
        }
    }
}
