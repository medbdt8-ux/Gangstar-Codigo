package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f46136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f46137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f46138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f46139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f46141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f46142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<CampaignEx> f46143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f46144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f46145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f46146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f46147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f46148n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f46149o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f46150p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f46151q;

    public static class b implements InterfaceC0567c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f46152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f46153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f46154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f46155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f46156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f46157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f46158g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private View f46159h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<CampaignEx> f46160i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f46161j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f46162k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<String> f46163l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f46164m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f46165n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f46166o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f46167p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f46168q;

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public c build() {
            return new c(this);
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c fileDirs(List<String> list) {
            this.f46163l = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c orientation(int i10) {
            this.f46157f = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(Context context) {
            this.f46152a = context.getApplicationContext();
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c b(int i10) {
            this.f46154c = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c c(String str) {
            this.f46153b = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c d(int i10) {
            this.f46164m = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c e(int i10) {
            this.f46167p = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c f(int i10) {
            this.f46166o = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(float f10) {
            this.f46156e = f10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c b(float f10) {
            this.f46155d = f10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c c(int i10) {
            this.f46158g = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(View view) {
            this.f46159h = view;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c b(String str) {
            this.f46168q = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(List<CampaignEx> list) {
            this.f46160i = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(int i10) {
            this.f46161j = i10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(boolean z10) {
            this.f46162k = z10;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.InterfaceC0567c
        public InterfaceC0567c a(String str) {
            this.f46165n = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.c$c, reason: collision with other inner class name */
    public interface InterfaceC0567c {
        InterfaceC0567c a(float f10);

        InterfaceC0567c a(int i10);

        InterfaceC0567c a(Context context);

        InterfaceC0567c a(View view);

        InterfaceC0567c a(String str);

        InterfaceC0567c a(List<CampaignEx> list);

        InterfaceC0567c a(boolean z10);

        InterfaceC0567c b(float f10);

        InterfaceC0567c b(int i10);

        InterfaceC0567c b(String str);

        c build();

        InterfaceC0567c c(int i10);

        InterfaceC0567c c(String str);

        InterfaceC0567c d(int i10);

        InterfaceC0567c e(int i10);

        InterfaceC0567c f(int i10);

        InterfaceC0567c fileDirs(List<String> list);

        InterfaceC0567c orientation(int i10);
    }

    public static b a() {
        return new b();
    }

    public List<CampaignEx> b() {
        return this.f46143i;
    }

    public Context c() {
        return this.f46135a;
    }

    public List<String> d() {
        return this.f46146l;
    }

    public int e() {
        return this.f46149o;
    }

    public String f() {
        return this.f46136b;
    }

    public int g() {
        return this.f46137c;
    }

    public int h() {
        return this.f46140f;
    }

    public View i() {
        return this.f46142h;
    }

    public int j() {
        return this.f46141g;
    }

    public float k() {
        return this.f46138d;
    }

    public int l() {
        return this.f46144j;
    }

    public float m() {
        return this.f46139e;
    }

    public String n() {
        return this.f46151q;
    }

    public int o() {
        return this.f46150p;
    }

    public boolean p() {
        return this.f46145k;
    }

    private c(b bVar) {
        this.f46139e = bVar.f46156e;
        this.f46138d = bVar.f46155d;
        this.f46140f = bVar.f46157f;
        this.f46141g = bVar.f46158g;
        this.f46135a = bVar.f46152a;
        this.f46136b = bVar.f46153b;
        this.f46137c = bVar.f46154c;
        this.f46142h = bVar.f46159h;
        this.f46143i = bVar.f46160i;
        this.f46144j = bVar.f46161j;
        this.f46145k = bVar.f46162k;
        this.f46146l = bVar.f46163l;
        this.f46147m = bVar.f46164m;
        this.f46148n = bVar.f46165n;
        this.f46149o = bVar.f46166o;
        this.f46150p = bVar.f46167p;
        this.f46151q = bVar.f46168q;
    }
}
