package io.ktor.websocket;

import io.ktor.util.AttributeKey;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import io.ktor.websocket.internals.DeflaterUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketDeflateExtension implements k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f70195i = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AttributeKey f70196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f70197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f70198l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f70199m = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f70200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f70201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f70202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Inflater f70203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deflater f70204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f70205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f70206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f70207h;

    public static final class a implements l {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Override // io.ktor.websocket.l
        @NotNull
        public AttributeKey<WebSocketDeflateExtension> getKey() {
            return WebSocketDeflateExtension.f70196j;
        }

        @Override // io.ktor.websocket.l
        public boolean getRsv1() {
            return WebSocketDeflateExtension.f70197k;
        }

        @Override // io.ktor.websocket.l
        public boolean getRsv2() {
            return WebSocketDeflateExtension.f70198l;
        }

        @Override // io.ktor.websocket.l
        public boolean getRsv3() {
            return WebSocketDeflateExtension.f70199m;
        }

        private a() {
        }

        @Override // io.ktor.websocket.l
        @NotNull
        public WebSocketDeflateExtension install(@NotNull oc.l config) {
            Intrinsics.checkNotNullParameter(config, "config");
            b bVar = new b();
            config.invoke(bVar);
            return new WebSocketDeflateExtension(bVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f70208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f70209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70210c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private oc.l f70211d = new oc.l() { // from class: io.ktor.websocket.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return WebSocketDeflateExtension.b.j((List) obj);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private oc.l f70212e = new oc.l() { // from class: io.ktor.websocket.j
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebSocketDeflateExtension.b.f((Frame) obj));
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(Frame it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(oc.l lVar, oc.l lVar2, Frame it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((Boolean) lVar.invoke(it)).booleanValue() && ((Boolean) lVar2.invoke(it)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean h(int i10, Frame frame) {
            Intrinsics.checkNotNullParameter(frame, "frame");
            return frame.getData().length > i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m i(oc.l lVar, oc.l lVar2, List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            lVar.invoke(it);
            lVar2.invoke(it);
            return kotlin.m.f77947a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m j(List it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return kotlin.m.f77947a;
        }

        @NotNull
        public final List<n> build$ktor_websockets() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (this.f70208a) {
                arrayList2.add("client_no_context_takeover");
            }
            if (this.f70209b) {
                arrayList2.add("server_no_context_takeover");
            }
            arrayList.add(new n("permessage-deflate", arrayList2));
            this.f70211d.invoke(arrayList);
            return arrayList;
        }

        public final void compressIf(@NotNull final oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final oc.l lVar = this.f70212e;
            this.f70212e = new oc.l() { // from class: io.ktor.websocket.f
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WebSocketDeflateExtension.b.g(block, lVar, (Frame) obj));
                }
            };
        }

        public final void compressIfBiggerThan(final int i10) {
            compressIf(new oc.l() { // from class: io.ktor.websocket.g
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WebSocketDeflateExtension.b.h(i10, (Frame) obj));
                }
            });
        }

        public final void configureProtocols(@NotNull final oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final oc.l lVar = this.f70211d;
            this.f70211d = new oc.l() { // from class: io.ktor.websocket.h
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return WebSocketDeflateExtension.b.i(lVar, block, (List) obj);
                }
            };
        }

        public final boolean getClientNoContextTakeOver() {
            return this.f70208a;
        }

        @NotNull
        public final oc.l getCompressCondition$ktor_websockets() {
            return this.f70212e;
        }

        public final int getCompressionLevel() {
            return this.f70210c;
        }

        @NotNull
        public final oc.l getManualConfig$ktor_websockets() {
            return this.f70211d;
        }

        public final boolean getServerNoContextTakeOver() {
            return this.f70209b;
        }

        public final void setClientNoContextTakeOver(boolean z10) {
            this.f70208a = z10;
        }

        public final void setCompressCondition$ktor_websockets(@NotNull oc.l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "<set-?>");
            this.f70212e = lVar;
        }

        public final void setCompressionLevel(int i10) {
            this.f70210c = i10;
        }

        public final void setManualConfig$ktor_websockets(@NotNull oc.l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "<set-?>");
            this.f70211d = lVar;
        }

        public final void setServerNoContextTakeOver(boolean z10) {
            this.f70209b = z10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(WebSocketDeflateExtension.class);
        try {
            kTypeTypeOf = Reflection.typeOf(WebSocketDeflateExtension.class);
        } catch (Throwable unused) {
        }
        f70196j = new AttributeKey("WebsocketDeflateExtension", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        f70197k = true;
    }

    public WebSocketDeflateExtension(@NotNull b config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f70200a = config;
        this.f70201b = f70195i;
        this.f70202c = config.build$ktor_websockets();
        this.f70203d = new Inflater(true);
        this.f70204e = new Deflater(config.getCompressionLevel(), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.ktor.websocket.k
    public boolean clientNegotiation(@NotNull List<n> negotiatedProtocols) {
        Object next;
        Intrinsics.checkNotNullParameter(negotiatedProtocols, "negotiatedProtocols");
        Iterator<T> it = negotiatedProtocols.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((n) next).getName(), "permessage-deflate")) {
                break;
            }
        }
        n nVar = (n) next;
        if (nVar == null) {
            return false;
        }
        this.f70206g = this.f70200a.getServerNoContextTakeOver();
        this.f70205f = this.f70200a.getClientNoContextTakeOver();
        for (Pair pair : nVar.parseParameters()) {
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            switch (str.hashCode()) {
                case -708713803:
                    if (str.equals("client_no_context_takeover")) {
                        if (!kotlin.text.j.isBlank(str2)) {
                            throw new IllegalStateException(("WebSocket permessage-deflate extension parameter client_no_context_takeover shouldn't have a value. Current: " + str2).toString());
                        }
                        this.f70205f = true;
                    } else {
                        continue;
                    }
                    break;
                case 646404390:
                    if (str.equals("client_max_window_bits") && !kotlin.text.j.isBlank(str2) && Integer.parseInt(str2) != 15) {
                        throw new IllegalStateException("Only 15 window size is supported.");
                    }
                    break;
                    break;
                case 1266201133:
                    if (str.equals("server_no_context_takeover")) {
                        if (!kotlin.text.j.isBlank(str2)) {
                            throw new IllegalStateException(("WebSocket permessage-deflate extension parameter server_no_context_takeover shouldn't have a value. Current: " + str2).toString());
                        }
                        this.f70206g = true;
                    } else {
                        continue;
                    }
                    break;
                case 2034279582:
                    str.equals("server_max_window_bits");
                    break;
            }
        }
        return true;
    }

    @Override // io.ktor.websocket.k
    @NotNull
    public l getFactory() {
        return this.f70201b;
    }

    public final boolean getIncomingNoContextTakeover$ktor_websockets() {
        return this.f70206g;
    }

    public final boolean getOutgoingNoContextTakeover$ktor_websockets() {
        return this.f70205f;
    }

    @Override // io.ktor.websocket.k
    @NotNull
    public List<n> getProtocols() {
        return this.f70202c;
    }

    @Override // io.ktor.websocket.k
    @NotNull
    public Frame processIncomingFrame(@NotNull Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!WebSocketDeflateExtensionKt.a(frame) && !this.f70207h) {
            return frame;
        }
        this.f70207h = true;
        byte[] bArrInflateFully = DeflaterUtilsKt.inflateFully(this.f70203d, frame.getData());
        if (this.f70206g) {
            this.f70203d.reset();
        }
        if (frame.getFin()) {
            this.f70207h = false;
        }
        return Frame.f70134i.byType(frame.getFin(), frame.getFrameType(), bArrInflateFully, !f70197k, frame.getRsv2(), frame.getRsv3());
    }

    @Override // io.ktor.websocket.k
    @NotNull
    public Frame processOutgoingFrame(@NotNull Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if ((!(frame instanceof Frame.f) && !(frame instanceof Frame.a)) || !((Boolean) this.f70200a.getCompressCondition$ktor_websockets().invoke(frame)).booleanValue()) {
            return frame;
        }
        byte[] bArrDeflateFully = DeflaterUtilsKt.deflateFully(this.f70204e, frame.getData());
        if (this.f70205f) {
            this.f70204e.reset();
        }
        return Frame.f70134i.byType(frame.getFin(), frame.getFrameType(), bArrDeflateFully, f70197k, frame.getRsv2(), frame.getRsv3());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.ktor.websocket.k
    @NotNull
    public List<n> serverNegotiation(@NotNull List<n> requestedProtocols) {
        Object next;
        Intrinsics.checkNotNullParameter(requestedProtocols, "requestedProtocols");
        Iterator<T> it = requestedProtocols.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((n) next).getName(), "permessage-deflate")) {
                break;
            }
        }
        n nVar = (n) next;
        if (nVar == null) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair pair : nVar.parseParameters()) {
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -708713803:
                    if (!lowerCase.equals("client_no_context_takeover")) {
                        throw new IllegalStateException(("Unsupported extension parameter: (" + str + ", " + str2 + ')').toString());
                    }
                    if (!kotlin.text.j.isBlank(str2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    this.f70206g = true;
                    arrayList.add("client_no_context_takeover");
                    break;
                    break;
                case 646404390:
                    if (!lowerCase.equals("client_max_window_bits")) {
                        throw new IllegalStateException(("Unsupported extension parameter: (" + str + ", " + str2 + ')').toString());
                    }
                    break;
                    break;
                case 1266201133:
                    if (!lowerCase.equals("server_no_context_takeover")) {
                        throw new IllegalStateException(("Unsupported extension parameter: (" + str + ", " + str2 + ')').toString());
                    }
                    if (!kotlin.text.j.isBlank(str2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    this.f70205f = true;
                    arrayList.add("server_no_context_takeover");
                    break;
                    break;
                case 2034279582:
                    if (!lowerCase.equals("server_max_window_bits")) {
                        throw new IllegalStateException(("Unsupported extension parameter: (" + str + ", " + str2 + ')').toString());
                    }
                    if (Integer.parseInt(str2) != 15) {
                        throw new IllegalStateException("Only 15 window size is supported");
                    }
                    break;
                    break;
                default:
                    throw new IllegalStateException(("Unsupported extension parameter: (" + str + ", " + str2 + ')').toString());
            }
        }
        return b0.listOf(new n("permessage-deflate", arrayList));
    }

    public final void setIncomingNoContextTakeover$ktor_websockets(boolean z10) {
        this.f70206g = z10;
    }

    public final void setOutgoingNoContextTakeover$ktor_websockets(boolean z10) {
        this.f70205f = z10;
    }
}
