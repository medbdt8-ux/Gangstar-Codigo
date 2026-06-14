package io.ktor.http.cio.internals;

import io.ktor.utils.io.pool.ObjectPool;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CharArrayBuilder implements CharSequence, Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ObjectPool f69560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f69561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char[] f69562c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f69563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f69564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f69566h;

    private final class a implements CharSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f69567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f69568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f69569c;

        public a(int i10, int i11) {
            this.f69567a = i10;
            this.f69568b = i11;
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ char charAt(int i10) {
            return get(i10);
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof CharSequence)) {
                return false;
            }
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() != length()) {
                return false;
            }
            return CharArrayBuilder.this.h(this.f69567a, charSequence, 0, length());
        }

        public char get(int i10) {
            int i11 = this.f69567a + i10;
            if (i10 < 0) {
                throw new IllegalArgumentException(("index is negative: " + i10).toString());
            }
            if (i11 < this.f69568b) {
                return CharArrayBuilder.this.e(i11);
            }
            throw new IllegalArgumentException(("index (" + i10 + ") should be less than length (" + length() + ')').toString());
        }

        public final int getEnd() {
            return this.f69568b;
        }

        public int getLength() {
            return this.f69568b - this.f69567a;
        }

        public final int getStart() {
            return this.f69567a;
        }

        public int hashCode() {
            String str = this.f69569c;
            return str != null ? str.hashCode() : CharArrayBuilder.this.f(this.f69567a, this.f69568b);
        }

        @Override // java.lang.CharSequence
        public final /* bridge */ int length() {
            return getLength();
        }

        @Override // java.lang.CharSequence
        @NotNull
        public CharSequence subSequence(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException(("start is negative: " + i10).toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(("start (" + i10 + ") should be less or equal to end (" + i11 + ')').toString());
            }
            int i12 = this.f69568b;
            int i13 = this.f69567a;
            if (i11 <= i12 - i13) {
                return i10 == i11 ? "" : CharArrayBuilder.this.new a(i10 + i13, i13 + i11);
            }
            throw new IllegalArgumentException(("end should be less than length (" + length() + ')').toString());
        }

        @Override // java.lang.CharSequence
        @NotNull
        public String toString() {
            String str = this.f69569c;
            if (str != null) {
                return str;
            }
            String string = CharArrayBuilder.this.c(this.f69567a, this.f69568b).toString();
            this.f69569c = string;
            return string;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharArrayBuilder() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final char[] a() {
        char[] cArr = (char[]) this.f69560a.borrow();
        char[] cArr2 = this.f69562c;
        this.f69562c = cArr;
        this.f69565g = cArr.length;
        this.f69564f = false;
        if (cArr2 != null) {
            List list = this.f69561b;
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                this.f69561b = arrayList;
                arrayList.add(cArr2);
                list2 = arrayList;
            }
            list2.add(cArr);
        }
        return cArr;
    }

    private final char[] b(int i10) {
        List list = this.f69561b;
        if (list != null) {
            char[] cArr = this.f69562c;
            Intrinsics.checkNotNull(cArr);
            return (char[]) list.get(i10 / cArr.length);
        }
        if (i10 >= 2048) {
            i(i10);
            throw new KotlinNothingValueException();
        }
        char[] cArr2 = this.f69562c;
        if (cArr2 != null) {
            return cArr2;
        }
        i(i10);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence c(int i10, int i11) {
        if (i10 == i11) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(i11 - i10);
        for (int i12 = i10 - (i10 % 2048); i12 < i11; i12 += 2048) {
            char[] cArrB = b(i12);
            int iMin = Math.min(i11 - i12, 2048);
            for (int iMax = Math.max(0, i10 - i12); iMax < iMin; iMax++) {
                sb2.append(cArrB[iMax]);
            }
        }
        return sb2;
    }

    private final int d() {
        char[] cArr = this.f69562c;
        Intrinsics.checkNotNull(cArr);
        return cArr.length - this.f69565g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final char e(int i10) {
        char[] cArrB = b(i10);
        char[] cArr = this.f69562c;
        Intrinsics.checkNotNull(cArr);
        return cArrB[i10 % cArr.length];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f(int i10, int i11) {
        int iE = 0;
        while (i10 < i11) {
            iE = (iE * 31) + e(i10);
            i10++;
        }
        return iE;
    }

    private final char[] g() {
        if (this.f69565g == 0) {
            return a();
        }
        char[] cArr = this.f69562c;
        Intrinsics.checkNotNull(cArr);
        return cArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h(int i10, CharSequence charSequence, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            if (e(i10 + i13) != charSequence.charAt(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    private final Void i(int i10) {
        if (this.f69564f) {
            throw new IllegalStateException("Buffer is already released");
        }
        throw new IndexOutOfBoundsException(i10 + " is not in range [0; " + d() + ')');
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(char c10) {
        char[] cArrG = g();
        char[] cArr = this.f69562c;
        Intrinsics.checkNotNull(cArr);
        int length = cArr.length;
        int i10 = this.f69565g;
        cArrG[length - i10] = c10;
        this.f69563e = null;
        this.f69565g = i10 - 1;
        this.f69566h = length() + 1;
        return this;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof CharSequence)) {
            return false;
        }
        CharSequence charSequence = (CharSequence) obj;
        if (length() != charSequence.length()) {
            return false;
        }
        return h(0, charSequence, 0, length());
    }

    public char get(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("index is negative: " + i10).toString());
        }
        if (i10 < length()) {
            return e(i10);
        }
        throw new IllegalArgumentException(("index " + i10 + " is not in range [0, " + length() + ')').toString());
    }

    public int getLength() {
        return this.f69566h;
    }

    @NotNull
    public final ObjectPool getPool() {
        return this.f69560a;
    }

    public int hashCode() {
        String str = this.f69563e;
        return str != null ? str.hashCode() : f(0, length());
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final void release() {
        List list = this.f69561b;
        if (list != null) {
            this.f69562c = null;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f69560a.recycle(list.get(i10));
            }
        } else {
            char[] cArr = this.f69562c;
            if (cArr != null) {
                this.f69560a.recycle(cArr);
            }
            this.f69562c = null;
        }
        this.f69564f = true;
        this.f69561b = null;
        this.f69563e = null;
        this.f69566h = 0;
        this.f69565g = 0;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int i10, int i11) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("startIndex (" + i10 + ") should be less or equal to endIndex (" + i11 + ')').toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex is negative: " + i10).toString());
        }
        if (i11 <= length()) {
            return new a(i10, i11);
        }
        throw new IllegalArgumentException(("endIndex (" + i11 + ") is greater than length (" + length() + ')').toString());
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        String str = this.f69563e;
        if (str != null) {
            return str;
        }
        String string = c(0, length()).toString();
        this.f69563e = string;
        return string;
    }

    public CharArrayBuilder(@NotNull ObjectPool pool) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.f69560a = pool;
    }

    public /* synthetic */ CharArrayBuilder(ObjectPool objectPool, int i10, l lVar) {
        this((i10 & 1) != 0 ? CharArrayPoolKt.getCharArrayPool() : objectPool);
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(@Nullable CharSequence charSequence, int i10, int i11) {
        if (charSequence == null) {
            return this;
        }
        int i12 = i10;
        while (i12 < i11) {
            char[] cArrG = g();
            int length = cArrG.length;
            int i13 = this.f69565g;
            int i14 = length - i13;
            int iMin = Math.min(i11 - i12, i13);
            for (int i15 = 0; i15 < iMin; i15++) {
                cArrG[i14 + i15] = charSequence.charAt(i12 + i15);
            }
            i12 += iMin;
            this.f69565g -= iMin;
        }
        this.f69563e = null;
        this.f69566h = length() + (i11 - i10);
        return this;
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(@Nullable CharSequence charSequence) {
        return charSequence == null ? this : append(charSequence, 0, charSequence.length());
    }
}
