package kotlin.text;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f78270a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f78271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f78272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f78273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f78274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f78275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f78276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f78277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f78278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Charset f78279j;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f78271b = charsetForName;
        Charset charsetForName2 = Charset.forName(C.UTF16_NAME);
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        f78272c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        Intrinsics.checkNotNullExpressionValue(charsetForName3, "forName(...)");
        f78273d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        Intrinsics.checkNotNullExpressionValue(charsetForName4, "forName(...)");
        f78274e = charsetForName4;
        Charset charsetForName5 = Charset.forName(C.ASCII_NAME);
        Intrinsics.checkNotNullExpressionValue(charsetForName5, "forName(...)");
        f78275f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        Intrinsics.checkNotNullExpressionValue(charsetForName6, "forName(...)");
        f78276g = charsetForName6;
    }

    private c() {
    }

    @NotNull
    public final Charset UTF32() {
        Charset charset = f78277h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f78277h = charsetForName;
        return charsetForName;
    }

    @NotNull
    public final Charset UTF32_BE() {
        Charset charset = f78279j;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f78279j = charsetForName;
        return charsetForName;
    }

    @NotNull
    public final Charset UTF32_LE() {
        Charset charset = f78278i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        f78278i = charsetForName;
        return charsetForName;
    }
}
