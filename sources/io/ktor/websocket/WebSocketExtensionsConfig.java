package io.ktor.websocket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketExtensionsConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f70213a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean[] f70214b;

    public WebSocketExtensionsConfig() {
        Boolean bool = Boolean.FALSE;
        this.f70214b = new Boolean[]{bool, bool, bool};
    }

    private final void c(l lVar) {
        boolean z10 = true;
        if ((!lVar.getRsv1() || !this.f70214b[1].booleanValue()) && ((!lVar.getRsv2() || !this.f70214b[2].booleanValue()) && (!lVar.getRsv3() || !this.f70214b[3].booleanValue()))) {
            z10 = false;
        }
        if (z10) {
            throw new IllegalStateException("Failed to install extension. Please check configured extensions for conflicts.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k e(l lVar, oc.l lVar2) {
        return lVar.install(lVar2);
    }

    public static /* synthetic */ void install$default(WebSocketExtensionsConfig webSocketExtensionsConfig, l lVar, oc.l lVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar2 = new oc.l() { // from class: io.ktor.websocket.o
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return WebSocketExtensionsConfig.d(obj2);
                }
            };
        }
        webSocketExtensionsConfig.install(lVar, lVar2);
    }

    @NotNull
    public final List<k> build() {
        List list = this.f70213a;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((k) ((oc.a) it.next()).invoke());
        }
        return arrayList;
    }

    public final <ConfigType> void install(@NotNull final l extension, @NotNull final oc.l config) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(config, "config");
        c(extension);
        this.f70213a.add(new oc.a() { // from class: io.ktor.websocket.p
            @Override // oc.a
            public final Object invoke() {
                return WebSocketExtensionsConfig.e(extension, config);
            }
        });
    }
}
