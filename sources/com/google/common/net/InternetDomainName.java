package com.google.common.net;

import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.thirdparty.publicsuffix.PublicSuffixType;
import com.google.thirdparty.publicsuffix.a;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class InternetDomainName {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CharMatcher f27906e = CharMatcher.anyOf(".。．｡");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Splitter f27907f = Splitter.on('.');

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Joiner f27908g = Joiner.on('.');

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CharMatcher f27909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final CharMatcher f27910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final CharMatcher f27911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final CharMatcher f27912k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImmutableList f27914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27915c = -2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27916d = -2;

    static {
        CharMatcher charMatcherAnyOf = CharMatcher.anyOf("-_");
        f27909h = charMatcherAnyOf;
        CharMatcher charMatcherInRange = CharMatcher.inRange('0', '9');
        f27910i = charMatcherInRange;
        CharMatcher charMatcherOr = CharMatcher.inRange('a', 'z').or(CharMatcher.inRange('A', 'Z'));
        f27911j = charMatcherOr;
        f27912k = charMatcherInRange.or(charMatcherOr).or(charMatcherAnyOf);
    }

    InternetDomainName(String str) {
        String lowerCase = Ascii.toLowerCase(f27906e.replaceFrom((CharSequence) str, '.'));
        lowerCase = lowerCase.endsWith(".") ? lowerCase.substring(0, lowerCase.length() - 1) : lowerCase;
        Preconditions.checkArgument(lowerCase.length() <= 253, "Domain name too long: '%s':", lowerCase);
        this.f27913a = lowerCase;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(f27907f.split(lowerCase));
        this.f27914b = immutableListCopyOf;
        Preconditions.checkArgument(immutableListCopyOf.size() <= 127, "Domain has too many parts: '%s'", lowerCase);
        Preconditions.checkArgument(g(immutableListCopyOf), "Not a valid domain name: '%s'", lowerCase);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private InternetDomainName a(int i10) {
        ImmutableList immutableList = this.f27914b;
        ImmutableList immutableListSubList = immutableList.subList(i10, immutableList.size());
        int length = i10;
        for (int i11 = 0; i11 < i10; i11++) {
            length += ((String) this.f27914b.get(i11)).length();
        }
        return new InternetDomainName(this.f27913a.substring(length), immutableListSubList);
    }

    private int b(Optional optional) {
        int size = this.f27914b.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strJoin = f27908g.join(this.f27914b.subList(i10, size));
            if (i10 > 0 && c(optional, Optional.fromNullable((PublicSuffixType) a.f30371b.get(strJoin)))) {
                return i10 - 1;
            }
            if (c(optional, Optional.fromNullable((PublicSuffixType) a.f30370a.get(strJoin)))) {
                return i10;
            }
            if (a.f30372c.containsKey(strJoin)) {
                return i10 + 1;
            }
        }
        return -1;
    }

    private static boolean c(Optional optional, Optional optional2) {
        return optional.isPresent() ? optional.equals(optional2) : optional2.isPresent();
    }

    private int d() {
        int i10 = this.f27915c;
        if (i10 != -2) {
            return i10;
        }
        int iB = b(Optional.absent());
        this.f27915c = iB;
        return iB;
    }

    private int e() {
        int i10 = this.f27916d;
        if (i10 != -2) {
            return i10;
        }
        int iB = b(Optional.of(PublicSuffixType.REGISTRY));
        this.f27916d = iB;
        return iB;
    }

    private static boolean f(String str, boolean z10) {
        if (str.length() >= 1 && str.length() <= 63) {
            if (!f27912k.matchesAllOf(CharMatcher.ascii().retainFrom(str))) {
                return false;
            }
            CharMatcher charMatcher = f27909h;
            if (!charMatcher.matches(str.charAt(0)) && !charMatcher.matches(str.charAt(str.length() - 1))) {
                return (z10 && f27910i.matches(str.charAt(0))) ? false : true;
            }
        }
        return false;
    }

    public static InternetDomainName from(String str) {
        return new InternetDomainName((String) Preconditions.checkNotNull(str));
    }

    private static boolean g(List list) {
        int size = list.size() - 1;
        if (!f((String) list.get(size), true)) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!f((String) list.get(i10), false)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValid(String str) {
        try {
            from(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public InternetDomainName child(String str) {
        return from(((String) Preconditions.checkNotNull(str)) + "." + this.f27913a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InternetDomainName) {
            return this.f27913a.equals(((InternetDomainName) obj).f27913a);
        }
        return false;
    }

    public boolean hasParent() {
        return this.f27914b.size() > 1;
    }

    public boolean hasPublicSuffix() {
        return d() != -1;
    }

    public boolean hasRegistrySuffix() {
        return e() != -1;
    }

    public int hashCode() {
        return this.f27913a.hashCode();
    }

    public boolean isPublicSuffix() {
        return d() == 0;
    }

    public boolean isRegistrySuffix() {
        return e() == 0;
    }

    public boolean isTopDomainUnderRegistrySuffix() {
        return e() == 1;
    }

    public boolean isTopPrivateDomain() {
        return d() == 1;
    }

    public boolean isUnderPublicSuffix() {
        return d() > 0;
    }

    public boolean isUnderRegistrySuffix() {
        return e() > 0;
    }

    public InternetDomainName parent() {
        Preconditions.checkState(hasParent(), "Domain '%s' has no parent", this.f27913a);
        return a(1);
    }

    public ImmutableList<String> parts() {
        return this.f27914b;
    }

    public InternetDomainName publicSuffix() {
        if (hasPublicSuffix()) {
            return a(d());
        }
        return null;
    }

    public InternetDomainName registrySuffix() {
        if (hasRegistrySuffix()) {
            return a(e());
        }
        return null;
    }

    public String toString() {
        return this.f27913a;
    }

    public InternetDomainName topDomainUnderRegistrySuffix() {
        if (isTopDomainUnderRegistrySuffix()) {
            return this;
        }
        Preconditions.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", this.f27913a);
        return a(e() - 1);
    }

    public InternetDomainName topPrivateDomain() {
        if (isTopPrivateDomain()) {
            return this;
        }
        Preconditions.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", this.f27913a);
        return a(d() - 1);
    }

    private InternetDomainName(String str, ImmutableList immutableList) {
        Preconditions.checkArgument(!immutableList.isEmpty(), "Cannot create an InternetDomainName with zero parts.");
        this.f27913a = str;
        this.f27914b = immutableList;
    }
}
