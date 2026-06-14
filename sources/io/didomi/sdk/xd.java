package io.didomi.sdk;

import androidx.lifecycle.ViewModel;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class xd extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f68447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private h9 f68448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final p9 f68449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68451e;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.a(xd.this.f68447a));
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.c(xd.this.f68447a));
        }
    }

    public xd(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull p9 logoProvider) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        this.f68447a = configurationRepository;
        this.f68448b = languagesHelper;
        this.f68449c = logoProvider;
        this.f68450d = kotlin.g.lazy(new a());
        this.f68451e = kotlin.g.lazy(new b());
    }

    private final boolean b() {
        return ((Boolean) this.f68450d.getValue()).booleanValue();
    }

    private final String d() {
        return h9.a(this.f68448b, "sdk_storage_max_duration", null, kotlin.collections.o0.mapOf(TuplesKt.to("{duration}", d2.a(d2.f65521a, this.f68448b, o.a(this.f68447a.b().a()), (String) null, false, 12, (Object) null))), null, 10, null);
    }

    private final boolean e() {
        return ((Boolean) this.f68451e.getValue()).booleanValue();
    }

    @NotNull
    public final String c() {
        return h9.a(this.f68448b, "sdk_storage_disclosure_description", null, null, null, 14, null);
    }

    @NotNull
    public final List<Pair<String, String>> f() {
        ArrayList arrayList = new ArrayList();
        String strD = d();
        arrayList.add(new Pair(AndroidTcfDataSource.TCF_TCSTRING_KEY, strD));
        arrayList.add(new Pair(this.f68447a.h().getTokenKey(), strD));
        if (b()) {
            arrayList.add(new Pair(this.f68447a.h().getDcsKey(), strD));
        }
        if (e()) {
            arrayList.add(new Pair("IABGPP_HDR_GppString", strD));
        }
        return arrayList;
    }

    @NotNull
    public final p9 g() {
        return this.f68449c;
    }

    @NotNull
    public final String h() {
        return h9.a(this.f68448b, "sdk_storage_disclosure_title", null, null, null, 14, null);
    }

    @NotNull
    public final io.didomi.sdk.a a() {
        return new io.didomi.sdk.a(h9.a(this.f68448b, "close", null, null, null, 14, null), h9.a(this.f68448b, "go_back_to_purposes_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }
}
