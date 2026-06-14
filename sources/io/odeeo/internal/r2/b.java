package io.odeeo.internal.r2;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import io.odeeo.internal.q2.f;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes10.dex */
public final class b<T> implements f<T, RequestBody> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MediaType f74803c = MediaType.get("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f74804d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gson f74805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypeAdapter<T> f74806b;

    public b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f74805a = gson;
        this.f74806b = typeAdapter;
    }

    @Override // io.odeeo.internal.q2.f
    public RequestBody convert(T t10) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter jsonWriterNewJsonWriter = this.f74805a.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), f74804d));
        this.f74806b.write(jsonWriterNewJsonWriter, t10);
        jsonWriterNewJsonWriter.close();
        return RequestBody.create(f74803c, buffer.readByteString());
    }
}
