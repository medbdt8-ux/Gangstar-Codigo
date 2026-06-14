package io.bidmachine.media3.extractor.text.ttml;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
final class TextEmphasis {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f62329d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableSet f62330e = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO, "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ImmutableSet f62331f = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_DOT, androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_SESAME, androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ImmutableSet f62332g = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_FILLED, "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ImmutableSet f62333h = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_AFTER, androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_BEFORE, androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62336c;

    private TextEmphasis(int i10, int i11, int i12) {
        this.f62334a = i10;
        this.f62335b = i11;
        this.f62336c = i12;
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
    private static io.bidmachine.media3.extractor.text.ttml.TextEmphasis a(com.google.common.collect.ImmutableSet r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.text.ttml.TextEmphasis.a(com.google.common.collect.ImmutableSet):io.bidmachine.media3.extractor.text.ttml.TextEmphasis");
    }

    @Nullable
    public static TextEmphasis parse(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return a(ImmutableSet.copyOf(TextUtils.split(lowerCase, f62329d)));
    }
}
