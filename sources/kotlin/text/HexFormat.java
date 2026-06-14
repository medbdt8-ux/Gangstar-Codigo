package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HexFormat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f78210d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HexFormat f78211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HexFormat f78212f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f78213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BytesHexFormat f78214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NumberHexFormat f78215c;

    public static final class BytesHexFormat {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f78216j = new a(null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final BytesHexFormat f78217k = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f78218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f78219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f78220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f78221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f78222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f78223f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f78224g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f78225h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f78226i;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final BytesHexFormat getDefault$kotlin_stdlib() {
                return BytesHexFormat.f78217k;
            }

            private a() {
            }
        }

        public BytesHexFormat(int i10, int i11, @NotNull String groupSeparator, @NotNull String byteSeparator, @NotNull String bytePrefix, @NotNull String byteSuffix) {
            Intrinsics.checkNotNullParameter(groupSeparator, "groupSeparator");
            Intrinsics.checkNotNullParameter(byteSeparator, "byteSeparator");
            Intrinsics.checkNotNullParameter(bytePrefix, "bytePrefix");
            Intrinsics.checkNotNullParameter(byteSuffix, "byteSuffix");
            this.f78218a = i10;
            this.f78219b = i11;
            this.f78220c = groupSeparator;
            this.f78221d = byteSeparator;
            this.f78222e = bytePrefix;
            this.f78223f = byteSuffix;
            this.f78224g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f78225h = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.f78226i = HexFormatKt.a(groupSeparator) || HexFormatKt.a(byteSeparator) || HexFormatKt.a(bytePrefix) || HexFormatKt.a(byteSuffix);
        }

        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull StringBuilder sb2, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f78218a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f78219b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f78220c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f78221d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f78222e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f78223f);
            sb2.append("\"");
            return sb2;
        }

        @NotNull
        public final String getBytePrefix() {
            return this.f78222e;
        }

        @NotNull
        public final String getByteSeparator() {
            return this.f78221d;
        }

        @NotNull
        public final String getByteSuffix() {
            return this.f78223f;
        }

        public final int getBytesPerGroup() {
            return this.f78219b;
        }

        public final int getBytesPerLine() {
            return this.f78218a;
        }

        @NotNull
        public final String getGroupSeparator() {
            return this.f78220c;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.f78226i;
        }

        public final boolean getNoLineAndGroupSeparator$kotlin_stdlib() {
            return this.f78224g;
        }

        public final boolean getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() {
            return this.f78225h;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            appendOptionsTo$kotlin_stdlib(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class NumberHexFormat {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f78227h = new a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final NumberHexFormat f78228i = new NumberHexFormat("", "", false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f78229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f78230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f78231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f78232d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f78233e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f78234f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f78235g;

        public static final class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f78236a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f78237b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f78238c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f78239d;

            public Builder() {
                a aVar = NumberHexFormat.f78227h;
                this.f78236a = aVar.getDefault$kotlin_stdlib().getPrefix();
                this.f78237b = aVar.getDefault$kotlin_stdlib().getSuffix();
                this.f78238c = aVar.getDefault$kotlin_stdlib().getRemoveLeadingZeros();
                this.f78239d = aVar.getDefault$kotlin_stdlib().getMinLength();
            }

            public static /* synthetic */ void getMinLength$annotations() {
            }

            @NotNull
            public final NumberHexFormat build$kotlin_stdlib() {
                return new NumberHexFormat(this.f78236a, this.f78237b, this.f78238c, this.f78239d);
            }

            public final int getMinLength() {
                return this.f78239d;
            }

            @NotNull
            public final String getPrefix() {
                return this.f78236a;
            }

            public final boolean getRemoveLeadingZeros() {
                return this.f78238c;
            }

            @NotNull
            public final String getSuffix() {
                return this.f78237b;
            }

            public final void setMinLength(int i10) {
                if (i10 > 0) {
                    this.f78239d = i10;
                    return;
                }
                throw new IllegalArgumentException(("Non-positive values are prohibited for minLength, but was " + i10).toString());
            }

            public final void setPrefix(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!j.contains$default((CharSequence) value, '\n', false, 2, (Object) null) && !j.contains$default((CharSequence) value, '\r', false, 2, (Object) null)) {
                    this.f78236a = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in prefix, but was " + value);
            }

            public final void setRemoveLeadingZeros(boolean z10) {
                this.f78238c = z10;
            }

            public final void setSuffix(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!j.contains$default((CharSequence) value, '\n', false, 2, (Object) null) && !j.contains$default((CharSequence) value, '\r', false, 2, (Object) null)) {
                    this.f78237b = value;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in suffix, but was " + value);
            }
        }

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final NumberHexFormat getDefault$kotlin_stdlib() {
                return NumberHexFormat.f78228i;
            }

            private a() {
            }
        }

        public NumberHexFormat(@NotNull String prefix, @NotNull String suffix, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffix, "suffix");
            this.f78229a = prefix;
            this.f78230b = suffix;
            this.f78231c = z10;
            this.f78232d = i10;
            boolean z11 = prefix.length() == 0 && suffix.length() == 0;
            this.f78233e = z11;
            this.f78234f = z11 && i10 == 1;
            this.f78235g = HexFormatKt.a(prefix) || HexFormatKt.a(suffix);
        }

        public static /* synthetic */ void getMinLength$annotations() {
        }

        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull StringBuilder sb2, @NotNull String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("prefix = \"");
            sb2.append(this.f78229a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("suffix = \"");
            sb2.append(this.f78230b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f78231c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("minLength = ");
            sb2.append(this.f78232d);
            return sb2;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.f78235g;
        }

        public final int getMinLength() {
            return this.f78232d;
        }

        @NotNull
        public final String getPrefix() {
            return this.f78229a;
        }

        public final boolean getRemoveLeadingZeros() {
            return this.f78231c;
        }

        @NotNull
        public final String getSuffix() {
            return this.f78230b;
        }

        public final boolean isDigitsOnly$kotlin_stdlib() {
            return this.f78233e;
        }

        public final boolean isDigitsOnlyAndNoPadding$kotlin_stdlib() {
            return this.f78234f;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            appendOptionsTo$kotlin_stdlib(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final HexFormat getDefault() {
            return HexFormat.f78211e;
        }

        @NotNull
        public final HexFormat getUpperCase() {
            return HexFormat.f78212f;
        }

        private a() {
        }
    }

    static {
        BytesHexFormat.a aVar = BytesHexFormat.f78216j;
        BytesHexFormat default$kotlin_stdlib = aVar.getDefault$kotlin_stdlib();
        NumberHexFormat.a aVar2 = NumberHexFormat.f78227h;
        f78211e = new HexFormat(false, default$kotlin_stdlib, aVar2.getDefault$kotlin_stdlib());
        f78212f = new HexFormat(true, aVar.getDefault$kotlin_stdlib(), aVar2.getDefault$kotlin_stdlib());
    }

    public HexFormat(boolean z10, @NotNull BytesHexFormat bytes, @NotNull NumberHexFormat number) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(number, "number");
        this.f78213a = z10;
        this.f78214b = bytes;
        this.f78215c = number;
    }

    @NotNull
    public final BytesHexFormat getBytes() {
        return this.f78214b;
    }

    @NotNull
    public final NumberHexFormat getNumber() {
        return this.f78215c;
    }

    public final boolean getUpperCase() {
        return this.f78213a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f78213a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f78214b.appendOptionsTo$kotlin_stdlib(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f78215c.appendOptionsTo$kotlin_stdlib(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
