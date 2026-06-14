package nc;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.time.Instant;
import kotlin.time.jdk8.InstantConversionsJDK8Kt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class d extends mc.a {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80073a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f80074b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f80074b = num;
        }

        private a() {
        }
    }

    public static final class b implements kotlin.time.c {
        b() {
        }

        @Override // kotlin.time.c
        public Instant now() {
            j$.time.Instant instantNow = j$.time.Instant.now();
            Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
            return InstantConversionsJDK8Kt.toKotlinInstant(instantNow);
        }
    }

    public static final class c implements kotlin.time.c {
        c() {
        }

        @Override // kotlin.time.c
        public Instant now() {
            return Instant.f78327a.fromEpochMilliseconds(System.currentTimeMillis());
        }
    }

    private final boolean a(int i10) {
        Integer num = a.f80074b;
        return num == null || num.intValue() >= i10;
    }

    @Override // lc.a
    @NotNull
    public Random defaultPlatformRandom() {
        return a(34) ? new rc.a() : super.defaultPlatformRandom();
    }

    @Override // lc.a
    @Nullable
    public MatchGroup getMatchResultNamedGroup(@NotNull MatchResult matchResult, @NotNull String name) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        Intrinsics.checkNotNullParameter(name, "name");
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        IntRange intRange = new IntRange(matcher.start(name), matcher.end(name) - 1);
        if (intRange.getStart().intValue() < 0) {
            return null;
        }
        String strGroup = matcher.group(name);
        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
        return new MatchGroup(strGroup, intRange);
    }

    @Override // lc.a
    @NotNull
    public kotlin.time.c getSystemClock() {
        return a(26) ? new b() : new c();
    }
}
