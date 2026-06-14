package io.ktor.network.sockets;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f69760e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f69761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f69762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f69764d;

    public static final class a extends o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f69765f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Map<Object, Object> customOptions) {
            super(customOptions, null);
            Intrinsics.checkNotNullParameter(customOptions, "customOptions");
            this.f69765f = 511;
        }

        public final int getBacklogSize() {
            return this.f69765f;
        }

        public final void setBacklogSize(int i10) {
            this.f69765f = i10;
        }

        @Override // io.ktor.network.sockets.o
        @NotNull
        public a copy$ktor_network() {
            a aVar = new a(new HashMap(b()));
            aVar.a(this);
            return aVar;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final o create$ktor_network() {
            return new c(new HashMap());
        }

        private b() {
        }
    }

    private static final class c extends o {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Map<Object, Object> customOptions) {
            super(customOptions, null);
            Intrinsics.checkNotNullParameter(customOptions, "customOptions");
        }

        @Override // io.ktor.network.sockets.o
        @NotNull
        public c copy$ktor_network() {
            c cVar = new c(new HashMap(b()));
            cVar.a(this);
            return cVar;
        }
    }

    public static class d extends o {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f69766f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f69767g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull Map<Object, Object> customOptions) {
            super(customOptions, null);
            Intrinsics.checkNotNullParameter(customOptions, "customOptions");
            this.f69766f = -1;
            this.f69767g = -1;
        }

        @Override // io.ktor.network.sockets.o
        protected void a(o from) {
            Intrinsics.checkNotNullParameter(from, "from");
            super.a(from);
            if (from instanceof d) {
                d dVar = (d) from;
                this.f69766f = dVar.f69766f;
                this.f69767g = dVar.f69767g;
            }
        }

        public final int getReceiveBufferSize() {
            return this.f69767g;
        }

        public final int getSendBufferSize() {
            return this.f69766f;
        }

        public final void setReceiveBufferSize(int i10) {
            this.f69767g = i10;
        }

        public final void setSendBufferSize(int i10) {
            this.f69766f = i10;
        }

        @NotNull
        public final e tcpConnect$ktor_network() {
            e eVar = new e(new HashMap(b()));
            a(this);
            return eVar;
        }

        @NotNull
        public final f udp$ktor_network() {
            f fVar = new f(new HashMap(b()));
            a(this);
            return fVar;
        }

        @Override // io.ktor.network.sockets.o
        @NotNull
        public d copy$ktor_network() {
            d dVar = new d(new HashMap(b()));
            dVar.a(this);
            return dVar;
        }
    }

    public /* synthetic */ o(Map map, kotlin.jvm.internal.l lVar) {
        this(map);
    }

    protected void a(o from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.f69762b = from.f69762b;
        this.f69763c = from.f69763c;
        this.f69764d = from.f69764d;
    }

    protected final Map b() {
        return this.f69761a;
    }

    @NotNull
    public abstract o copy$ktor_network();

    public final boolean getReuseAddress() {
        return this.f69763c;
    }

    public final boolean getReusePort() {
        return this.f69764d;
    }

    /* JADX INFO: renamed from: getTypeOfService-zieKYfw, reason: not valid java name */
    public final byte m8131getTypeOfServicezieKYfw() {
        return this.f69762b;
    }

    @NotNull
    public final d peer$ktor_network() {
        d dVar = new d(new HashMap(this.f69761a));
        a(this);
        return dVar;
    }

    public final void setReuseAddress(boolean z10) {
        this.f69763c = z10;
    }

    public final void setReusePort(boolean z10) {
        this.f69764d = z10;
    }

    /* JADX INFO: renamed from: setTypeOfService-SNCuOGA, reason: not valid java name */
    public final void m8132setTypeOfServiceSNCuOGA(byte b10) {
        this.f69762b = b10;
    }

    @NotNull
    public final a tcpAccept$ktor_network() {
        a aVar = new a(new HashMap(this.f69761a));
        aVar.a(this);
        return aVar;
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f69768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f69769i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Boolean f69770j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f69771k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull Map<Object, Object> customOptions) {
            super(customOptions);
            Intrinsics.checkNotNullParameter(customOptions, "customOptions");
            this.f69768h = true;
            this.f69769i = -1;
            this.f69771k = Long.MAX_VALUE;
        }

        @Override // io.ktor.network.sockets.o.d, io.ktor.network.sockets.o
        protected void a(o from) {
            Intrinsics.checkNotNullParameter(from, "from");
            super.a(from);
            if (from instanceof e) {
                e eVar = (e) from;
                this.f69768h = eVar.f69768h;
                this.f69769i = eVar.f69769i;
                this.f69770j = eVar.f69770j;
            }
        }

        @Nullable
        public final Boolean getKeepAlive() {
            return this.f69770j;
        }

        public final int getLingerSeconds() {
            return this.f69769i;
        }

        public final boolean getNoDelay() {
            return this.f69768h;
        }

        public final long getSocketTimeout() {
            return this.f69771k;
        }

        public final void setKeepAlive(@Nullable Boolean bool) {
            this.f69770j = bool;
        }

        public final void setLingerSeconds(int i10) {
            this.f69769i = i10;
        }

        public final void setNoDelay(boolean z10) {
            this.f69768h = z10;
        }

        public final void setSocketTimeout(long j10) {
            this.f69771k = j10;
        }

        @Override // io.ktor.network.sockets.o.d, io.ktor.network.sockets.o
        @NotNull
        public e copy$ktor_network() {
            e eVar = new e(new HashMap(b()));
            eVar.a(this);
            return eVar;
        }
    }

    public static final class f extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f69772h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull Map<Object, Object> customOptions) {
            super(customOptions);
            Intrinsics.checkNotNullParameter(customOptions, "customOptions");
        }

        @Override // io.ktor.network.sockets.o.d, io.ktor.network.sockets.o
        protected void a(o from) {
            Intrinsics.checkNotNullParameter(from, "from");
            super.a(from);
            if (from instanceof f) {
                this.f69772h = ((f) from).f69772h;
            }
        }

        public final boolean getBroadcast() {
            return this.f69772h;
        }

        public final void setBroadcast(boolean z10) {
            this.f69772h = z10;
        }

        @Override // io.ktor.network.sockets.o.d, io.ktor.network.sockets.o
        @NotNull
        public f copy$ktor_network() {
            f fVar = new f(new HashMap(b()));
            fVar.a(this);
            return fVar;
        }
    }

    private o(Map map) {
        this.f69761a = map;
        this.f69762b = TypeOfService.f69731b.m8130getUNDEFINEDzieKYfw();
    }
}
