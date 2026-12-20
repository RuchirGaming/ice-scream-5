package com.yodo1.sdk.kit.toast;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Toast;
import com.yodo1.sdk.kit.YLog;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public final class YToastCompat extends Toast {
    private final Toast a;

    private YToastCompat(Context context, Toast toast) {
        super(context);
        this.a = toast;
    }

    private static void a(View view, Context context) {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                declaredField.setAccessible(true);
                declaredField.set(view, context);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static Toast makeText(Context context, int i, int i2) {
        return makeText(context, context.getResources().getText(i), i2);
    }

    public static YToastCompat makeText(Context context, CharSequence charSequence, int i) {
        Toast toastMakeText = Toast.makeText(context, charSequence, i);
        YLog.i("Toast", charSequence.toString());
        a(toastMakeText.getView(), new YSafeToastContext(context, toastMakeText));
        return new YToastCompat(context, toastMakeText);
    }

    public Toast getBaseToast() {
        return this.a;
    }

    @Override // android.widget.Toast
    public int getDuration() {
        return this.a.getDuration();
    }

    @Override // android.widget.Toast
    public int getGravity() {
        return this.a.getGravity();
    }

    @Override // android.widget.Toast
    public float getHorizontalMargin() {
        return this.a.getHorizontalMargin();
    }

    @Override // android.widget.Toast
    public float getVerticalMargin() {
        return this.a.getVerticalMargin();
    }

    @Override // android.widget.Toast
    public View getView() {
        return this.a.getView();
    }

    @Override // android.widget.Toast
    public int getXOffset() {
        return this.a.getXOffset();
    }

    @Override // android.widget.Toast
    public int getYOffset() {
        return this.a.getYOffset();
    }

    public YToastCompat setBadTokenListener(YTokenListener yTokenListener) {
        Context context = getView().getContext();
        if (context instanceof YSafeToastContext) {
            ((YSafeToastContext) context).setBadTokenListener(yTokenListener);
        }
        return this;
    }

    @Override // android.widget.Toast
    public void setDuration(int i) {
        this.a.setDuration(i);
    }

    @Override // android.widget.Toast
    public void setGravity(int i, int i2, int i3) {
        this.a.setGravity(i, i2, i3);
    }

    @Override // android.widget.Toast
    public void setMargin(float f, float f2) {
        this.a.setMargin(f, f2);
    }

    @Override // android.widget.Toast
    public void setText(int i) {
        this.a.setText(i);
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    @Override // android.widget.Toast
    public void setView(View view) {
        this.a.setView(view);
        a(view, new YSafeToastContext(view.getContext(), this));
    }

    @Override // android.widget.Toast
    public void show() {
        try {
            this.a.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
