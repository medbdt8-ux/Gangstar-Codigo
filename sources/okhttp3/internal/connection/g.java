package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.k;
import okhttp3.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f80721i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.a f80722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f80723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final okhttp3.c f80724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f80725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f80726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f80728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f80729h;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final String getSocketHost(@NotNull InetSocketAddress inetSocketAddress) {
            Intrinsics.checkNotNullParameter(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                Intrinsics.checkNotNullExpressionValue(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            Intrinsics.checkNotNullExpressionValue(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f80730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f80731b;

        public b(@NotNull List<n> routes) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            this.f80730a = routes;
        }

        @NotNull
        public final List<n> getRoutes() {
            return this.f80730a;
        }

        public final boolean hasNext() {
            return this.f80731b < this.f80730a.size();
        }

        @NotNull
        public final n next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List list = this.f80730a;
            int i10 = this.f80731b;
            this.f80731b = i10 + 1;
            return (n) list.get(i10);
        }
    }

    public g(@NotNull okhttp3.a address, @NotNull f routeDatabase, @NotNull okhttp3.c call, @NotNull k eventListener) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f80722a = address;
        this.f80723b = routeDatabase;
        this.f80724c = call;
        this.f80725d = eventListener;
        this.f80726e = b0.emptyList();
        this.f80728g = b0.emptyList();
        this.f80729h = new ArrayList();
        d(address.url(), address.proxy());
    }

    private final boolean a() {
        return this.f80727f < this.f80726e.size();
    }

    private final Proxy b() throws SocketException, UnknownHostException {
        if (a()) {
            List list = this.f80726e;
            int i10 = this.f80727f;
            this.f80727f = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            c(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f80722a.url().host() + "; exhausted proxy configurations: " + this.f80726e);
    }

    private final void c(Proxy proxy) throws SocketException, UnknownHostException {
        String strHost;
        int iPort;
        ArrayList arrayList = new ArrayList();
        this.f80728g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strHost = this.f80722a.url().host();
            iPort = this.f80722a.url().port();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Proxy.address() is not an InetSocketAddress: ", proxyAddress.getClass()).toString());
            }
            a aVar = f80721i;
            Intrinsics.checkNotNullExpressionValue(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            strHost = aVar.getSocketHost(inetSocketAddress);
            iPort = inetSocketAddress.getPort();
        }
        if (1 > iPort || iPort >= 65536) {
            throw new SocketException("No route to " + strHost + ':' + iPort + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strHost, iPort));
            return;
        }
        this.f80725d.dnsStart(this.f80724c, strHost);
        List<InetAddress> listLookup = this.f80722a.dns().lookup(strHost);
        if (listLookup.isEmpty()) {
            throw new UnknownHostException(this.f80722a.dns() + " returned no addresses for " + strHost);
        }
        this.f80725d.dnsEnd(this.f80724c, strHost, listLookup);
        Iterator<InetAddress> it = listLookup.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), iPort));
        }
    }

    private final void d(HttpUrl httpUrl, Proxy proxy) {
        this.f80725d.proxySelectStart(this.f80724c, httpUrl);
        List<Proxy> listE = e(proxy, httpUrl, this);
        this.f80726e = listE;
        this.f80727f = 0;
        this.f80725d.proxySelectEnd(this.f80724c, httpUrl, listE);
    }

    private static final List e(Proxy proxy, HttpUrl httpUrl, g gVar) {
        if (proxy != null) {
            return b0.listOf(proxy);
        }
        URI uri = httpUrl.uri();
        if (uri.getHost() == null) {
            return Util.immutableListOf(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = gVar.f80722a.proxySelector().select(uri);
        List<Proxy> list = proxiesOrNull;
        if (list == null || list.isEmpty()) {
            return Util.immutableListOf(Proxy.NO_PROXY);
        }
        Intrinsics.checkNotNullExpressionValue(proxiesOrNull, "proxiesOrNull");
        return Util.toImmutableList(proxiesOrNull);
    }

    public final boolean hasNext() {
        return a() || !this.f80729h.isEmpty();
    }

    @NotNull
    public final b next() throws IOException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (a()) {
            Proxy proxyB = b();
            Iterator it = this.f80728g.iterator();
            while (it.hasNext()) {
                n nVar = new n(this.f80722a, proxyB, (InetSocketAddress) it.next());
                if (this.f80723b.shouldPostpone(nVar)) {
                    this.f80729h.add(nVar);
                } else {
                    arrayList.add(nVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            b0.addAll(arrayList, this.f80729h);
            this.f80729h.clear();
        }
        return new b(arrayList);
    }
}
