package io.didomi.sdk;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class x1 extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f68414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f68415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final p9 f68416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private h9 f68417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w1 f68418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68419f;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(x1.this.f68414a.b().a().m());
        }
    }

    public x1(@NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull p9 logoProvider, @NotNull h9 languagesHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        this.f68414a = configurationRepository;
        this.f68415b = eventsRepository;
        this.f68416c = logoProvider;
        this.f68417d = languagesHelper;
        this.f68419f = kotlin.g.lazy(new a());
    }

    @NotNull
    public final String b() {
        return i().getDescription();
    }

    @NotNull
    public final String c() {
        return he.q(i().getDescriptionLegal()).toString();
    }

    @NotNull
    public final List<String> d() {
        ArrayList arrayList;
        List<String> illustrations = i().getIllustrations();
        if (illustrations != null) {
            arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(illustrations, 10));
            Iterator<T> it = illustrations.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlin.text.j.trim((String) it.next()).toString());
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? kotlin.collections.b0.emptyList() : arrayList;
    }

    @NotNull
    public String e() {
        return h9.a(this.f68417d, "purpose_illustration_explanation", null, null, null, 14, null);
    }

    @NotNull
    protected final h9 f() {
        return this.f68417d;
    }

    @NotNull
    public final p9 g() {
        return this.f68416c;
    }

    @NotNull
    public final String h() {
        return kotlin.text.j.trim(i().getName()).toString();
    }

    @NotNull
    public final w1 i() {
        w1 w1Var = this.f68418e;
        if (w1Var != null) {
            return w1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedItem");
        return null;
    }

    public final boolean j() {
        return ((Boolean) this.f68419f.getValue()).booleanValue();
    }

    @NotNull
    public final String k() {
        return ta.f67811a.a(this.f68414a, this.f68417d);
    }

    public final void a(@NotNull w1 w1Var) {
        Intrinsics.checkNotNullParameter(w1Var, "<set-?>");
        this.f68418e = w1Var;
    }

    @NotNull
    public final io.didomi.sdk.a a() {
        return new io.didomi.sdk.a(h9.a(this.f68417d, "close", null, null, null, 14, null), h9.a(this.f68417d, "go_back_to_purposes_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }
}
