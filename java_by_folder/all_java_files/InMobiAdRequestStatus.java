package com.inmobi.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiAdRequestStatus {
    private static final String a = InMobiAdRequestStatus.class.getSimpleName();
    private StatusCode b;
    private String c;

    public enum StatusCode {
        NO_ERROR,
        NETWORK_UNREACHABLE,
        NO_FILL,
        REQUEST_INVALID,
        REQUEST_PENDING,
        REQUEST_TIMED_OUT,
        INTERNAL_ERROR,
        SERVER_ERROR,
        AD_ACTIVE,
        EARLY_REFRESH_REQUEST,
        AD_NO_LONGER_AVAILABLE,
        MISSING_REQUIRED_DEPENDENCIES,
        REPETITIVE_LOAD,
        GDPR_COMPLIANCE_ENFORCED,
        GET_SIGNALS_CALLED_WHILE_LOADING,
        LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING,
        INVALID_RESPONSE_IN_LOAD,
        MONETIZATION_DISABLED,
        CALLED_FROM_WRONG_THREAD,
        CONFIGURATION_ERROR,
        LOW_MEMORY
    }

    public InMobiAdRequestStatus(StatusCode statusCode) {
        this.b = statusCode;
        switch (AnonymousClass1.a[this.b.ordinal()]) {
            case 1:
                this.c = "The InMobi SDK encountered an internal error.";
                break;
            case 2:
                this.c = "The Internet is unreachable. Please check your Internet connection.";
                break;
            case 3:
                this.c = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";
                break;
            case 4:
                this.c = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
                break;
            case 5:
                this.c = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
                break;
            case 6:
                this.c = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
                break;
            case 7:
                this.c = "Ad request successful but no ad served.";
                break;
            case 8:
                this.c = "The Ad Request could not be submitted as the user is viewing another Ad.";
                break;
            case 9:
                this.c = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
                break;
            case 10:
                this.c = "An ad is no longer available. Please call load() to fetch a fresh ad.";
                break;
            case 11:
                this.c = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
                break;
            case 12:
                this.c = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
                break;
            case 13:
                this.c = "Network Request dropped as current request is not GDPR compliant.";
                break;
            case 14:
                this.c = "An ad load is already in progress, getSignals() call in this state is not allowed.";
                break;
            case 15:
                this.c = "An ad load is already in progress, load(response) call in this state is not allowed.";
                break;
            case 16:
                this.c = "Null or empty response as parameter is not allowed in load(response).";
                break;
            case 17:
                this.c = "The Ad Request is terminated because monetization is disabled.";
                break;
            case 18:
                this.c = "An API call is made from non-ui thread.";
                break;
            case 19:
                this.c = "InMobi Ad Object is not configured properly Please check if setBannerSize(int widthInDp, int heightInDp) or setLayoutParams(<Layout_Params>) have been configured correctly";
                break;
            case 20:
                this.c = "The app is running low on memory, hence resulting in failure";
                break;
        }
    }

    public final InMobiAdRequestStatus setCustomMessage(String str) {
        if (str != null) {
            this.c = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: com.inmobi.ads.InMobiAdRequestStatus$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StatusCode.values().length];
            a = iArr;
            try {
                iArr[StatusCode.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[StatusCode.REQUEST_INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[StatusCode.REQUEST_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[StatusCode.REQUEST_TIMED_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[StatusCode.SERVER_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[StatusCode.NO_FILL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[StatusCode.AD_ACTIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[StatusCode.REPETITIVE_LOAD.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[StatusCode.GET_SIGNALS_CALLED_WHILE_LOADING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[StatusCode.INVALID_RESPONSE_IN_LOAD.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[StatusCode.MONETIZATION_DISABLED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[StatusCode.CALLED_FROM_WRONG_THREAD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[StatusCode.CONFIGURATION_ERROR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[StatusCode.LOW_MEMORY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public final StatusCode getStatusCode() {
        return this.b;
    }

    public final String getMessage() {
        return this.c;
    }
}
