package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f42142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f42143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f42144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f42145d;

    protected void a(int i10) {
        this.f42142a = i10;
        this.f42143b = i10;
        this.f42144c = i10;
    }

    public void authDeviceIdStatus(int i10) {
        this.f42143b = i10;
    }

    public void authGenDataStatus(int i10) {
        this.f42142a = i10;
    }

    public void authOtherDataStatus(int i10) {
        this.f42145d = i10;
    }

    public void authSerialIdStatus(int i10) {
        this.f42144c = i10;
    }

    public int getAuthDeviceIdStatus() {
        return this.f42143b;
    }

    public int getAuthGenDataStatus() {
        return this.f42142a;
    }

    public int getAuthSerialIdStatus() {
        return this.f42144c;
    }

    public int getOtherDataStatus() {
        return this.f42145d;
    }

    public int getStatusByKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            switch (str) {
                case "authority_serial_id":
                    return this.f42144c;
                case "authority_device_id":
                    return this.f42143b;
                case "authority_general_data":
                    return this.f42142a;
                case "authority_other":
                    return this.f42145d;
            }
        }
        return 1;
    }
}
