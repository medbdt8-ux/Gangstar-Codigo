package kotlin.text;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface MatchResult {

    public static final class DefaultImpls {
        @NotNull
        public static a getDestructured(@NotNull MatchResult matchResult) {
            return new a(matchResult);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MatchResult f78242a;

        public a(@NotNull MatchResult match) {
            Intrinsics.checkNotNullParameter(match, "match");
            this.f78242a = match;
        }

        @NotNull
        public final MatchResult getMatch() {
            return this.f78242a;
        }

        @NotNull
        public final List<String> toList() {
            return this.f78242a.getGroupValues().subList(1, this.f78242a.getGroupValues().size());
        }
    }

    @NotNull
    a getDestructured();

    @NotNull
    List<String> getGroupValues();

    @NotNull
    f getGroups();

    @NotNull
    IntRange getRange();

    @NotNull
    String getValue();

    @Nullable
    MatchResult next();
}
