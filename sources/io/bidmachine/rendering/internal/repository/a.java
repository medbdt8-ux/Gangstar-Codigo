package io.bidmachine.rendering.internal.repository;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import io.bidmachine.rendering.a;
import io.bidmachine.rendering.model.Base64MediaSource;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.MediaSource;
import io.bidmachine.rendering.model.UrlMediaSource;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.util.ImageUtils;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.Utils;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements io.bidmachine.rendering.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f64246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.s f64247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.g f64248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f64249d;

    static final class A extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64250a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f64252c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        A(Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64252c = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((A) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new A(this.f64252c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64250a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManagerE = a.this.e();
            if (mediaFileCacheManagerE != null) {
                mediaFileCacheManagerE.unholdMediaFiles(this.f64252c);
            }
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0885a implements NetworkRequest.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0862a f64253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlinx.coroutines.s f64254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.rendering.internal.g f64255c;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a$a, reason: collision with other inner class name */
        static final class C0886a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64256a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Error f64258c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0886a(Error error, jc.c cVar) {
                super(2, cVar);
                this.f64258c = error;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((C0886a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return AbstractC0885a.this.new C0886a(this.f64258c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f64256a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AbstractC0885a.this.f64253a.onError(this.f64258c);
                return kotlin.m.f77947a;
            }
        }

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a$b */
        static final class b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64259a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f64261c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, jc.c cVar) {
                super(2, cVar);
                this.f64261c = obj;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return AbstractC0885a.this.new b(this.f64261c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f64259a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AbstractC0885a.this.f64253a.onSuccess(this.f64261c);
                return kotlin.m.f77947a;
            }
        }

        public AbstractC0885a(a.InterfaceC0862a resultCallback, kotlinx.coroutines.s coroutineScope, io.bidmachine.rendering.internal.g coroutineDispatchers) {
            Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
            this.f64253a = resultCallback;
            this.f64254b = coroutineScope;
            this.f64255c = coroutineDispatchers;
        }

        public abstract Error a();

        @Override // io.bidmachine.rendering.utils.NetworkRequest.d
        public void onError(Error error) {
            Intrinsics.checkNotNullParameter(error, "error");
            BuildersKt__Builders_commonKt.launch$default(this.f64254b, this.f64255c.d(), null, new C0886a(error, null), 2, null);
        }

        @Override // io.bidmachine.rendering.utils.NetworkRequest.d
        public void onSuccess(Object obj) {
            if (obj != null) {
                BuildersKt__Builders_commonKt.launch$default(this.f64254b, this.f64255c.d(), null, new b(obj, null), 2, null);
            } else {
                onError(a());
            }
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64262a;

        static {
            int[] iArr = new int[MediaSource.DeliveryType.values().length];
            try {
                iArr[MediaSource.DeliveryType.PRELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaSource.DeliveryType.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f64262a = iArr;
        }
    }

    static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Error f64265c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a.InterfaceC0862a interfaceC0862a, Error error, jc.c cVar) {
            super(2, cVar);
            this.f64264b = interfaceC0862a;
            this.f64265c = error;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new c(this.f64264b, this.f64265c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64263a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f64264b.onError(this.f64265c);
            return kotlin.m.f77947a;
        }
    }

    static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f64268c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a.InterfaceC0862a interfaceC0862a, Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64267b = interfaceC0862a;
            this.f64268c = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new d(this.f64267b, this.f64268c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64266a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f64267b.onSuccess(this.f64268c);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64269a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MediaSource f64271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64273e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(MediaSource mediaSource, Object obj, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
            super(2, cVar);
            this.f64271c = mediaSource;
            this.f64272d = obj;
            this.f64273e = interfaceC0862a;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new e(this.f64271c, this.f64272d, this.f64273e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo8012getImage0E7RQCE;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64269a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.f64271c;
                Object obj2 = this.f64272d;
                this.f64269a = 1;
                objMo8012getImage0E7RQCE = aVar.mo8012getImage0E7RQCE(mediaSource, obj2, this);
                if (objMo8012getImage0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
                objMo8012getImage0E7RQCE = ((Result) obj).m8239unboximpl();
            }
            Bitmap bitmap = (Bitmap) (Result.m8236isFailureimpl(objMo8012getImage0E7RQCE) ? null : objMo8012getImage0E7RQCE);
            if (bitmap != null) {
                a aVar2 = a.this;
                a.InterfaceC0862a interfaceC0862a = this.f64273e;
                this.f64269a = 2;
                if (aVar2.d(interfaceC0862a, bitmap, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                a aVar3 = a.this;
                a.InterfaceC0862a interfaceC0862a2 = this.f64273e;
                Error.a aVar4 = Error.f64553b;
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objMo8012getImage0E7RQCE);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = a.this.b();
                }
                Error errorCreate = aVar4.create(thM8234exceptionOrNullimpl);
                this.f64269a = 3;
                if (aVar3.c(interfaceC0862a2, errorCreate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64274a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64276c;

        f(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64274a = obj;
            this.f64276c |= Integer.MIN_VALUE;
            Object objMo8012getImage0E7RQCE = a.this.mo8012getImage0E7RQCE(null, null, this);
            return objMo8012getImage0E7RQCE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objMo8012getImage0E7RQCE : Result.m8230boximpl(objMo8012getImage0E7RQCE);
        }
    }

    static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MediaSource f64278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f64279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64280d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(MediaSource mediaSource, a aVar, Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64278b = mediaSource;
            this.f64279c = aVar;
            this.f64280d = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new g(this.f64278b, this.f64279c, this.f64280d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64277a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BitmapFactory.Options optionsCreateDefaultBitmapFactoryOptions = ImageUtils.createDefaultBitmapFactoryOptions();
                optionsCreateDefaultBitmapFactoryOptions.inJustDecodeBounds = false;
                MediaSource mediaSource = this.f64278b;
                if (mediaSource instanceof UrlMediaSource) {
                    Object obj2 = this.f64280d;
                    this.f64277a = 1;
                    objA = this.f64279c.a((UrlMediaSource) mediaSource, obj2, optionsCreateDefaultBitmapFactoryOptions, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (!(mediaSource instanceof Base64MediaSource)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f64277a = 2;
                    objA = this.f64279c.a((Base64MediaSource) mediaSource, optionsCreateDefaultBitmapFactoryOptions, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).m8239unboximpl();
            }
            return Result.m8230boximpl(objA);
        }
    }

    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64281a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64283c;

        h(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64281a = obj;
            this.f64283c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class i extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64284a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UrlMediaSource f64286c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(UrlMediaSource urlMediaSource, jc.c cVar) {
            super(2, cVar);
            this.f64286c = urlMediaSource;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new i(this.f64286c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8018getMediaFilegIAlus;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64284a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManagerE = a.this.e();
                if (mediaFileCacheManagerE == null) {
                    Result.a aVar = Result.f77513a;
                    objM8018getMediaFilegIAlus = Result.m8231constructorimpl(ResultKt.createFailure(new IllegalStateException("`MediaFileCacheManager` not found, check initialization")));
                } else {
                    List<String> urls = this.f64286c.getUrls();
                    this.f64284a = 1;
                    objM8018getMediaFilegIAlus = mediaFileCacheManagerE.m8018getMediaFilegIAlus(urls, this);
                    if (objM8018getMediaFilegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8018getMediaFilegIAlus = ((Result) obj).m8239unboximpl();
            }
            return Result.m8230boximpl(objM8018getMediaFilegIAlus);
        }
    }

    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64287a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64289c;

        j(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64287a = obj;
            this.f64289c |= Integer.MIN_VALUE;
            Object objA = a.this.a((Base64MediaSource) null, (BitmapFactory.Options) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class k extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64290a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Base64MediaSource f64292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ BitmapFactory.Options f64293d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Base64MediaSource base64MediaSource, BitmapFactory.Options options, jc.c cVar) {
            super(2, cVar);
            this.f64292c = base64MediaSource;
            this.f64293d = options;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((k) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new k(this.f64292c, this.f64293d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8231constructorimpl;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f64290a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmapA = a.this.a(this.f64292c.getBase64(), this.f64293d);
            if (bitmapA != null) {
                objM8231constructorimpl = Result.m8231constructorimpl(bitmapA);
            } else {
                Result.a aVar = Result.f77513a;
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Can't decode image from base64")));
            }
            return Result.m8230boximpl(objM8231constructorimpl);
        }
    }

    static final class l extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64294a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64296c;

        l(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64294a = obj;
            this.f64296c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, (Object) null, (BitmapFactory.Options) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class m extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f64298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64299c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ UrlMediaSource f64301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f64302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ BitmapFactory.Options f64303g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$m$a, reason: collision with other inner class name */
        static final class C0887a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f64304a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ File f64305b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ BitmapFactory.Options f64306c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0887a(File file, BitmapFactory.Options options, jc.c cVar) {
                super(2, cVar);
                this.f64305b = file;
                this.f64306c = options;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
                return ((C0887a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c create(Object obj, jc.c cVar) {
                return new C0887a(this.f64305b, this.f64306c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f64304a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                File file = this.f64305b;
                if (file != null) {
                    return ImageUtilsKt.decodeToBitmapSafely(file, this.f64306c);
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(UrlMediaSource urlMediaSource, Object obj, BitmapFactory.Options options, jc.c cVar) {
            super(2, cVar);
            this.f64301e = urlMediaSource;
            this.f64302f = obj;
            this.f64303g = options;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((m) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new m(this.f64301e, this.f64302f, this.f64303g, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r7.f64299c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                java.lang.Object r0 = r7.f64298b
                java.io.File r0 = (java.io.File) r0
                java.lang.Object r1 = r7.f64297a
                kotlin.ResultKt.throwOnFailure(r8)
                goto L67
            L18:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L20:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.Result r8 = (kotlin.Result) r8
                java.lang.Object r8 = r8.m8239unboximpl()
            L29:
                r1 = r8
                goto L3b
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                io.bidmachine.rendering.internal.repository.a r8 = io.bidmachine.rendering.internal.repository.a.this
                io.bidmachine.rendering.model.UrlMediaSource r1 = r7.f64301e
                r7.f64299c = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L29
                return r0
            L3b:
                boolean r8 = kotlin.Result.m8236isFailureimpl(r1)
                r3 = 0
                if (r8 == 0) goto L44
                r8 = r3
                goto L45
            L44:
                r8 = r1
            L45:
                java.io.File r8 = (java.io.File) r8
                io.bidmachine.rendering.internal.repository.a r4 = io.bidmachine.rendering.internal.repository.a.this
                io.bidmachine.rendering.internal.g r4 = io.bidmachine.rendering.internal.repository.a.b(r4)
                kotlinx.coroutines.CoroutineDispatcher r4 = r4.b()
                io.bidmachine.rendering.internal.repository.a$m$a r5 = new io.bidmachine.rendering.internal.repository.a$m$a
                android.graphics.BitmapFactory$Options r6 = r7.f64303g
                r5.<init>(r8, r6, r3)
                r7.f64297a = r1
                r7.f64298b = r8
                r7.f64299c = r2
                java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r7)
                if (r2 != r0) goto L65
                return r0
            L65:
                r0 = r8
                r8 = r2
            L67:
                android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
                if (r0 == 0) goto L7f
                if (r8 == 0) goto L7f
                io.bidmachine.rendering.internal.repository.a r1 = io.bidmachine.rendering.internal.repository.a.this
                io.bidmachine.util.cache.MediaFileCacheManager r1 = io.bidmachine.rendering.internal.repository.a.c(r1)
                if (r1 == 0) goto L7a
                java.lang.Object r2 = r7.f64302f
                r1.holdMediaFile(r0, r2)
            L7a:
                java.lang.Object r8 = kotlin.Result.m8231constructorimpl(r8)
                goto L93
            L7f:
                java.lang.Throwable r8 = kotlin.Result.m8234exceptionOrNullimpl(r1)
                if (r8 != 0) goto L8b
                io.bidmachine.rendering.internal.repository.a r8 = io.bidmachine.rendering.internal.repository.a.this
                java.lang.Exception r8 = io.bidmachine.rendering.internal.repository.a.a(r8)
            L8b:
                java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
                java.lang.Object r8 = kotlin.Result.m8231constructorimpl(r8)
            L93:
                kotlin.Result r8 = kotlin.Result.m8230boximpl(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class n extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64307a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UrlMediaSource f64309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64310d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64311e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(UrlMediaSource urlMediaSource, Object obj, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
            super(2, cVar);
            this.f64309c = urlMediaSource;
            this.f64310d = obj;
            this.f64311e = interfaceC0862a;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((n) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new n(this.f64309c, this.f64310d, this.f64311e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo8013getImageUri0E7RQCE;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64307a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                UrlMediaSource urlMediaSource = this.f64309c;
                Object obj2 = this.f64310d;
                this.f64307a = 1;
                objMo8013getImageUri0E7RQCE = aVar.mo8013getImageUri0E7RQCE(urlMediaSource, obj2, this);
                if (objMo8013getImageUri0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
                objMo8013getImageUri0E7RQCE = ((Result) obj).m8239unboximpl();
            }
            Uri uri = (Uri) (Result.m8236isFailureimpl(objMo8013getImageUri0E7RQCE) ? null : objMo8013getImageUri0E7RQCE);
            if (uri != null) {
                a aVar2 = a.this;
                a.InterfaceC0862a interfaceC0862a = this.f64311e;
                this.f64307a = 2;
                if (aVar2.d(interfaceC0862a, uri, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                a aVar3 = a.this;
                a.InterfaceC0862a interfaceC0862a2 = this.f64311e;
                Error.a aVar4 = Error.f64553b;
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objMo8013getImageUri0E7RQCE);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = a.this.b();
                }
                Error errorCreate = aVar4.create(thM8234exceptionOrNullimpl);
                this.f64307a = 3;
                if (aVar3.c(interfaceC0862a2, errorCreate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class o extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64312a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64314c;

        o(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64312a = obj;
            this.f64314c |= Integer.MIN_VALUE;
            Object objMo8013getImageUri0E7RQCE = a.this.mo8013getImageUri0E7RQCE(null, null, this);
            return objMo8013getImageUri0E7RQCE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objMo8013getImageUri0E7RQCE : Result.m8230boximpl(objMo8013getImageUri0E7RQCE);
        }
    }

    static final class p extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64315a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UrlMediaSource f64317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64318d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(UrlMediaSource urlMediaSource, Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64317c = urlMediaSource;
            this.f64318d = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((p) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new p(this.f64317c, this.f64318d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objM8231constructorimpl;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64315a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                UrlMediaSource urlMediaSource = this.f64317c;
                this.f64315a = 1;
                objA = aVar.a(urlMediaSource, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = ((Result) obj).m8239unboximpl();
            }
            File file = (File) (Result.m8236isFailureimpl(objA) ? null : objA);
            if (file != null) {
                MediaFileCacheManager mediaFileCacheManagerE = a.this.e();
                if (mediaFileCacheManagerE != null) {
                    mediaFileCacheManagerE.holdMediaFile(file, this.f64318d);
                }
                objM8231constructorimpl = Result.m8231constructorimpl(FileUtilsKt.toUri(file));
            } else {
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = a.this.b();
                }
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
            }
            return Result.m8230boximpl(objM8231constructorimpl);
        }
    }

    static final class q extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64319a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MediaSource f64321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64322d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(MediaSource mediaSource, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
            super(2, cVar);
            this.f64321c = mediaSource;
            this.f64322d = interfaceC0862a;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((q) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new q(this.f64321c, this.f64322d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64319a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.f64321c;
                a.InterfaceC0862a interfaceC0862a = this.f64322d;
                this.f64319a = 1;
                if (aVar.a(mediaSource, interfaceC0862a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    static final class r extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MediaSource f64324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f64325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64326d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(MediaSource mediaSource, a aVar, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
            super(2, cVar);
            this.f64324b = mediaSource;
            this.f64325c = aVar;
            this.f64326d = interfaceC0862a;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((r) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new r(this.f64324b, this.f64325c, this.f64326d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64323a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaSource mediaSource = this.f64324b;
                if (mediaSource instanceof UrlMediaSource) {
                    this.f64325c.a((String) b0.first((List) ((UrlMediaSource) mediaSource).getUrls()), new NetworkRequest.g(), this.f64326d, new Error("Uri is null"));
                } else if (mediaSource instanceof Base64MediaSource) {
                    String strDecodeBase64ToString$default = Utils.decodeBase64ToString$default(((Base64MediaSource) mediaSource).getBase64(), 0, 2, (Object) null);
                    if (strDecodeBase64ToString$default != null) {
                        a aVar = this.f64325c;
                        a.InterfaceC0862a interfaceC0862a = this.f64326d;
                        this.f64323a = 1;
                        if (aVar.d(interfaceC0862a, strDecodeBase64ToString$default, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        a aVar2 = this.f64325c;
                        a.InterfaceC0862a interfaceC0862a2 = this.f64326d;
                        Error error = new Error("Can't decode string from base64");
                        this.f64323a = 2;
                        if (aVar2.c(interfaceC0862a2, error, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    static final class s extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64327a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MediaSource f64329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0862a f64331e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(MediaSource mediaSource, Object obj, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
            super(2, cVar);
            this.f64329c = mediaSource;
            this.f64330d = obj;
            this.f64331e = interfaceC0862a;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((s) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new s(this.f64329c, this.f64330d, this.f64331e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo8014getVideo0E7RQCE;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64327a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                MediaSource mediaSource = this.f64329c;
                Object obj2 = this.f64330d;
                this.f64327a = 1;
                objMo8014getVideo0E7RQCE = aVar.mo8014getVideo0E7RQCE(mediaSource, obj2, this);
                if (objMo8014getVideo0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
                objMo8014getVideo0E7RQCE = ((Result) obj).m8239unboximpl();
            }
            Uri uri = (Uri) (Result.m8236isFailureimpl(objMo8014getVideo0E7RQCE) ? null : objMo8014getVideo0E7RQCE);
            if (uri != null) {
                a aVar2 = a.this;
                a.InterfaceC0862a interfaceC0862a = this.f64331e;
                this.f64327a = 2;
                if (aVar2.d(interfaceC0862a, uri, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                a aVar3 = a.this;
                a.InterfaceC0862a interfaceC0862a2 = this.f64331e;
                Error.a aVar4 = Error.f64553b;
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objMo8014getVideo0E7RQCE);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = a.this.b();
                }
                Error errorCreate = aVar4.create(thM8234exceptionOrNullimpl);
                this.f64327a = 3;
                if (aVar3.c(interfaceC0862a2, errorCreate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    static final class t extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64332a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64334c;

        t(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64332a = obj;
            this.f64334c |= Integer.MIN_VALUE;
            Object objMo8014getVideo0E7RQCE = a.this.mo8014getVideo0E7RQCE(null, null, this);
            return objMo8014getVideo0E7RQCE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objMo8014getVideo0E7RQCE : Result.m8230boximpl(objMo8014getVideo0E7RQCE);
        }
    }

    static final class u extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MediaSource f64336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f64337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f64338d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(MediaSource mediaSource, a aVar, Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64336b = mediaSource;
            this.f64337c = aVar;
            this.f64338d = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((u) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return new u(this.f64336b, this.f64337c, this.f64338d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8231constructorimpl;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64335a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaSource mediaSource = this.f64336b;
                if (mediaSource instanceof UrlMediaSource) {
                    Object obj2 = this.f64338d;
                    this.f64335a = 1;
                    objM8231constructorimpl = this.f64337c.a((UrlMediaSource) mediaSource, obj2, this);
                    if (objM8231constructorimpl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Result.a aVar = Result.f77513a;
                    objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Unsupported media source type: " + this.f64336b)));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8231constructorimpl = ((Result) obj).m8239unboximpl();
            }
            return Result.m8230boximpl(objM8231constructorimpl);
        }
    }

    static final class v extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64339a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64341c;

        v(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64339a = obj;
            this.f64341c |= Integer.MIN_VALUE;
            Object objA = a.this.a((List) null, (Object) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class w extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f64342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f64343b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f64345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f64346e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(List list, Object obj, jc.c cVar) {
            super(2, cVar);
            this.f64345d = list;
            this.f64346e = obj;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c cVar) {
            return ((w) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            return a.this.new w(this.f64345d, this.f64346e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MediaFileCacheManager mediaFileCacheManager;
            Object objM8239unboximpl;
            Object objM8231constructorimpl;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f64343b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MediaFileCacheManager mediaFileCacheManagerE = a.this.e();
                if (mediaFileCacheManagerE == null) {
                    Result.a aVar = Result.f77513a;
                    return Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(new Exception("`MediaFileCacheManager` not found, check initialization"))));
                }
                List<String> list = this.f64345d;
                this.f64342a = mediaFileCacheManagerE;
                this.f64343b = 1;
                Object objM8018getMediaFilegIAlus = mediaFileCacheManagerE.m8018getMediaFilegIAlus(list, this);
                if (objM8018getMediaFilegIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mediaFileCacheManager = mediaFileCacheManagerE;
                objM8239unboximpl = objM8018getMediaFilegIAlus;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaFileCacheManager = (MediaFileCacheManager) this.f64342a;
                ResultKt.throwOnFailure(obj);
                objM8239unboximpl = ((Result) obj).m8239unboximpl();
            }
            File file = (File) (Result.m8236isFailureimpl(objM8239unboximpl) ? null : objM8239unboximpl);
            Uri uriSafely = file != null ? FileUtilsKt.toUriSafely(file) : null;
            if (uriSafely != null) {
                mediaFileCacheManager.holdMediaFile(file, this.f64346e);
                objM8231constructorimpl = Result.m8231constructorimpl(uriSafely);
            } else {
                Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8239unboximpl);
                if (thM8234exceptionOrNullimpl == null) {
                    thM8234exceptionOrNullimpl = a.this.b();
                }
                objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
            }
            return Result.m8230boximpl(objM8231constructorimpl);
        }
    }

    static final class x extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f64347a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f64349c;

        x(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f64347a = obj;
            this.f64349c |= Integer.MIN_VALUE;
            Object objA = a.this.a((UrlMediaSource) null, (Object) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    static final class y extends Lambda implements oc.a {
        y() {
            super(0);
        }

        @Override // oc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MediaFileCacheManager invoke() {
            return (MediaFileCacheManager) a.this.f64246a.invoke();
        }
    }

    public static final class z extends AbstractC0885a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Error f64351d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(a.InterfaceC0862a interfaceC0862a, Error error, kotlinx.coroutines.s sVar, io.bidmachine.rendering.internal.g gVar) {
            super(interfaceC0862a, sVar, gVar);
            this.f64351d = error;
        }

        @Override // io.bidmachine.rendering.internal.repository.a.AbstractC0885a
        public Error a() {
            return this.f64351d;
        }
    }

    public a(oc.a mediaFileCacheManagerProvider, kotlinx.coroutines.s coroutineScope, io.bidmachine.rendering.internal.g coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(mediaFileCacheManagerProvider, "mediaFileCacheManagerProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f64246a = mediaFileCacheManagerProvider;
        this.f64247b = coroutineScope;
        this.f64248c = coroutineDispatchers;
        this.f64249d = kotlin.g.lazy(new y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileCacheManager e() {
        return (MediaFileCacheManager) this.f64249d.getValue();
    }

    @Override // io.bidmachine.rendering.a
    public void getImage(MediaSource mediaSource, Object mediaSourceHolder, a.InterfaceC0862a resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.f64247b, null, null, new e(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.a
    /* JADX INFO: renamed from: getImage-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8012getImage0E7RQCE(io.bidmachine.rendering.model.MediaSource r6, java.lang.Object r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.rendering.internal.repository.a.f
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.rendering.internal.repository.a$f r0 = (io.bidmachine.rendering.internal.repository.a.f) r0
            int r1 = r0.f64276c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64276c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$f r0 = new io.bidmachine.rendering.internal.repository.a$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f64274a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64276c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.rendering.internal.g r8 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.c()
            io.bidmachine.rendering.internal.repository.a$g r2 = new io.bidmachine.rendering.internal.repository.a$g
            r4 = 0
            r2.<init>(r6, r5, r7, r4)
            r0.f64276c = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.mo8012getImage0E7RQCE(io.bidmachine.rendering.model.MediaSource, java.lang.Object, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.a
    public void getImageUri(UrlMediaSource mediaSource, Object mediaSourceHolder, a.InterfaceC0862a resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.f64247b, null, null, new n(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.a
    /* JADX INFO: renamed from: getImageUri-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8013getImageUri0E7RQCE(io.bidmachine.rendering.model.UrlMediaSource r6, java.lang.Object r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.rendering.internal.repository.a.o
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.rendering.internal.repository.a$o r0 = (io.bidmachine.rendering.internal.repository.a.o) r0
            int r1 = r0.f64314c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64314c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$o r0 = new io.bidmachine.rendering.internal.repository.a$o
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f64312a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64314c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.rendering.internal.g r8 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.c()
            io.bidmachine.rendering.internal.repository.a$p r2 = new io.bidmachine.rendering.internal.repository.a$p
            r4 = 0
            r2.<init>(r6, r7, r4)
            r0.f64314c = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.mo8013getImageUri0E7RQCE(io.bidmachine.rendering.model.UrlMediaSource, java.lang.Object, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.a
    public void getString(MediaSource mediaSource, Object mediaSourceHolder, a.InterfaceC0862a resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.f64247b, null, null, new q(mediaSource, resultCallback, null), 3, null);
    }

    @Override // io.bidmachine.rendering.a
    public void getVideo(MediaSource mediaSource, Object mediaSourceHolder, a.InterfaceC0862a resultCallback) {
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        BuildersKt__Builders_commonKt.launch$default(this.f64247b, null, null, new s(mediaSource, mediaSourceHolder, resultCallback, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.a
    /* JADX INFO: renamed from: getVideo-0E7RQCE */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8014getVideo0E7RQCE(io.bidmachine.rendering.model.MediaSource r6, java.lang.Object r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.rendering.internal.repository.a.t
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.rendering.internal.repository.a$t r0 = (io.bidmachine.rendering.internal.repository.a.t) r0
            int r1 = r0.f64334c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64334c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$t r0 = new io.bidmachine.rendering.internal.repository.a$t
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f64332a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64334c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.rendering.internal.g r8 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.c()
            io.bidmachine.rendering.internal.repository.a$u r2 = new io.bidmachine.rendering.internal.repository.a$u
            r4 = 0
            r2.<init>(r6, r5, r7, r4)
            r0.f64334c = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.mo8014getVideo0E7RQCE(io.bidmachine.rendering.model.MediaSource, java.lang.Object, jc.c):java.lang.Object");
    }

    @Override // io.bidmachine.rendering.a
    public void unholdMediaFiles(Object mediaSourceHolder) {
        Intrinsics.checkNotNullParameter(mediaSourceHolder, "mediaSourceHolder");
        BuildersKt__Builders_commonKt.launch$default(this.f64247b, null, null, new A(mediaSourceHolder, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Exception b() {
        return new Exception("Unknown error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(a.InterfaceC0862a interfaceC0862a, Error error, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f64248c.d(), new c(interfaceC0862a, error, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d(a.InterfaceC0862a interfaceC0862a, Object obj, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f64248c.d(), new d(interfaceC0862a, obj, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.rendering.model.UrlMediaSource r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.bidmachine.rendering.internal.repository.a.h
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.rendering.internal.repository.a$h r0 = (io.bidmachine.rendering.internal.repository.a.h) r0
            int r1 = r0.f64283c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64283c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$h r0 = new io.bidmachine.rendering.internal.repository.a$h
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f64281a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64283c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            io.bidmachine.rendering.internal.g r7 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r7 = r7.c()
            io.bidmachine.rendering.internal.repository.a$i r2 = new io.bidmachine.rendering.internal.repository.a$i
            r4 = 0
            r2.<init>(r6, r4)
            r0.f64283c = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r6 = r7.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.a(io.bidmachine.rendering.model.UrlMediaSource, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.rendering.model.UrlMediaSource r11, java.lang.Object r12, android.graphics.BitmapFactory.Options r13, jc.c r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof io.bidmachine.rendering.internal.repository.a.l
            if (r0 == 0) goto L13
            r0 = r14
            io.bidmachine.rendering.internal.repository.a$l r0 = (io.bidmachine.rendering.internal.repository.a.l) r0
            int r1 = r0.f64296c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64296c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$l r0 = new io.bidmachine.rendering.internal.repository.a$l
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f64294a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64296c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4e
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r14)
            io.bidmachine.rendering.internal.g r14 = r10.f64248c
            kotlinx.coroutines.CoroutineDispatcher r14 = r14.c()
            io.bidmachine.rendering.internal.repository.a$m r2 = new io.bidmachine.rendering.internal.repository.a$m
            r9 = 0
            r4 = r2
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.f64296c = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r2, r0)
            if (r14 != r1) goto L4e
            return r1
        L4e:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r11 = r14.m8239unboximpl()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.a(io.bidmachine.rendering.model.UrlMediaSource, java.lang.Object, android.graphics.BitmapFactory$Options, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.rendering.model.Base64MediaSource r6, android.graphics.BitmapFactory.Options r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.rendering.internal.repository.a.j
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.rendering.internal.repository.a$j r0 = (io.bidmachine.rendering.internal.repository.a.j) r0
            int r1 = r0.f64289c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64289c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$j r0 = new io.bidmachine.rendering.internal.repository.a$j
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f64287a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64289c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.rendering.internal.g r8 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.b()
            io.bidmachine.rendering.internal.repository.a$k r2 = new io.bidmachine.rendering.internal.repository.a$k
            r4 = 0
            r2.<init>(r6, r7, r4)
            r0.f64289c = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.a(io.bidmachine.rendering.model.Base64MediaSource, android.graphics.BitmapFactory$Options, jc.c):java.lang.Object");
    }

    public final Bitmap a(String base64, BitmapFactory.Options options) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        Intrinsics.checkNotNullParameter(options, "options");
        byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(base64, 0, 1, (Object) null);
        if (bArrDecodeBase64$default != null) {
            return ImageUtils.decodeBytesToBitmapSafely(bArrDecodeBase64$default, options);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(io.bidmachine.rendering.model.UrlMediaSource r5, java.lang.Object r6, jc.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof io.bidmachine.rendering.internal.repository.a.x
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.rendering.internal.repository.a$x r0 = (io.bidmachine.rendering.internal.repository.a.x) r0
            int r1 = r0.f64349c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64349c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$x r0 = new io.bidmachine.rendering.internal.repository.a$x
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f64347a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64349c
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.m8239unboximpl()
            goto L69
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.List r7 = r5.getUrls()
            io.bidmachine.rendering.model.MediaSource$DeliveryType r5 = r5.getDeliveryType()
            int[] r2 = io.bidmachine.rendering.internal.repository.a.b.f64262a
            int r5 = r5.ordinal()
            r5 = r2[r5]
            if (r5 == r3) goto L60
            r6 = 2
            if (r5 != r6) goto L5a
            java.lang.Object r5 = kotlin.collections.b0.first(r7)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r4.a(r5)
            return r5
        L5a:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L60:
            r0.f64349c = r3
            java.lang.Object r5 = r4.a(r7, r6, r0)
            if (r5 != r1) goto L69
            return r1
        L69:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.a(io.bidmachine.rendering.model.UrlMediaSource, java.lang.Object, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r6, java.lang.Object r7, jc.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.rendering.internal.repository.a.v
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.rendering.internal.repository.a$v r0 = (io.bidmachine.rendering.internal.repository.a.v) r0
            int r1 = r0.f64341c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64341c = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.repository.a$v r0 = new io.bidmachine.rendering.internal.repository.a$v
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f64339a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f64341c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.rendering.internal.g r8 = r5.f64248c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.c()
            io.bidmachine.rendering.internal.repository.a$w r2 = new io.bidmachine.rendering.internal.repository.a$w
            r4 = 0
            r2.<init>(r6, r7, r4)
            r0.f64341c = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.a(java.util.List, java.lang.Object, jc.c):java.lang.Object");
    }

    public final Object a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.a aVar = Result.f77513a;
            Uri validUri = Utils.getValidUri(url);
            if (validUri != null) {
                return Result.m8231constructorimpl(validUri);
            }
            throw new Exception("Can't parse video stream url - " + url);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object a(MediaSource mediaSource, a.InterfaceC0862a interfaceC0862a, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f64248c.c(), new r(mediaSource, this, interfaceC0862a, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public final void a(String url, NetworkRequest.e processor, a.InterfaceC0862a resultCallback, Error error) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Intrinsics.checkNotNullParameter(error, "error");
        new NetworkRequest.a(url, NetworkRequest.Method.Get).setResponseTransformer(processor).setListener(new z(resultCallback, error, this.f64247b, this.f64248c)).send();
    }
}
