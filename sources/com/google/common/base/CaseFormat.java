package com.google.common.base;

import java.io.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CaseFormat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CaseFormat f25981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CaseFormat f25982c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CaseFormat f25983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CaseFormat f25984f;
    private final CharMatcher wordBoundary;
    private final String wordSeparator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CaseFormat f25980a = new CaseFormat("LOWER_HYPHEN", 0, CharMatcher.is('-'), "-") { // from class: com.google.common.base.CaseFormat.1
        @Override // com.google.common.base.CaseFormat
        String f(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.f25981b ? str.replace('-', '_') : caseFormat == CaseFormat.f25984f ? Ascii.toUpperCase(str.replace('-', '_')) : super.f(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        String i(String str) {
            return Ascii.toLowerCase(str);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ CaseFormat[] f25985g = d();

    private static final class StringConverter extends Converter<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        StringConverter(CaseFormat caseFormat, CaseFormat caseFormat2) {
            this.sourceFormat = (CaseFormat) Preconditions.checkNotNull(caseFormat);
            this.targetFormat = (CaseFormat) Preconditions.checkNotNull(caseFormat2);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.d
        public boolean equals(Object obj) {
            if (!(obj instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) obj;
            return this.sourceFormat.equals(stringConverter.sourceFormat) && this.targetFormat.equals(stringConverter.targetFormat);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String d(String str) {
            return this.targetFormat.to(this.sourceFormat, str);
        }

        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public String e(String str) {
            return this.sourceFormat.to(this.targetFormat, str);
        }

        public String toString() {
            return this.sourceFormat + ".converterTo(" + this.targetFormat + ")";
        }
    }

    static {
        String str = "_";
        f25981b = new CaseFormat("LOWER_UNDERSCORE", 1, CharMatcher.is('_'), str) { // from class: com.google.common.base.CaseFormat.2
            @Override // com.google.common.base.CaseFormat
            String f(CaseFormat caseFormat, String str2) {
                return caseFormat == CaseFormat.f25980a ? str2.replace('_', '-') : caseFormat == CaseFormat.f25984f ? Ascii.toUpperCase(str2) : super.f(caseFormat, str2);
            }

            @Override // com.google.common.base.CaseFormat
            String i(String str2) {
                return Ascii.toLowerCase(str2);
            }
        };
        String str2 = "";
        f25982c = new CaseFormat("LOWER_CAMEL", 2, CharMatcher.inRange('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.3
            @Override // com.google.common.base.CaseFormat
            String h(String str3) {
                return Ascii.toLowerCase(str3);
            }

            @Override // com.google.common.base.CaseFormat
            String i(String str3) {
                return CaseFormat.g(str3);
            }
        };
        f25983e = new CaseFormat("UPPER_CAMEL", 3, CharMatcher.inRange('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.4
            @Override // com.google.common.base.CaseFormat
            String i(String str3) {
                return CaseFormat.g(str3);
            }
        };
        f25984f = new CaseFormat("UPPER_UNDERSCORE", 4, CharMatcher.is('_'), str) { // from class: com.google.common.base.CaseFormat.5
            @Override // com.google.common.base.CaseFormat
            String f(CaseFormat caseFormat, String str3) {
                return caseFormat == CaseFormat.f25980a ? Ascii.toLowerCase(str3.replace('_', '-')) : caseFormat == CaseFormat.f25981b ? Ascii.toLowerCase(str3) : super.f(caseFormat, str3);
            }

            @Override // com.google.common.base.CaseFormat
            String i(String str3) {
                return Ascii.toUpperCase(str3);
            }
        };
    }

    private static /* synthetic */ CaseFormat[] d() {
        return new CaseFormat[]{f25980a, f25981b, f25982c, f25983e, f25984f};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return Ascii.toUpperCase(str.charAt(0)) + Ascii.toLowerCase(str.substring(1));
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) f25985g.clone();
    }

    public Converter<String, String> converterTo(CaseFormat caseFormat) {
        return new StringConverter(this, caseFormat);
    }

    String f(CaseFormat caseFormat, String str) {
        StringBuilder sb2 = null;
        int length = 0;
        int iIndexIn = -1;
        while (true) {
            iIndexIn = this.wordBoundary.indexIn(str, iIndexIn + 1);
            if (iIndexIn == -1) {
                break;
            }
            if (length == 0) {
                sb2 = new StringBuilder(str.length() + (caseFormat.wordSeparator.length() * 4));
                sb2.append(caseFormat.h(str.substring(length, iIndexIn)));
            } else {
                java.util.Objects.requireNonNull(sb2);
                sb2.append(caseFormat.i(str.substring(length, iIndexIn)));
            }
            sb2.append(caseFormat.wordSeparator);
            length = this.wordSeparator.length() + iIndexIn;
        }
        if (length == 0) {
            return caseFormat.h(str);
        }
        java.util.Objects.requireNonNull(sb2);
        sb2.append(caseFormat.i(str.substring(length)));
        return sb2.toString();
    }

    String h(String str) {
        return i(str);
    }

    abstract String i(String str);

    public final String to(CaseFormat caseFormat, String str) {
        Preconditions.checkNotNull(caseFormat);
        Preconditions.checkNotNull(str);
        return caseFormat == this ? str : f(caseFormat, str);
    }

    private CaseFormat(String str, int i10, CharMatcher charMatcher, String str2) {
        this.wordBoundary = charMatcher;
        this.wordSeparator = str2;
    }
}
