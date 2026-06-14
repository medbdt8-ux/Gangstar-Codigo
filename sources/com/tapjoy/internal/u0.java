package com.tapjoy.internal;

import com.tapjoy.TJDeviceNetwork;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53434f;

    public u0() {
        this.f53429a = null;
        this.f53430b = null;
        this.f53431c = null;
        this.f53432d = null;
        this.f53433e = null;
        this.f53434f = null;
        TJDeviceNetwork tJDeviceNetwork = TJDeviceNetwork.INSTANCE;
        this.f53429a = tJDeviceNetwork.getCarrierName();
        this.f53430b = tJDeviceNetwork.getCarrierNameSim();
        this.f53434f = tJDeviceNetwork.getDeviceCountrySIM();
        this.f53431c = tJDeviceNetwork.getCarrierCountryCode();
        this.f53432d = tJDeviceNetwork.getMobileCountryCode();
        this.f53433e = tJDeviceNetwork.getMobileNetworkCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.areEqual(this.f53429a, u0Var.f53429a) && Intrinsics.areEqual(this.f53430b, u0Var.f53430b) && Intrinsics.areEqual(this.f53431c, u0Var.f53431c) && Intrinsics.areEqual(this.f53432d, u0Var.f53432d) && Intrinsics.areEqual(this.f53433e, u0Var.f53433e) && Intrinsics.areEqual(this.f53434f, u0Var.f53434f);
    }

    public final int hashCode() {
        String str = this.f53429a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f53430b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53431c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f53432d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f53433e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f53434f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "TJCarrierModel(carrierName=" + this.f53429a + ", carrierNameSim=" + this.f53430b + ", carrierCountryCode=" + this.f53431c + ", mobileCountryCode=" + this.f53432d + ", mobileNetworkCode=" + this.f53433e + ", countrySim=" + this.f53434f + ")";
    }
}
