package io.didomi.sdk;

import android.util.Base64;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class fl extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f65769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final h9 f65770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final p9 f65771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65774f;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f65775a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g1 g1Var) {
            super(0);
            this.f65775a = g1Var;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f65775a.f();
        }
    }

    static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1 f65776a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b1 b1Var) {
            super(0);
            this.f65776a = b1Var;
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String string = e1.a(this.f65776a.b()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(kotlin.text.c.f78271b);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 2);
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ il f65777a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(il ilVar) {
            super(0);
            this.f65777a = ilVar;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f65777a.b();
        }
    }

    public fl(@NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull g1 contextHelper, @NotNull h9 languagesHelper, @NotNull il userRepository, @NotNull p9 logoProvider) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        this.f65769a = configurationRepository;
        this.f65770b = languagesHelper;
        this.f65771c = logoProvider;
        this.f65772d = kotlin.g.lazy(new a(contextHelper));
        this.f65773e = kotlin.g.lazy(new b(consentRepository));
        this.f65774f = kotlin.g.lazy(new c(userRepository));
    }

    private final String m() {
        return k() + ": " + h9.a(this.f65770b, "accessibility_screen_reader_long_chain_token", null, null, null, 14, null);
    }

    private final String p() {
        return n() + ": " + h9.a(this.f65770b, "accessibility_screen_reader_long_chain_user_id", null, null, null, 14, null);
    }

    @NotNull
    public final io.didomi.sdk.a a() {
        return new io.didomi.sdk.a(h9.a(this.f65770b, "close", null, null, null, 14, null), h9.a(this.f65770b, "go_back_to_partners_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final el[] b() {
        return new el[]{new el(k() + ":\n" + l(), m()), new el(n() + ":\n" + o(), p()), new el(h() + ":\n" + i(), null, 2, null)};
    }

    @NotNull
    public final String c() {
        return k() + ":\n" + l() + "\n\n" + n() + ":\n" + o() + "\n\n" + h() + " " + i();
    }

    @NotNull
    public final String d() {
        return h9.a(this.f65770b, "user_information_title", null, null, null, 14, null);
    }

    @NotNull
    public final String e() {
        return h9.a(this.f65770b, "user_information_copied", null, null, null, 14, null);
    }

    @NotNull
    protected final h9 f() {
        return this.f65770b;
    }

    @NotNull
    public final p9 g() {
        return this.f65771c;
    }

    @NotNull
    public final String h() {
        return h9.a(this.f65770b, "user_information_sdk_version", null, null, null, 14, null);
    }

    @NotNull
    public final String i() {
        return (String) this.f65772d.getValue();
    }

    @NotNull
    public final String j() {
        return ta.f67811a.a(this.f65769a, this.f65770b);
    }

    @NotNull
    public final String k() {
        return h9.a(this.f65770b, "user_information_token", null, null, null, 14, null);
    }

    @NotNull
    public final String l() {
        Object value = this.f65773e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @NotNull
    public final String n() {
        return h9.a(this.f65770b, "user_information_user_id", null, null, null, 14, null);
    }

    @NotNull
    public final String o() {
        return (String) this.f65774f.getValue();
    }

    @NotNull
    public final io.didomi.sdk.a q() {
        return new io.didomi.sdk.a(h9.a(this.f65770b, "user_information_description", null, null, null, 14, null), h9.a(this.f65770b, "copy_to_clipboard_action", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }
}
