package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class JdkPattern extends CommonPattern implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    private static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matcher f26038a;

        a(Matcher matcher) {
            this.f26038a = (Matcher) Preconditions.checkNotNull(matcher);
        }

        @Override // com.google.common.base.b
        public int end() {
            return this.f26038a.end();
        }

        @Override // com.google.common.base.b
        public boolean find() {
            return this.f26038a.find();
        }

        @Override // com.google.common.base.b
        public boolean matches() {
            return this.f26038a.matches();
        }

        @Override // com.google.common.base.b
        public String replaceAll(String str) {
            return this.f26038a.replaceAll(str);
        }

        @Override // com.google.common.base.b
        public int start() {
            return this.f26038a.start();
        }

        @Override // com.google.common.base.b
        public boolean find(int i10) {
            return this.f26038a.find(i10);
        }
    }

    JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) Preconditions.checkNotNull(pattern);
    }

    @Override // com.google.common.base.CommonPattern
    public int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.CommonPattern
    public b matcher(CharSequence charSequence) {
        return new a(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    public String pattern() {
        return this.pattern.pattern();
    }

    @Override // com.google.common.base.CommonPattern
    public String toString() {
        return this.pattern.toString();
    }
}
