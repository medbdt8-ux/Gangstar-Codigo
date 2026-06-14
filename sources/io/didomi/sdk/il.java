package io.didomi.sdk;

import android.content.SharedPreferences;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class il {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f66170d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f66171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private String f66172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f66173c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public il(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f66171a = sharedPreferences;
        this.f66172b = c();
        this.f66173c = "uuid";
    }

    private String c() {
        String string = a().getString("Didomi_User_Id", null);
        if (string == null) {
            string = f();
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private String f() {
        String string = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString("Didomi_User_Id", string);
        editorEdit.apply();
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    @NotNull
    public SharedPreferences a() {
        return this.f66171a;
    }

    @NotNull
    public String b() {
        return this.f66172b;
    }

    @NotNull
    public String d() {
        return this.f66173c;
    }

    @NotNull
    public String e() {
        String strF = f();
        a(strF);
        return strF;
    }

    public void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f66172b = str;
    }
}
