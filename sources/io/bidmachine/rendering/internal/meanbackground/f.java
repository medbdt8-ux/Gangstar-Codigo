package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.view.View;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    Object a(CoroutineContext coroutineContext, View view, jc.c cVar);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f64103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f64104b;

        public a(Object obj, Bitmap bitmap) {
            this.f64103a = obj;
            this.f64104b = bitmap;
        }

        public final Bitmap a() {
            return this.f64104b;
        }

        public final Object b() {
            return this.f64103a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f64103a, aVar.f64103a) && Intrinsics.areEqual(this.f64104b, aVar.f64104b);
        }

        public int hashCode() {
            Object obj = this.f64103a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Bitmap bitmap = this.f64104b;
            return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
        }

        public String toString() {
            return "CollectResult(result=" + this.f64103a + ", bitmapToRecycle=" + this.f64104b + ')';
        }

        public /* synthetic */ a(Object obj, Bitmap bitmap, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : bitmap);
        }
    }
}
