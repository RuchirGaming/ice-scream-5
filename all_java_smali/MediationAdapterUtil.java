package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.sdk.openadsdk.R;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class MediationAdapterUtil {
    public static View setAdDataAndBuildBannerView(Context context, TTNativeAd tTNativeAd, TTNativeAd.AdInteractionListener adInteractionListener, float f, float f2) {
        View viewInflate;
        TTImage tTImage;
        float f3;
        float f4;
        float f5;
        int i;
        if (context == null || tTNativeAd == null || adInteractionListener == null) {
            return null;
        }
        float f6 = f / f2;
        if (f6 < 4.0f) {
            viewInflate = LayoutInflater.from(context).inflate(y.f(context, "tt_pangle_ad_banner_layout_600_300"), (ViewGroup) null, false);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(y.f(context, "tt_pangle_ad_banner_layout_600_150"), (ViewGroup) null, false);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tt_pangle_ad_title);
        if (textView != null) {
            textView.setText(tTNativeAd.getTitle());
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tt_pangle_ad_content);
        if (textView2 != null) {
            textView2.setText(tTNativeAd.getDescription());
        }
        Button button = (Button) viewInflate.findViewById(R.id.tt_pangle_ad_btn);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.tt_pangle_ad_image_layout);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.tt_pangle_ad_main_img);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.tt_pangle_ad_content_layout);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.tt_pangle_ad_icon_adapter);
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
        ViewGroup.LayoutParams layoutParams3 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        ViewGroup.LayoutParams layoutParams4 = button != null ? button.getLayoutParams() : null;
        ViewGroup.LayoutParams layoutParams5 = imageView2 != null ? imageView2.getLayoutParams() : null;
        if (tTNativeAd.getImageList() == null || tTNativeAd.getImageList().isEmpty() || (tTImage = tTNativeAd.getImageList().get(0)) == null || !tTImage.isValid()) {
            viewInflate = viewInflate;
        } else {
            if (imageView != null) {
                e.c().a(tTImage.getImageUrl(), imageView);
            }
            int width = tTImage.getWidth();
            int height = tTImage.getHeight();
            if (f6 >= 4.0f) {
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.tt_pangle_ad_logo);
                if (textView3 != null) {
                    ViewGroup.LayoutParams layoutParams6 = textView3.getLayoutParams();
                    layoutParams6.width = ah.d(context, 16.0f);
                    layoutParams6.height = ah.d(context, 6.0f);
                    textView3.setLayoutParams(layoutParams6);
                    textView3.setPadding(2, 0, 0, 0);
                    textView3.setTextSize(4.0f);
                    Drawable drawable = ContextCompat.getDrawable(context, R.drawable.tt_ad_logo);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, ah.d(context, 6.0f), ah.d(context, 5.0f));
                        textView3.setCompoundDrawables(drawable, null, null, null);
                    }
                }
                int i2 = (int) ((width * f2) / height);
                float fC = f > ((float) ah.c(context)) ? ah.c(context) : f;
                ViewGroup.LayoutParams layoutParams7 = layoutParams;
                if (layoutParams7 != null) {
                    layoutParams7.height = (int) f2;
                    layoutParams7.width = i2;
                    viewGroup.setLayoutParams(layoutParams7);
                }
                int i3 = (int) (fC - i2);
                ViewGroup.LayoutParams layoutParams8 = layoutParams3;
                if (layoutParams8 != null) {
                    layoutParams8.height = (int) f2;
                    layoutParams8.width = i3;
                    viewGroup2.setLayoutParams(layoutParams8);
                }
                float f7 = fC / f2;
                if (f7 >= 6.6666665f || f7 >= 6.0f) {
                    float f8 = f2 / 90.0f;
                    if (textView != null) {
                        textView.setTextSize(1, f8 * 8.0f);
                    }
                    if (textView2 != null) {
                        textView2.setTextSize(1, f8 * 6.0f);
                        if (textView2.getLayoutParams() != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
                            marginLayoutParams.topMargin = ah.d(context, 2.0f);
                            textView2.setLayoutParams(marginLayoutParams);
                        }
                    }
                } else if (f7 >= 4.0f) {
                    float f9 = f2 / 150.0f;
                    if (textView != null) {
                        i = 1;
                        textView.setTextSize(1, f9 * 10.0f);
                    } else {
                        i = 1;
                    }
                    if (textView2 != null) {
                        textView2.setTextSize(i, f9 * 9.0f);
                    }
                }
                viewInflate = viewInflate;
            } else {
                ViewGroup.LayoutParams layoutParams9 = layoutParams;
                ViewGroup.LayoutParams layoutParams10 = layoutParams3;
                float f10 = f2 - (textView2 != null ? textView2.getLayoutParams().height : 0);
                int iD = (int) (f10 - ah.d(context, 10.0f));
                int i4 = (int) (f / 3.0f);
                float f11 = f - ((width * iD) / height);
                if (f11 > i4) {
                    i4 = (int) f11;
                }
                ViewGroup.LayoutParams layoutParams11 = layoutParams2;
                if (layoutParams11 != null && imageView != null) {
                    layoutParams11.height = iD;
                    layoutParams11.width = (int) ((f - i4) - ah.d(context, 12.0f));
                    imageView.setLayoutParams(layoutParams11);
                }
                if (layoutParams9 != null) {
                    layoutParams9.height = iD;
                    layoutParams9.width = (int) (f - i4);
                    viewGroup.setLayoutParams(layoutParams9);
                }
                if (layoutParams10 != null) {
                    layoutParams10.height = (int) f2;
                    layoutParams10.width = i4;
                    viewGroup2.setLayoutParams(layoutParams10);
                }
                if (f6 <= 1.2f) {
                    float f12 = f2 / 500.0f;
                    if (layoutParams5 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        marginLayoutParams2.topMargin = (int) (ah.d(context, 5.0f) * f12);
                        imageView2.setLayoutParams(marginLayoutParams2);
                    }
                    if (layoutParams11 != null && imageView != null) {
                        layoutParams11.height = (int) (f10 - ah.d(context, 43.0f));
                        imageView.setLayoutParams(layoutParams11);
                    }
                    if (layoutParams9 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams9;
                        if (layoutParams11 != null) {
                            marginLayoutParams3.height = layoutParams11.height;
                        }
                        viewGroup.setLayoutParams(marginLayoutParams3);
                    }
                    if (layoutParams10 != null) {
                        if (layoutParams11 != null) {
                            layoutParams10.height = layoutParams11.height;
                        }
                        viewGroup2.setLayoutParams(layoutParams10);
                    }
                    if (textView2 != 0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
                        marginLayoutParams4.topMargin = (int) (ah.d(context, 30.0f) * f12);
                        textView2.setLayoutParams(marginLayoutParams4);
                    }
                    if (layoutParams4 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        marginLayoutParams5.leftMargin = (int) (ah.d(context, 10.0f) * f12);
                        marginLayoutParams5.rightMargin = (int) (f12 * ah.d(context, 10.0f));
                        button = button;
                        button.setLayoutParams(marginLayoutParams5);
                    } else {
                        button = button;
                    }
                } else {
                    button = button;
                    if (f6 <= 1.6f) {
                        float f13 = f2 / 400.0f;
                        if (textView != 0) {
                            textView.setTextSize(1, f13 * 10.0f);
                        }
                        if (layoutParams5 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams5;
                            marginLayoutParams6.topMargin = (int) (ah.d(context, 5.0f) * f13);
                            imageView2.setLayoutParams(marginLayoutParams6);
                        }
                        if (textView2 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
                            marginLayoutParams7.topMargin = (int) (ah.d(context, 10.0f) * f13);
                            textView2.setLayoutParams(marginLayoutParams7);
                        }
                        if (layoutParams11 != null && imageView != null) {
                            layoutParams11.height = (int) (f10 - ah.d(context, 25.0f));
                            imageView.setLayoutParams(layoutParams11);
                        }
                        if (layoutParams9 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams9;
                            if (layoutParams11 != null) {
                                marginLayoutParams8.height = layoutParams11.height;
                            }
                            marginLayoutParams8.topMargin = (int) (ah.d(context, 5.0f) * f13);
                            viewGroup.setLayoutParams(marginLayoutParams8);
                        }
                        if (layoutParams10 != null) {
                            if (layoutParams11 != null) {
                                layoutParams10.height = layoutParams11.height;
                            }
                            viewGroup2.setLayoutParams(layoutParams10);
                        }
                        if (layoutParams4 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            marginLayoutParams9.leftMargin = (int) (ah.d(context, 10.0f) * f13);
                            marginLayoutParams9.rightMargin = (int) (ah.d(context, 10.0f) * f13);
                            marginLayoutParams9.height = (int) (ah.d(context, 20.0f) * f13);
                            button.setLayoutParams(marginLayoutParams9);
                            button.setTextSize(1, f13 * 9.0f);
                        }
                    } else if (f6 <= 1.7783505f) {
                        float f14 = f2 / 388.0f;
                        if (layoutParams5 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams10 = (ViewGroup.MarginLayoutParams) layoutParams5;
                            marginLayoutParams10.topMargin = (int) (ah.d(context, 6.0f) * f14);
                            imageView2.setLayoutParams(marginLayoutParams10);
                        }
                        if (textView != null) {
                            textView.setTextSize(1, f14 * 10.0f);
                        }
                        if (layoutParams9 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams11 = (ViewGroup.MarginLayoutParams) layoutParams9;
                            marginLayoutParams11.rightMargin = 0;
                            f5 = 8.0f;
                            marginLayoutParams11.topMargin = (int) (ah.d(context, 8.0f) * f14);
                            viewGroup.setLayoutParams(marginLayoutParams11);
                        } else {
                            f5 = 8.0f;
                        }
                        if (layoutParams4 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams12 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            marginLayoutParams12.leftMargin = (int) (ah.d(context, f5) * f14);
                            marginLayoutParams12.rightMargin = (int) (ah.d(context, f5) * f14);
                            marginLayoutParams12.bottomMargin = (int) (ah.d(context, 10.0f) * f14);
                            button.setLayoutParams(marginLayoutParams12);
                            button.setTextSize(1, f14 * f5);
                        }
                        if (viewGroup2 != null) {
                            viewGroup2.setPadding(0, viewGroup2.getTop(), (int) (f14 * ah.d(context, 10.0f)), viewGroup2.getBottom());
                        }
                    } else if (f6 <= 2.0f) {
                        float f15 = f2 / 300.0f;
                        if (layoutParams5 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams13 = (ViewGroup.MarginLayoutParams) layoutParams5;
                            marginLayoutParams13.width = (int) (ah.d(context, 35.0f) * f15);
                            marginLayoutParams13.height = (int) (ah.d(context, 35.0f) * f15);
                            imageView2.setLayoutParams(marginLayoutParams13);
                        }
                        if (layoutParams9 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams14 = (ViewGroup.MarginLayoutParams) layoutParams9;
                            marginLayoutParams14.topMargin = (int) (ah.d(context, 5.0f) * f15);
                            viewGroup.setLayoutParams(marginLayoutParams14);
                        }
                        if (textView != null) {
                            textView.setTextSize(1, f15 * 8.0f);
                        }
                        if (layoutParams4 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams15 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            marginLayoutParams15.bottomMargin = (int) (ah.d(context, 12.0f) * f15);
                            marginLayoutParams15.leftMargin = (int) (ah.d(context, 6.0f) * f15);
                            marginLayoutParams15.rightMargin = (int) (ah.d(context, 6.0f) * f15);
                            marginLayoutParams15.height = (int) (ah.d(context, 20.0f) * f15);
                            button.setLayoutParams(marginLayoutParams15);
                            button.setTextSize(1, f15 * 8.0f);
                        }
                    } else if (f6 <= 2.3076923f) {
                        float f16 = f2 / 260.0f;
                        if (textView != null) {
                            textView.setTextSize(1, f16 * 8.0f);
                        }
                        if (layoutParams5 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams16 = (ViewGroup.MarginLayoutParams) layoutParams5;
                            marginLayoutParams16.width = (int) (ah.d(context, 30.0f) * f16);
                            marginLayoutParams16.height = (int) (ah.d(context, 30.0f) * f16);
                            imageView2.setLayoutParams(marginLayoutParams16);
                        }
                        if (layoutParams9 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams17 = (ViewGroup.MarginLayoutParams) layoutParams9;
                            f4 = 8.0f;
                            marginLayoutParams17.topMargin = (int) (ah.d(context, 8.0f) * f16);
                            viewGroup.setLayoutParams(marginLayoutParams17);
                        } else {
                            f4 = 8.0f;
                        }
                        if (layoutParams4 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams18 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            marginLayoutParams18.bottomMargin = (int) (ah.d(context, f4) * f16);
                            marginLayoutParams18.leftMargin = (int) (ah.d(context, 6.0f) * f16);
                            marginLayoutParams18.rightMargin = (int) (ah.d(context, 6.0f) * f16);
                            marginLayoutParams18.height = (int) (ah.d(context, 20.0f) * f16);
                            button.setLayoutParams(marginLayoutParams18);
                            button.setTextSize(1, f16 * 6.0f);
                        }
                    } else if (f6 <= 3.0f) {
                        float f17 = f2 / 200.0f;
                        if (layoutParams5 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams19 = (ViewGroup.MarginLayoutParams) layoutParams5;
                            f3 = 10.0f;
                            marginLayoutParams19.topMargin = ah.d(context, 10.0f);
                            imageView2.setLayoutParams(marginLayoutParams19);
                        } else {
                            f3 = 10.0f;
                        }
                        if (layoutParams4 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams20 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            marginLayoutParams20.bottomMargin = (int) (f17 * ah.d(context, f3));
                            button.setLayoutParams(marginLayoutParams20);
                        }
                    }
                }
            }
        }
        TTImage icon = tTNativeAd.getIcon();
        if (icon != null && icon.isValid() && imageView2 != null) {
            e.c().a(icon.getImageUrl(), imageView2);
        }
        if (button != null) {
            button.setText(tTNativeAd.getButtonText());
        }
        List<View> arrayList = new ArrayList<>();
        View view = viewInflate;
        arrayList.add(view);
        List<View> arrayList2 = new ArrayList<>();
        if (button != null) {
            arrayList2.add(button);
        }
        tTNativeAd.registerViewForInteraction((ViewGroup) view, arrayList, arrayList2, adInteractionListener);
        return view;
    }

    public static void addNativeFeedMainView(Context context, int i, MediaView mediaView, View view, List<TTImage> list) {
        TTImage tTImage;
        if (context == null || mediaView == null) {
            return;
        }
        if (i == 3 || i == 2 || i == 16 || i == 4 || i == 33) {
            View viewInflate = LayoutInflater.from(context).inflate(y.f(context, "tt_pangle_native_image_video_layout"), (ViewGroup) null);
            if (viewInflate == null) {
                return;
            }
            ImageView imageView = (ImageView) viewInflate.findViewById(y.e(context, "tt_main_image"));
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(y.e(context, "tt_layout_image_group"));
            if (i == 4) {
                if (list != null && list.size() >= 3) {
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(y.e(context, "tt_group_image1"));
                    ImageView imageView3 = (ImageView) viewInflate.findViewById(y.e(context, "tt_group_image2"));
                    ImageView imageView4 = (ImageView) viewInflate.findViewById(y.e(context, "tt_group_image3"));
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                    TTImage tTImage2 = list.get(0);
                    TTImage tTImage3 = list.get(1);
                    TTImage tTImage4 = list.get(2);
                    if (tTImage2 != null && tTImage2.isValid() && imageView2 != null) {
                        e.c().a(tTImage2.getImageUrl(), imageView2);
                    }
                    if (tTImage3 != null && tTImage3.isValid() && imageView3 != null) {
                        e.c().a(tTImage4.getImageUrl(), imageView3);
                    }
                    if (tTImage4 != null && tTImage4.isValid() && imageView4 != null) {
                        e.c().a(tTImage4.getImageUrl(), imageView3);
                    }
                }
            } else {
                imageView.setVisibility(0);
                linearLayout.setVisibility(8);
                if (list != null && !list.isEmpty() && (tTImage = list.get(0)) != null && tTImage.isValid()) {
                    e.c().a(tTImage.getImageUrl(), imageView);
                }
            }
            mediaView.removeAllViews();
            mediaView.addView(viewInflate, -1, -1);
            return;
        }
        if ((i == 5 || i == 15 || i == 50) && view != null && view.getParent() == null) {
            mediaView.removeAllViews();
            mediaView.addView(view, -1, -1);
        }
    }
}
