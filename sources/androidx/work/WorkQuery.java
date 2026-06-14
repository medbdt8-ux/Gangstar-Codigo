package androidx.work;

import android.annotation.SuppressLint;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkQuery {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final List<UUID> ids;

    @NotNull
    private final List<WorkInfo.State> states;

    @NotNull
    private final List<String> tags;

    @NotNull
    private final List<String> uniqueWorkNames;

    public static final class Builder {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private final List<UUID> ids;

        @NotNull
        private final List<WorkInfo.State> states;

        @NotNull
        private final List<String> tags;

        @NotNull
        private final List<String> uniqueWorkNames;

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            @SuppressLint({"BuilderSetStyle"})
            @NotNull
            public final Builder fromIds(@NotNull List<UUID> ids) {
                Intrinsics.checkNotNullParameter(ids, "ids");
                Builder builder = new Builder(null);
                builder.addIds(ids);
                return builder;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NotNull
            public final Builder fromStates(@NotNull List<? extends WorkInfo.State> states) {
                Intrinsics.checkNotNullParameter(states, "states");
                Builder builder = new Builder(null);
                builder.addStates(states);
                return builder;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NotNull
            public final Builder fromTags(@NotNull List<String> tags) {
                Intrinsics.checkNotNullParameter(tags, "tags");
                Builder builder = new Builder(null);
                builder.addTags(tags);
                return builder;
            }

            @SuppressLint({"BuilderSetStyle"})
            @NotNull
            public final Builder fromUniqueWorkNames(@NotNull List<String> uniqueWorkNames) {
                Intrinsics.checkNotNullParameter(uniqueWorkNames, "uniqueWorkNames");
                Builder builder = new Builder(null);
                builder.addUniqueWorkNames(uniqueWorkNames);
                return builder;
            }

            private Companion() {
            }
        }

        public /* synthetic */ Builder(l lVar) {
            this();
        }

        @SuppressLint({"BuilderSetStyle"})
        @NotNull
        public static final Builder fromIds(@NotNull List<UUID> list) {
            return Companion.fromIds(list);
        }

        @SuppressLint({"BuilderSetStyle"})
        @NotNull
        public static final Builder fromStates(@NotNull List<? extends WorkInfo.State> list) {
            return Companion.fromStates(list);
        }

        @SuppressLint({"BuilderSetStyle"})
        @NotNull
        public static final Builder fromTags(@NotNull List<String> list) {
            return Companion.fromTags(list);
        }

        @SuppressLint({"BuilderSetStyle"})
        @NotNull
        public static final Builder fromUniqueWorkNames(@NotNull List<String> list) {
            return Companion.fromUniqueWorkNames(list);
        }

        @NotNull
        public final Builder addIds(@NotNull List<UUID> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            b0.addAll(this.ids, ids);
            return this;
        }

        @NotNull
        public final Builder addStates(@NotNull List<? extends WorkInfo.State> states) {
            Intrinsics.checkNotNullParameter(states, "states");
            b0.addAll(this.states, states);
            return this;
        }

        @NotNull
        public final Builder addTags(@NotNull List<String> tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            b0.addAll(this.tags, tags);
            return this;
        }

        @NotNull
        public final Builder addUniqueWorkNames(@NotNull List<String> uniqueWorkNames) {
            Intrinsics.checkNotNullParameter(uniqueWorkNames, "uniqueWorkNames");
            b0.addAll(this.uniqueWorkNames, uniqueWorkNames);
            return this;
        }

        @NotNull
        public final WorkQuery build() {
            if (this.ids.isEmpty() && this.uniqueWorkNames.isEmpty() && this.tags.isEmpty() && this.states.isEmpty()) {
                throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            }
            return new WorkQuery(this.ids, this.uniqueWorkNames, this.tags, this.states);
        }

        private Builder() {
            this.ids = new ArrayList();
            this.uniqueWorkNames = new ArrayList();
            this.tags = new ArrayList();
            this.states = new ArrayList();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final WorkQuery fromIds(@NotNull List<UUID> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return new WorkQuery(ids, null, null, null, 14, null);
        }

        @NotNull
        public final WorkQuery fromStates(@NotNull List<? extends WorkInfo.State> states) {
            Intrinsics.checkNotNullParameter(states, "states");
            return new WorkQuery(null, null, null, states, 7, null);
        }

        @NotNull
        public final WorkQuery fromTags(@NotNull List<String> tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            return new WorkQuery(null, null, tags, null, 11, null);
        }

        @NotNull
        public final WorkQuery fromUniqueWorkNames(@NotNull String... uniqueWorkNames) {
            Intrinsics.checkNotNullParameter(uniqueWorkNames, "uniqueWorkNames");
            return new WorkQuery(null, n.toList(uniqueWorkNames), null, null, 13, null);
        }

        private Companion() {
        }

        @NotNull
        public final WorkQuery fromIds(@NotNull UUID... ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return new WorkQuery(n.toList(ids), null, null, null, 14, null);
        }

        @NotNull
        public final WorkQuery fromStates(@NotNull WorkInfo.State... states) {
            Intrinsics.checkNotNullParameter(states, "states");
            return new WorkQuery(null, null, null, n.toList(states), 7, null);
        }

        @NotNull
        public final WorkQuery fromTags(@NotNull String... tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            return new WorkQuery(null, null, n.toList(tags), null, 11, null);
        }

        @NotNull
        public final WorkQuery fromUniqueWorkNames(@NotNull List<String> uniqueWorkNames) {
            Intrinsics.checkNotNullParameter(uniqueWorkNames, "uniqueWorkNames");
            return new WorkQuery(null, uniqueWorkNames, null, null, 13, null);
        }
    }

    public WorkQuery() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    public static final WorkQuery fromIds(@NotNull List<UUID> list) {
        return Companion.fromIds(list);
    }

    @NotNull
    public static final WorkQuery fromStates(@NotNull List<? extends WorkInfo.State> list) {
        return Companion.fromStates(list);
    }

    @NotNull
    public static final WorkQuery fromTags(@NotNull List<String> list) {
        return Companion.fromTags(list);
    }

    @NotNull
    public static final WorkQuery fromUniqueWorkNames(@NotNull List<String> list) {
        return Companion.fromUniqueWorkNames(list);
    }

    @NotNull
    public final List<UUID> getIds() {
        return this.ids;
    }

    @NotNull
    public final List<WorkInfo.State> getStates() {
        return this.states;
    }

    @NotNull
    public final List<String> getTags() {
        return this.tags;
    }

    @NotNull
    public final List<String> getUniqueWorkNames() {
        return this.uniqueWorkNames;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkQuery(@NotNull List<UUID> ids, @NotNull List<String> uniqueWorkNames, @NotNull List<String> tags, @NotNull List<? extends WorkInfo.State> states) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(uniqueWorkNames, "uniqueWorkNames");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(states, "states");
        this.ids = ids;
        this.uniqueWorkNames = uniqueWorkNames;
        this.tags = tags;
        this.states = states;
    }

    @NotNull
    public static final WorkQuery fromIds(@NotNull UUID... uuidArr) {
        return Companion.fromIds(uuidArr);
    }

    @NotNull
    public static final WorkQuery fromStates(@NotNull WorkInfo.State... stateArr) {
        return Companion.fromStates(stateArr);
    }

    @NotNull
    public static final WorkQuery fromTags(@NotNull String... strArr) {
        return Companion.fromTags(strArr);
    }

    @NotNull
    public static final WorkQuery fromUniqueWorkNames(@NotNull String... strArr) {
        return Companion.fromUniqueWorkNames(strArr);
    }

    public /* synthetic */ WorkQuery(List list, List list2, List list3, List list4, int i10, l lVar) {
        this((i10 & 1) != 0 ? b0.emptyList() : list, (i10 & 2) != 0 ? b0.emptyList() : list2, (i10 & 4) != 0 ? b0.emptyList() : list3, (i10 & 8) != 0 ? b0.emptyList() : list4);
    }
}
