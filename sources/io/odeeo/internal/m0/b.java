package io.odeeo.internal.m0;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.odeeo.internal.w0.q1;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f73332d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q1<String> f73333e = q1.of(TtmlNode.TEXT_EMPHASIS_AUTO, "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q1<String> f73334f = q1.of(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q1<String> f73335g = q1.of(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q1<String> f73336h = q1.of(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73339c;

    public b(int i10, int i11, int i12) {
        this.f73337a = i10;
        this.f73338b = i11;
        this.f73339c = i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.m0.b a(io.odeeo.internal.w0.q1<java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.m0.b.a(io.odeeo.internal.w0.q1):io.odeeo.internal.m0.b");
    }

    @Nullable
    public static b parse(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = io.odeeo.internal.v0.c.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return a(q1.copyOf(TextUtils.split(lowerCase, f73332d)));
    }
}
