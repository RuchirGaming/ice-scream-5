package com.ironsource.network;

import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ISHttpService {
    private static final String HTTP_METHOD_GET = "GET";
    private static final String HTTP_METHOD_POST = "POST";
    private static final String TAG = "ISHttpService";

    public static Response sendGETRequest(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri uriBuild = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        Request.Builder builder = new Request.Builder();
        builder.setEndpoint(uriBuild.toString()).setData(str2).setMethod("GET").addHeaders(list);
        return sendRequest(builder.build());
    }

    public static Response sendPOSTRequest(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Request.Builder builder = new Request.Builder();
        builder.setEndpoint(str).setData(str2).setMethod("POST").addHeaders(list);
        return sendRequest(builder.build());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    public static Response sendRequest(Request request) throws Exception {
        HttpURLConnection httpURLConnectionCreateConnection;
        InputStream inputStream;
        if (!areRequestParametersValid(request.endpoint, request.data)) {
            throw new InvalidParameterException("not valid params");
        }
        Response response = new Response();
        InputStream inputStream2 = null;
        inputStream2 = null;
        inputStream2 = null;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionCreateConnection = createConnection(request);
            try {
                setHeaders(httpURLConnectionCreateConnection, request.headers);
                setPostBody(httpURLConnectionCreateConnection, request);
                inputStream2 = httpURLConnectionCreateConnection.getInputStream();
                response.responseCode = httpURLConnectionCreateConnection.getResponseCode();
                if (inputStream2 != null) {
                    response.data = Utils.getBytes(inputStream2);
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (httpURLConnectionCreateConnection != null) {
                    httpURLConnectionCreateConnection.disconnect();
                }
            } catch (IOException e) {
                e = e;
                inputStream = inputStream2;
                httpURLConnection = httpURLConnectionCreateConnection;
                if (httpURLConnection != null) {
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        response.responseCode = responseCode;
                        if (responseCode >= 400) {
                            Log.d(TAG, "Failed post to " + request.endpoint + " StatusCode: " + response.responseCode);
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        InputStream inputStream3 = inputStream;
                        httpURLConnectionCreateConnection = httpURLConnection;
                        inputStream2 = inputStream3;
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (httpURLConnectionCreateConnection != null) {
                            httpURLConnectionCreateConnection.disconnect();
                        }
                        throw th;
                    }
                }
                throw e;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (httpURLConnectionCreateConnection != null) {
                    httpURLConnectionCreateConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnectionCreateConnection = null;
        }
        return response;
    }

    private static void setPostBody(HttpURLConnection httpURLConnection, Request request) throws Exception {
        if (request.allowRequestBody()) {
            byte[] bytes = request.data.getBytes(request.encoding);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            writeRequestBody(httpURLConnection, bytes);
        }
    }

    private static void setHeaders(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    private static void writeRequestBody(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean areRequestParametersValid(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    private static HttpURLConnection createConnection(Request request) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(request.endpoint).openConnection();
        httpURLConnection.setConnectTimeout(request.connectTimeOut);
        httpURLConnection.setReadTimeout(request.readTimeOut);
        httpURLConnection.setRequestMethod(request.method);
        return httpURLConnection;
    }

    public static class Request {
        private static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 15000;
        private static final String DEFAULT_ENCODING = "UTF-8";
        private static final int DEFAULT_READ_TIMEOUT_MILLIS = 15000;
        final int connectTimeOut;
        final String data;
        final String encoding;
        final String endpoint;
        ArrayList<Pair<String, String>> headers;
        final String method;
        final int readTimeOut;

        public Request(Builder builder) {
            this.endpoint = builder.endpoint;
            this.method = builder.method;
            this.data = builder.data;
            this.headers = new ArrayList<>(builder.headers);
            this.connectTimeOut = builder.connectTimeOut;
            this.readTimeOut = builder.readTimeOut;
            this.encoding = builder.encoding;
        }

        boolean allowRequestBody() {
            return "POST".equals(this.method);
        }

        static class Builder {
            String data;
            String endpoint;
            List<Pair<String, String>> headers = new ArrayList();
            String method = "POST";
            int connectTimeOut = 15000;
            int readTimeOut = 15000;
            String encoding = "UTF-8";

            Builder() {
            }

            Builder setData(String str) {
                this.data = str;
                return this;
            }

            Builder setEncoding(String str) {
                this.encoding = str;
                return this;
            }

            Builder setReadTimeOut(int i) {
                this.readTimeOut = i;
                return this;
            }

            Builder setConnectTimeOut(int i) {
                this.connectTimeOut = i;
                return this;
            }

            Builder setEndpoint(String str) {
                this.endpoint = str;
                return this;
            }

            Builder addHeader(Pair<String, String> pair) {
                this.headers.add(pair);
                return this;
            }

            Builder addHeaders(List<Pair<String, String>> list) {
                this.headers.addAll(list);
                return this;
            }

            Builder setMethod(String str) {
                this.method = str;
                return this;
            }

            Request build() {
                return new Request(this);
            }
        }
    }
}
