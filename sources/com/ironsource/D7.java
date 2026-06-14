package com.ironsource;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public interface D7 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<C3820z5> f34597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f34598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f34599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Exception f34600d;

        public a(ArrayList<C3820z5> arrayList) {
            this.f34598b = false;
            this.f34599c = -1;
            this.f34597a = arrayList;
        }

        public a a(Exception exc) {
            return new a(this.f34597a, this.f34599c, this.f34598b, exc);
        }

        public ArrayList<C3820z5> b() {
            return this.f34597a;
        }

        public boolean c() {
            return this.f34598b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.f34598b + ", responseCode=" + this.f34599c + ", exception=" + this.f34600d + '}';
        }

        public a a(boolean z10) {
            return new a(this.f34597a, this.f34599c, z10, this.f34600d);
        }

        public a a(int i10) {
            return new a(this.f34597a, i10, this.f34598b, this.f34600d);
        }

        public String a() {
            if (this.f34598b) {
                return "";
            }
            return "rc=" + this.f34599c + ", ex=" + this.f34600d;
        }

        a(ArrayList<C3820z5> arrayList, int i10, boolean z10, Exception exc) {
            this.f34597a = arrayList;
            this.f34598b = z10;
            this.f34600d = exc;
            this.f34599c = i10;
        }
    }

    void a(a aVar);
}
