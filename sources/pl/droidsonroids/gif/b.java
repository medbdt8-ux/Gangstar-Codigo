package pl.droidsonroids.gif;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class b extends View.BaseSavedState {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[][] f81649a;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    public void a(Drawable drawable, int i10) {
        if (this.f81649a[i10] == null || !(drawable instanceof pl.droidsonroids.gif.a)) {
            return;
        }
        ((pl.droidsonroids.gif.a) drawable).a(r3.f81631h.a(r4, r3.f81630g));
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.f81649a.length);
        for (long[] jArr : this.f81649a) {
            parcel.writeLongArray(jArr);
        }
    }

    public b(Parcelable parcelable, Drawable... drawableArr) {
        super(parcelable);
        this.f81649a = new long[drawableArr.length][];
        for (int i10 = 0; i10 < drawableArr.length; i10++) {
            Drawable drawable = drawableArr[i10];
            if (drawable instanceof pl.droidsonroids.gif.a) {
                this.f81649a[i10] = ((pl.droidsonroids.gif.a) drawable).f81631h.l();
            } else {
                this.f81649a[i10] = null;
            }
        }
    }

    public b(Parcel parcel) {
        super(parcel);
        this.f81649a = new long[parcel.readInt()][];
        int i10 = 0;
        while (true) {
            long[][] jArr = this.f81649a;
            if (i10 >= jArr.length) {
                return;
            }
            jArr[i10] = parcel.createLongArray();
            i10++;
        }
    }
}
