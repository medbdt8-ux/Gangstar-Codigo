package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.b0;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.MatcherMatchResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class MatcherMatchResult implements MatchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f78243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f78244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f78245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f78246d;

    public static final class a extends kotlin.collections.d {
        a() {
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        @Override // kotlin.collections.d, kotlin.collections.b
        public int getSize() {
            return MatcherMatchResult.this.a().groupCount() + 1;
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return indexOf((String) obj);
            }
            return -1;
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return lastIndexOf((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        @Override // kotlin.collections.d, java.util.List
        public String get(int i10) {
            String strGroup = MatcherMatchResult.this.a().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int indexOf(String str) {
            return super.indexOf((Object) str);
        }

        public /* bridge */ int lastIndexOf(String str) {
            return super.lastIndexOf((Object) str);
        }
    }

    public static final class b extends kotlin.collections.b implements g {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MatchGroup d(b bVar, int i10) {
            return bVar.get(i10);
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof MatchGroup) {
                return contains((MatchGroup) obj);
            }
            return false;
        }

        @Override // kotlin.text.g, kotlin.text.f
        public MatchGroup get(int i10) {
            IntRange intRangeD = RegexKt.d(MatcherMatchResult.this.a(), i10);
            if (intRangeD.getStart().intValue() < 0) {
                return null;
            }
            String strGroup = MatcherMatchResult.this.a().group(i10);
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            return new MatchGroup(strGroup, intRangeD);
        }

        @Override // kotlin.collections.b
        public int getSize() {
            return MatcherMatchResult.this.a().groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<MatchGroup> iterator() {
            return kotlin.sequences.i.map(b0.asSequence(b0.getIndices(this)), new oc.l() { // from class: kotlin.text.h
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return MatcherMatchResult.b.d(this.f78286a, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        public /* bridge */ boolean contains(MatchGroup matchGroup) {
            return super.contains((Object) matchGroup);
        }

        @Override // kotlin.text.g
        public MatchGroup get(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return PlatformImplementationsKt.f77739a.getMatchResultNamedGroup(MatcherMatchResult.this.a(), name);
        }
    }

    public MatcherMatchResult(@NotNull Matcher matcher, @NotNull CharSequence input) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(input, "input");
        this.f78243a = matcher;
        this.f78244b = input;
        this.f78245c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.regex.MatchResult a() {
        return this.f78243a;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public MatchResult.a getDestructured() {
        return MatchResult.DefaultImpls.getDestructured(this);
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public List<String> getGroupValues() {
        if (this.f78246d == null) {
            this.f78246d = new a();
        }
        List<String> list = this.f78246d;
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public f getGroups() {
        return this.f78245c;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public IntRange getRange() {
        return RegexKt.c(a());
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public String getValue() {
        String strGroup = a().group();
        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    @Nullable
    public MatchResult next() {
        int iEnd = a().end() + (a().end() == a().start() ? 1 : 0);
        if (iEnd > this.f78244b.length()) {
            return null;
        }
        Matcher matcher = this.f78243a.pattern().matcher(this.f78244b);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return RegexKt.a(matcher, iEnd, this.f78244b);
    }
}
