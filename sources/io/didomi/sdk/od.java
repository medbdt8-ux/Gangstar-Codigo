package io.didomi.sdk;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class od {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f67058d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f67059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f67060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private String f67061c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public od(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f67059a = context;
        b(this.f67061c);
    }

    @ColorInt
    public int a(@ColorRes int i10) {
        return ContextCompat.getColor(this.f67059a, i10);
    }

    public boolean b() {
        Resources resources = this.f67060b;
        Resources resources2 = null;
        if (resources == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources = null;
        }
        boolean z10 = (resources.getConfiguration().screenLayout & 15) == 3;
        Resources resources3 = this.f67060b;
        if (resources3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources2 = resources3;
        }
        return (resources2.getConfiguration().screenLayout & 15) == 4 || z10;
    }

    public float a() {
        Resources resources = this.f67060b;
        if (resources == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
            resources = null;
        }
        return resources.getDisplayMetrics().density;
    }

    private void b(String str) {
        Configuration configuration = new Configuration(this.f67059a.getResources().getConfiguration());
        configuration.setLocale(n9.f66903a.a(str));
        Resources resources = this.f67059a.createConfigurationContext(configuration).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.f67060b = resources;
        this.f67061c = configuration.getLocales().get(0).toLanguageTag();
    }

    @Nullable
    public Typeface a(@NotNull String resourceName) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        int iA = h1.a(this.f67059a, resourceName, "font");
        if (iA > 0) {
            return ResourcesCompat.getFont(this.f67059a, iA);
        }
        return null;
    }

    @Nullable
    public String a(@NotNull String resourceName, @Nullable String str) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        if (!n9.f66903a.b(str, this.f67061c)) {
            b(str);
        }
        r rVar = r.f77944a;
        String str2 = String.format("didomi_%s", Arrays.copyOf(new Object[]{resourceName}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        int iA = h1.a(this.f67059a, str2, TypedValues.Custom.S_STRING);
        Resources resources = null;
        if (iA <= 0) {
            return null;
        }
        Resources resources2 = this.f67060b;
        if (resources2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resources");
        } else {
            resources = resources2;
        }
        return resources.getString(iA);
    }
}
