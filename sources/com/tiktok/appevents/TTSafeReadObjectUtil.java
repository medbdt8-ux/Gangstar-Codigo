package com.tiktok.appevents;

import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.TTCrashHandler;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class TTSafeReadObjectUtil {

    static class b extends ObjectInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f53667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f53668c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f53669e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InputStream inputStream, long j10, List list) {
            super(inputStream);
            this.f53668c = j10;
            this.f53669e = list;
            this.f53666a = 0;
            this.f53667b = enableResolveObject(true);
        }

        @Override // java.io.ObjectInputStream
        protected Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> clsResolveClass = super.resolveClass(objectStreamClass);
            if (clsResolveClass.isArray() || clsResolveClass.equals(String.class) || Number.class.isAssignableFrom(clsResolveClass) || this.f53669e.contains(clsResolveClass)) {
                return clsResolveClass;
            }
            throw new SecurityException("deserialize unauthorized " + clsResolveClass);
        }

        @Override // java.io.ObjectInputStream
        protected Object resolveObject(Object obj) {
            int i10 = this.f53666a;
            this.f53666a = i10 + 1;
            if (i10 <= this.f53668c) {
                return super.resolveObject(obj);
            }
            throw new SecurityException("too many objects from stream. Limit is " + this.f53668c);
        }
    }

    public static <T> T safeReadObjects(List<Class<?>> list, long j10, long j11, InputStream inputStream) throws IOException, ClassNotFoundException {
        a aVar = new a(inputStream, j11);
        b bVar = new b(aVar, j10, list);
        T t10 = (T) bVar.readObject();
        try {
            inputStream.close();
            aVar.close();
            bVar.close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return t10;
    }

    public static TTAppEventPersist safeReadTTAppEventPersist(InputStream inputStream) throws IOException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TTAppEventPersist.class);
        arrayList.add(ArrayList.class);
        arrayList.add(TTAppEvent.class);
        arrayList.add(Enum.class);
        arrayList.add(String.class);
        arrayList.add(Date.class);
        arrayList.add(Long.class);
        arrayList.add(TTUserInfo.class);
        arrayList.add(TTAppEvent.TTAppEventType.class);
        return (TTAppEventPersist) safeReadObjects(arrayList, Long.MAX_VALUE, Long.MAX_VALUE, inputStream);
    }

    public static TTCrashHandler.TTCrashReport safeReadTTCrashHandler(InputStream inputStream) throws IOException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(TTCrashHandler.TTCrashReport.class);
        arrayList.add(TTCrashHandler.TTCrashReport.Monitor.class);
        arrayList.add(String.class);
        arrayList.add(Long.class);
        arrayList.add(Integer.class);
        arrayList.add(ArrayList.class);
        return (TTCrashHandler.TTCrashReport) safeReadObjects(arrayList, Long.MAX_VALUE, Long.MAX_VALUE, inputStream);
    }

    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f53664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f53665b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputStream inputStream, long j10) {
            super(inputStream);
            this.f53665b = j10;
            this.f53664a = 0L;
        }

        private void d() {
            if (this.f53664a <= this.f53665b) {
                return;
            }
            throw new SecurityException("too many bytes from stream. Limit is " + this.f53665b);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i10 = super.read();
            if (i10 != -1) {
                this.f53664a++;
                d();
            }
            return i10;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = super.read(bArr, i10, i11);
            if (i12 > 0) {
                this.f53664a += (long) i12;
                d();
            }
            return i12;
        }
    }
}
