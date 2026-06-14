package io.odeeo.internal.v0;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends g implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f75478a;

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matcher f75479a;

        public a(Matcher matcher) {
            this.f75479a = (Matcher) u.checkNotNull(matcher);
        }

        @Override // io.odeeo.internal.v0.f
        public int end() {
            return this.f75479a.end();
        }

        @Override // io.odeeo.internal.v0.f
        public boolean find() {
            return this.f75479a.find();
        }

        @Override // io.odeeo.internal.v0.f
        public boolean matches() {
            return this.f75479a.matches();
        }

        @Override // io.odeeo.internal.v0.f
        public String replaceAll(String str) {
            return this.f75479a.replaceAll(str);
        }

        @Override // io.odeeo.internal.v0.f
        public int start() {
            return this.f75479a.start();
        }

        @Override // io.odeeo.internal.v0.f
        public boolean find(int i10) {
            return this.f75479a.find(i10);
        }
    }

    public m(Pattern pattern) {
        this.f75478a = (Pattern) u.checkNotNull(pattern);
    }

    @Override // io.odeeo.internal.v0.g
    public int flags() {
        return this.f75478a.flags();
    }

    @Override // io.odeeo.internal.v0.g
    public f matcher(CharSequence charSequence) {
        return new a(this.f75478a.matcher(charSequence));
    }

    @Override // io.odeeo.internal.v0.g
    public String pattern() {
        return this.f75478a.pattern();
    }

    @Override // io.odeeo.internal.v0.g
    public String toString() {
        return this.f75478a.toString();
    }
}
