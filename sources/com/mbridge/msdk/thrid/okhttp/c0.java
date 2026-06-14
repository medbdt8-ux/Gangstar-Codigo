package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f44966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f44967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InetSocketAddress f44968c;

    public c0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f44966a = aVar;
        this.f44967b = proxy;
        this.f44968c = inetSocketAddress;
    }

    public a a() {
        return this.f44966a;
    }

    public Proxy b() {
        return this.f44967b;
    }

    public boolean c() {
        return this.f44966a.f44911i != null && this.f44967b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f44968c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (c0Var.f44966a.equals(this.f44966a) && c0Var.f44967b.equals(this.f44967b) && c0Var.f44968c.equals(this.f44968c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f44966a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f44967b.hashCode()) * 31) + this.f44968c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f44968c + "}";
    }
}
