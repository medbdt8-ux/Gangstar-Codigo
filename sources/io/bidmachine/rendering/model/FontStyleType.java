package io.bidmachine.rendering.model;

import com.singular.sdk.internal.Constants;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum FontStyleType implements j {
    Normal(Constants.NORMAL, 0),
    Bold("bold", 1),
    Italic("italic", 2),
    BoldItalic("bold_italic", 3);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f64605c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64612b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final FontStyleType get(@Nullable String str) {
            return (FontStyleType) UtilsKt.find(FontStyleType.values(), str);
        }

        private a() {
        }
    }

    FontStyleType(String str, int i10) {
        this.f64611a = str;
        this.f64612b = i10;
    }

    @Nullable
    public static final FontStyleType get(@Nullable String str) {
        return f64605c.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64611a;
    }

    public final int getTypeface() {
        return this.f64612b;
    }
}
