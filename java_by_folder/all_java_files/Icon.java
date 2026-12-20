package com.yandex.mobile.ads.video.models.ad;

import android.os.Parcel;
import android.os.Parcelable;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.impl.asy;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Icon implements Parcelable {
    public static final Parcelable.Creator<Icon> CREATOR = new Parcelable.Creator<Icon>() { // from class: com.yandex.mobile.ads.video.models.ad.Icon.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Icon[] newArray(int i) {
            return new Icon[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Icon createFromParcel(Parcel parcel) {
            return new Icon(parcel, (byte) 0);
        }
    };
    private final String a;
    private final IconResourceType b;
    private final String c;
    private final Integer d;
    private final Integer e;
    private final IconHorizontalPosition f;
    private final IconVerticalPosition g;
    private final String h;
    private final Long i;
    private final Long j;
    private final Integer k;
    private final Integer l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ Icon(Parcel parcel, byte b) {
        this(parcel);
    }

    public enum IconHorizontalPosition {
        ICON_HORIZONTAL_POSITION_LEFT("left"),
        ICON_HORIZONTAL_POSITION_RIGHT("right"),
        ICON_HORIZONTAL_POSITION_LEFT_OFFSET("leftOffset");

        public final String horizontalPosition;

        IconHorizontalPosition(String str) {
            this.horizontalPosition = str;
        }

        static /* synthetic */ IconHorizontalPosition a(String str) {
            if ("left".equals(str)) {
                return ICON_HORIZONTAL_POSITION_LEFT;
            }
            if ("right".equals(str)) {
                return ICON_HORIZONTAL_POSITION_RIGHT;
            }
            return ICON_HORIZONTAL_POSITION_LEFT_OFFSET;
        }
    }

    public enum IconVerticalPosition {
        ICON_VERTICAL_POSITION_TOP(TJAdUnitConstants.String.TOP),
        ICON_VERTICAL_POSITION_BOTTOM(TJAdUnitConstants.String.BOTTOM),
        ICON_VERTICAL_POSITION_TOP_OFFSET("topOffset");

        public final String verticalPosition;

        IconVerticalPosition(String str) {
            this.verticalPosition = str;
        }

        static /* synthetic */ IconVerticalPosition a(String str) {
            if (TJAdUnitConstants.String.TOP.equals(str)) {
                return ICON_VERTICAL_POSITION_TOP;
            }
            if (TJAdUnitConstants.String.BOTTOM.equals(str)) {
                return ICON_VERTICAL_POSITION_BOTTOM;
            }
            return ICON_VERTICAL_POSITION_TOP_OFFSET;
        }
    }

    public enum IconResourceType {
        STATIC_RESOURCE("StaticResource"),
        IFRAME_RESOURCE("IFrameResource"),
        HTML_RESOURCE("HTMLResource");

        public final String resourceType;

        IconResourceType(String str) {
            this.resourceType = str;
        }

        public static boolean a(String str) {
            Iterator it = Arrays.asList(values()).iterator();
            while (it.hasNext()) {
                if (((IconResourceType) it.next()).resourceType.equals(str)) {
                    return true;
                }
            }
            return false;
        }

        static /* synthetic */ IconResourceType b(String str) {
            for (IconResourceType iconResourceType : Arrays.asList(values())) {
                if (iconResourceType.resourceType.equals(str)) {
                    return iconResourceType;
                }
            }
            return null;
        }
    }

    Icon(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    private Icon(Parcel parcel) {
        this.a = parcel.readString();
        int i = parcel.readInt();
        this.b = i == -1 ? null : IconResourceType.values()[i];
        this.c = parcel.readString();
        this.d = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.e = (Integer) parcel.readValue(Integer.class.getClassLoader());
        int i2 = parcel.readInt();
        this.f = i2 == -1 ? null : IconHorizontalPosition.values()[i2];
        int i3 = parcel.readInt();
        this.g = i3 != -1 ? IconVerticalPosition.values()[i3] : null;
        this.h = parcel.readString();
        this.i = (Long) parcel.readValue(Long.class.getClassLoader());
        this.j = (Long) parcel.readValue(Long.class.getClassLoader());
        this.k = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.l = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }

    public String getResourceUrl() {
        return this.a;
    }

    public IconResourceType getResourceType() {
        return this.b;
    }

    public String getProgram() {
        return this.c;
    }

    public Integer getWidth() {
        return this.d;
    }

    public Integer getHeight() {
        return this.e;
    }

    public IconHorizontalPosition getHorizontalPosition() {
        return this.f;
    }

    public IconVerticalPosition getVerticalPosition() {
        return this.g;
    }

    public String getApiFramework() {
        return this.h;
    }

    public Integer getXPosition() {
        return this.k;
    }

    public Integer getYPosition() {
        return this.l;
    }

    public Long getOffset() {
        return this.i;
    }

    public Long getDuration() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        IconResourceType iconResourceType = this.b;
        parcel.writeInt(iconResourceType == null ? -1 : iconResourceType.ordinal());
        parcel.writeString(this.c);
        parcel.writeValue(this.d);
        parcel.writeValue(this.e);
        IconHorizontalPosition iconHorizontalPosition = this.f;
        parcel.writeInt(iconHorizontalPosition == null ? -1 : iconHorizontalPosition.ordinal());
        IconVerticalPosition iconVerticalPosition = this.g;
        parcel.writeInt(iconVerticalPosition != null ? iconVerticalPosition.ordinal() : -1);
        parcel.writeString(this.h);
        parcel.writeValue(this.i);
        parcel.writeValue(this.j);
        parcel.writeValue(this.k);
        parcel.writeValue(this.l);
    }

    public static class a {
        private String a;
        private IconResourceType b;
        private String c;
        private Integer d;
        private Integer e;
        private IconHorizontalPosition f;
        private IconVerticalPosition g;
        private String h;
        private Long i;
        private Long j;
        private Integer k;
        private Integer l;

        public final a a(String str) {
            this.a = str;
            return this;
        }

        public final a b(String str) {
            this.b = IconResourceType.b(str);
            return this;
        }

        public final a c(String str) {
            this.c = str;
            return this;
        }

        public final a d(String str) {
            this.d = asy.b(str);
            return this;
        }

        public final a e(String str) {
            this.e = asy.b(str);
            return this;
        }

        public final a f(String str) {
            IconHorizontalPosition iconHorizontalPositionA = IconHorizontalPosition.a(str);
            this.f = iconHorizontalPositionA;
            if (iconHorizontalPositionA == IconHorizontalPosition.ICON_HORIZONTAL_POSITION_LEFT_OFFSET) {
                this.k = asy.b(str);
            }
            return this;
        }

        public final a g(String str) {
            IconVerticalPosition iconVerticalPositionA = IconVerticalPosition.a(str);
            this.g = iconVerticalPositionA;
            if (iconVerticalPositionA == IconVerticalPosition.ICON_VERTICAL_POSITION_TOP_OFFSET) {
                this.l = asy.b(str);
            }
            return this;
        }

        public final a h(String str) {
            this.h = str;
            return this;
        }

        public final a i(String str) {
            this.i = asy.a(str);
            return this;
        }

        public final a j(String str) {
            this.j = asy.a(str);
            return this;
        }

        public final Icon a() {
            return new Icon(this);
        }
    }
}
