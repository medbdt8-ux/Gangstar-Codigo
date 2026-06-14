package io.bidmachine.analytics;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class ReaderConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f55847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f55848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f55849e;

    public interface Rule {

        public static final class GeneralRule implements Rule {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f55850a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f55851b;

            public GeneralRule(String str, String str2) {
                this.f55850a = str;
                this.f55851b = str2;
            }

            public final String getPath() {
                return this.f55851b;
            }

            public final String getTag() {
                return this.f55850a;
            }
        }

        public static final class PurRule implements Rule {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f55852a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f55853b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f55854c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final boolean f55855d;

            public PurRule(String str, String str2, String str3, boolean z10) {
                this.f55852a = str;
                this.f55853b = str2;
                this.f55854c = str3;
                this.f55855d = z10;
            }

            public final String getPath() {
                return this.f55853b;
            }

            public final String getQuery() {
                return this.f55854c;
            }

            public final boolean getShouldReport() {
                return this.f55855d;
            }

            public final String getTag() {
                return this.f55852a;
            }
        }
    }

    public ReaderConfig(String str, String str2, long j10, boolean z10, List<? extends Rule> list) {
        this.f55845a = str;
        this.f55846b = str2;
        this.f55847c = j10;
        this.f55848d = z10;
        this.f55849e = list;
    }

    public final long getInterval() {
        return this.f55847c;
    }

    public final String getName() {
        return this.f55845a;
    }

    public final List<Rule> getRules() {
        return this.f55849e;
    }

    public final boolean getUniqueOnly() {
        return this.f55848d;
    }

    public final String getUrl() {
        return this.f55846b;
    }
}
