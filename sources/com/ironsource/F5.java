package com.ironsource;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class F5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f34876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f34878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private G7 f34879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<Pair<String, String>> f34881f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f34882a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private G7 f34885d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f34883b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f34884c = "POST";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34886e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<Pair<String, String>> f34887f = new ArrayList<>();

        public a(String str) {
            this.f34882a = "";
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f34882a = str;
        }

        public a a(G7 g72) {
            this.f34885d = g72;
            return this;
        }

        public a b(boolean z10) {
            this.f34883b = z10;
            return this;
        }

        public a c() {
            this.f34884c = "POST";
            return this;
        }

        public a a(Pair<String, String> pair) {
            this.f34887f.add(pair);
            return this;
        }

        public a b() {
            this.f34884c = "GET";
            return this;
        }

        public a a(List<Pair<String, String>> list) {
            this.f34887f.addAll(list);
            return this;
        }

        public a a(boolean z10) {
            this.f34886e = z10;
            return this;
        }

        public F5 a() {
            return new F5(this);
        }
    }

    F5(a aVar) {
        this.f34880e = false;
        this.f34876a = aVar.f34882a;
        this.f34877b = aVar.f34883b;
        this.f34878c = aVar.f34884c;
        this.f34879d = aVar.f34885d;
        this.f34880e = aVar.f34886e;
        if (aVar.f34887f != null) {
            this.f34881f = new ArrayList<>(aVar.f34887f);
        }
    }

    public boolean a() {
        return this.f34877b;
    }

    public String b() {
        return this.f34876a;
    }

    public G7 c() {
        return this.f34879d;
    }

    public ArrayList<Pair<String, String>> d() {
        return new ArrayList<>(this.f34881f);
    }

    public String e() {
        return this.f34878c;
    }

    public boolean f() {
        return this.f34880e;
    }
}
