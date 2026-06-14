package io.ktor.http.content;

import androidx.webkit.ProxyConfig;
import io.ktor.http.ApplicationResponsePropertiesKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class EntityTagVersion implements q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f69597d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final EntityTagVersion f69598e = new EntityTagVersion(ProxyConfig.MATCH_ALL_SCHEMES, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69601c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final EntityTagVersion getSTAR() {
            return EntityTagVersion.f69598e;
        }

        @NotNull
        public final List<EntityTagVersion> parse(@NotNull String headerValue) {
            Intrinsics.checkNotNullParameter(headerValue, "headerValue");
            List<HeaderValue> headerValue2 = HttpHeaderValueParserKt.parseHeaderValue(headerValue);
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(headerValue2, 10));
            for (HeaderValue headerValue3 : headerValue2) {
                if (headerValue3.getQuality() != 1.0d) {
                    throw new IllegalStateException(("entity-tag quality parameter is not allowed: " + headerValue3.getQuality() + '.').toString());
                }
                if (!headerValue3.getParams().isEmpty()) {
                    throw new IllegalStateException(("entity-tag parameters are not allowed: " + headerValue3.getParams() + '.').toString());
                }
                arrayList.add(EntityTagVersion.f69597d.parseSingle(headerValue3.getValue()));
            }
            return arrayList;
        }

        @NotNull
        public final EntityTagVersion parseSingle(@NotNull String value) {
            boolean z10;
            Intrinsics.checkNotNullParameter(value, "value");
            if (Intrinsics.areEqual(value, ProxyConfig.MATCH_ALL_SCHEMES)) {
                return getSTAR();
            }
            if (kotlin.text.j.startsWith$default(value, "W/", false, 2, (Object) null)) {
                value = kotlin.text.j.drop(value, 2);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!kotlin.text.j.startsWith$default(value, "\"", false, 2, (Object) null)) {
                value = HeaderValueWithParametersKt.quote(value);
            }
            return new EntityTagVersion(value, z10);
        }

        private a() {
        }
    }

    public EntityTagVersion(@NotNull String etag, boolean z10) {
        Intrinsics.checkNotNullParameter(etag, "etag");
        this.f69599a = etag;
        this.f69600b = z10;
        this.f69601c = (Intrinsics.areEqual(etag, ProxyConfig.MATCH_ALL_SCHEMES) || kotlin.text.j.startsWith$default(etag, "\"", false, 2, (Object) null)) ? etag : HeaderValueWithParametersKt.quote(etag);
        int length = etag.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = this.f69599a.charAt(i10);
            if ((Intrinsics.compare((int) cCharAt, 32) <= 0 || cCharAt == '\"') && i10 != 0 && i10 != kotlin.text.j.getLastIndex(this.f69599a)) {
                throw new IllegalArgumentException(("Character '" + cCharAt + "' is not allowed in entity-tag.").toString());
            }
        }
    }

    public static /* synthetic */ EntityTagVersion copy$default(EntityTagVersion entityTagVersion, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = entityTagVersion.f69599a;
        }
        if ((i10 & 2) != 0) {
            z10 = entityTagVersion.f69600b;
        }
        return entityTagVersion.copy(str, z10);
    }

    @Override // io.ktor.http.content.q
    public void appendHeadersTo(@NotNull x builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ApplicationResponsePropertiesKt.etag(builder, this.f69601c);
    }

    @Override // io.ktor.http.content.q
    @NotNull
    public VersionCheckResult check(@NotNull Headers requestHeaders) {
        List<EntityTagVersion> list;
        VersionCheckResult versionCheckResultMatch;
        List<EntityTagVersion> list2;
        VersionCheckResult versionCheckResultNoneMatch;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        String str = requestHeaders.get(httpHeaders.getIfNoneMatch());
        if (str != null && (list2 = f69597d.parse(str)) != null && (versionCheckResultNoneMatch = noneMatch(list2)) != VersionCheckResult.f69611a) {
            return versionCheckResultNoneMatch;
        }
        String str2 = requestHeaders.get(httpHeaders.getIfMatch());
        return (str2 == null || (list = f69597d.parse(str2)) == null || (versionCheckResultMatch = match(list)) == VersionCheckResult.f69611a) ? VersionCheckResult.f69611a : versionCheckResultMatch;
    }

    @NotNull
    public final String component1() {
        return this.f69599a;
    }

    public final boolean component2() {
        return this.f69600b;
    }

    @NotNull
    public final EntityTagVersion copy(@NotNull String etag, boolean z10) {
        Intrinsics.checkNotNullParameter(etag, "etag");
        return new EntityTagVersion(etag, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntityTagVersion)) {
            return false;
        }
        EntityTagVersion entityTagVersion = (EntityTagVersion) obj;
        return Intrinsics.areEqual(this.f69599a, entityTagVersion.f69599a) && this.f69600b == entityTagVersion.f69600b;
    }

    @NotNull
    public final String getEtag() {
        return this.f69599a;
    }

    public final boolean getWeak() {
        return this.f69600b;
    }

    public int hashCode() {
        return (this.f69599a.hashCode() * 31) + Boolean.hashCode(this.f69600b);
    }

    public final boolean match(@NotNull EntityTagVersion other) {
        Intrinsics.checkNotNullParameter(other, "other");
        EntityTagVersion entityTagVersion = f69598e;
        if (Intrinsics.areEqual(this, entityTagVersion) || Intrinsics.areEqual(other, entityTagVersion)) {
            return true;
        }
        return Intrinsics.areEqual(this.f69601c, other.f69601c);
    }

    @NotNull
    public final VersionCheckResult noneMatch(@NotNull List<EntityTagVersion> givenNoneMatchEtags) {
        Intrinsics.checkNotNullParameter(givenNoneMatchEtags, "givenNoneMatchEtags");
        if (givenNoneMatchEtags.contains(f69598e)) {
            return VersionCheckResult.f69611a;
        }
        List<EntityTagVersion> list = givenNoneMatchEtags;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (match((EntityTagVersion) it.next())) {
                    return VersionCheckResult.f69612b;
                }
            }
        }
        return VersionCheckResult.f69611a;
    }

    @NotNull
    public String toString() {
        return "EntityTagVersion(etag=" + this.f69599a + ", weak=" + this.f69600b + ')';
    }

    @NotNull
    public final VersionCheckResult match(@NotNull List<EntityTagVersion> givenMatchEtags) {
        Intrinsics.checkNotNullParameter(givenMatchEtags, "givenMatchEtags");
        if (!givenMatchEtags.isEmpty() && !givenMatchEtags.contains(f69598e)) {
            Iterator<EntityTagVersion> it = givenMatchEtags.iterator();
            while (it.hasNext()) {
                if (match(it.next())) {
                    return VersionCheckResult.f69611a;
                }
            }
            return VersionCheckResult.f69613c;
        }
        return VersionCheckResult.f69611a;
    }
}
