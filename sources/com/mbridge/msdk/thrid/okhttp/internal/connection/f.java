package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.facebook.internal.security.CertificateUtil;
import com.mbridge.msdk.thrid.okhttp.c0;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.a f45122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f45123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.d f45124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f45125d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45127f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Proxy> f45126e = Collections.emptyList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<InetSocketAddress> f45128g = Collections.emptyList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c0> f45129h = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c0> f45130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f45131b = 0;

        a(List<c0> list) {
            this.f45130a = list;
        }

        public List<c0> a() {
            return new ArrayList(this.f45130a);
        }

        public boolean b() {
            return this.f45131b < this.f45130a.size();
        }

        public c0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<c0> list = this.f45130a;
            int i10 = this.f45131b;
            this.f45131b = i10 + 1;
            return list.get(i10);
        }
    }

    public f(com.mbridge.msdk.thrid.okhttp.a aVar, d dVar, com.mbridge.msdk.thrid.okhttp.d dVar2, o oVar) {
        this.f45122a = aVar;
        this.f45123b = dVar;
        this.f45124c = dVar2;
        this.f45125d = oVar;
        a(aVar.k(), aVar.f());
    }

    private boolean b() {
        return this.f45127f < this.f45126e.size();
    }

    private Proxy d() throws IOException {
        if (b()) {
            List<Proxy> list = this.f45126e;
            int i10 = this.f45127f;
            this.f45127f = i10 + 1;
            Proxy proxy = list.get(i10);
            a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f45122a.k().g() + "; exhausted proxy configurations: " + this.f45126e);
    }

    public boolean a() {
        return b() || !this.f45129h.isEmpty();
    }

    public a c() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            int size = this.f45128g.size();
            for (int i10 = 0; i10 < size; i10++) {
                c0 c0Var = new c0(this.f45122a, proxyD, this.f45128g.get(i10));
                if (this.f45123b.c(c0Var)) {
                    this.f45129h.add(c0Var);
                } else {
                    arrayList.add(c0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f45129h);
            this.f45129h.clear();
        }
        return new a(arrayList);
    }

    public void a(c0 c0Var, IOException iOException) {
        if (c0Var.b().type() != Proxy.Type.DIRECT && this.f45122a.h() != null) {
            this.f45122a.h().connectFailed(this.f45122a.k().n(), c0Var.b().address(), iOException);
        }
        this.f45123b.b(c0Var);
    }

    private void a(s sVar, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            this.f45126e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.f45122a.h().select(sVar.n());
            if (listSelect != null && !listSelect.isEmpty()) {
                listA = com.mbridge.msdk.thrid.okhttp.internal.c.a(listSelect);
            } else {
                listA = com.mbridge.msdk.thrid.okhttp.internal.c.a(Proxy.NO_PROXY);
            }
            this.f45126e = listA;
        }
        this.f45127f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String strG;
        int iJ;
        this.f45128g = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress socketAddressAddress = proxy.address();
            if (socketAddressAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strG = a(inetSocketAddress);
                iJ = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
        } else {
            strG = this.f45122a.k().g();
            iJ = this.f45122a.k().j();
        }
        if (iJ >= 1 && iJ <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.f45128g.add(InetSocketAddress.createUnresolved(strG, iJ));
                return;
            }
            this.f45125d.dnsStart(this.f45124c, strG);
            List<InetAddress> listA = this.f45122a.c().a(strG);
            if (!listA.isEmpty()) {
                this.f45125d.dnsEnd(this.f45124c, strG, listA);
                int size = listA.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f45128g.add(new InetSocketAddress(listA.get(i10), iJ));
                }
                return;
            }
            throw new UnknownHostException(this.f45122a.c() + " returned no addresses for " + strG);
        }
        throw new SocketException("No route to " + strG + CertificateUtil.DELIMITER + iJ + "; port is out of range");
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
