package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f20257a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f20258b = null;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f20259a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20260b = "";

        a() {
        }

        public String getName() {
            return this.f20260b;
        }

        public boolean isWifiOnly() {
            return this.f20259a;
        }

        public void setName(String str) {
            this.f20260b = str;
        }

        public void setWifiOnly(boolean z10) {
            this.f20259a = z10;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f20261a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20262b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20263c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f20264d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20265e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f20266f = "";

        public String getManufacturer() {
            return this.f20265e;
        }

        public String getModel() {
            return this.f20266f;
        }

        public void setATC(boolean z10) {
            this.f20262b = z10;
        }

        public void setDXT(boolean z10) {
            this.f20264d = z10;
        }

        public void setETC(boolean z10) {
            this.f20263c = z10;
        }

        public void setManufacturer(String str) {
            this.f20265e = str;
        }

        public void setModel(String str) {
            this.f20266f = str;
        }

        public void setPVRT(boolean z10) {
            this.f20261a = z10;
        }

        public boolean useATC() {
            return this.f20262b;
        }

        public boolean useDXT() {
            return this.f20264d;
        }

        public boolean useETC() {
            return this.f20263c;
        }

        public boolean usePVRT() {
            return this.f20261a;
        }
    }

    public ArrayList<a> getCarrierList() {
        return this.f20258b;
    }

    public ArrayList<b> getDeviceList() {
        return this.f20257a;
    }

    public void setCarrierList(ArrayList<a> arrayList) {
        this.f20258b = arrayList;
    }

    public void setDeviceList(ArrayList<b> arrayList) {
        this.f20257a = arrayList;
    }
}
