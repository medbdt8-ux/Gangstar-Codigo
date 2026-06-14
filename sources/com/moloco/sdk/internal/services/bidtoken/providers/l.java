package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.services.bidtoken.providers.l;
import com.moloco.sdk.publisher.privacy.InternalMolocoPrivacySettingsImpl;
import com.moloco.sdk.service_locator.a;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface l extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49179a = a.f49180a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f49180a = new a();

        public static final com.moloco.sdk.internal.ilrd.e b() {
            return a.b.f49579a.g().a();
        }

        @NotNull
        public final l a() {
            x xVar = new x();
            com.moloco.sdk.service_locator.a aVar = com.moloco.sdk.service_locator.a.f49575a;
            w wVar = new w(new com.moloco.sdk.internal.services.bidtoken.v(new InternalMolocoPrivacySettingsImpl(aVar.a())));
            a.h hVar = a.h.f49611a;
            u uVar = new u(hVar.c());
            e eVar = new e(aVar.a());
            v vVar = new v(a.i.f49618a.b());
            a.e eVar2 = a.e.f49592a;
            return new o(b0.listOf((Object[]) new j[]{xVar, wVar, uVar, eVar, vVar, new i(eVar2.j()), new c(hVar.d()), new q(eVar2.l(), eVar2.m()), new g(eVar2.i()), new b(eVar2.g()), new s(new oc.a() { // from class: com.moloco.sdk.internal.services.bidtoken.providers.m
                @Override // oc.a
                public final Object invoke() {
                    return l.a.b();
                }
            })}));
        }
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    /* synthetic */ void a();

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    /* synthetic */ boolean b();

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    @NotNull
    /* synthetic */ String c();

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    /* synthetic */ Object d();
}
