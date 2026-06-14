package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
final class TextEmphasis {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f24095d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ImmutableSet f24096e = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO, "none");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ImmutableSet f24097f = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_DOT, androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_SESAME, androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ImmutableSet f24098g = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_MARK_FILLED, "open");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ImmutableSet f24099h = ImmutableSet.of(androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_AFTER, androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_BEFORE, androidx.media3.extractor.text.ttml.TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24102c;

    private TextEmphasis(int i10, int i11, int i12) {
        this.f24100a = i10;
        this.f24101b = i11;
        this.f24102c = i12;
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
    private static com.google.android.exoplayer2.text.ttml.TextEmphasis a(com.google.common.collect.ImmutableSet r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TextEmphasis.a(com.google.common.collect.ImmutableSet):com.google.android.exoplayer2.text.ttml.TextEmphasis");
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
        return a(ImmutableSet.copyOf(TextUtils.split(lowerCase, f24095d)));
    }
}
