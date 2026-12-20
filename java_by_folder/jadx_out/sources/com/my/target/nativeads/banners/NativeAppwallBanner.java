package com.my.target.nativeads.banners;

import com.my.target.cj;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class NativeAppwallBanner {
    private final boolean appInstalled;
    private final ImageData bubbleIcon;
    private final String bubbleId;
    private final int coins;
    private final ImageData coinsIcon;
    private final int coinsIconBgColor;
    private final int coinsIconTextColor;
    private final ImageData crossNotifIcon;
    private final String description;
    private final ImageData gotoAppIcon;
    private boolean hasNotification;
    private final ImageData icon;
    private final String id;
    private final boolean isBanner;
    private final boolean isItemHighlight;
    private final boolean isMain;
    private final boolean isRequireCategoryHighlight;
    private final boolean isRequireWifi;
    private final boolean isSubItem;
    private final ImageData itemHighlightIcon;
    private final ImageData labelIcon;
    private final String labelType;
    private final int mrgsId;
    private final String paidType;
    private final float rating;
    private final String status;
    private final ImageData statusIcon;
    private final String title;
    private final int votes;

    private NativeAppwallBanner(cj cjVar) {
        this.id = cjVar.getId();
        this.description = cjVar.getDescription();
        this.title = cjVar.getTitle();
        this.bubbleId = cjVar.getBubbleId();
        this.labelType = cjVar.getLabelType();
        this.status = cjVar.getStatus();
        this.paidType = cjVar.getPaidType();
        this.mrgsId = cjVar.getMrgsId();
        this.coins = cjVar.getCoins();
        this.coinsIconBgColor = cjVar.getCoinsIconBgColor();
        this.coinsIconTextColor = cjVar.getCoinsIconTextColor();
        this.votes = cjVar.getVotes();
        this.rating = cjVar.getRating();
        this.hasNotification = cjVar.isHasNotification();
        this.isMain = cjVar.isMain();
        this.isRequireCategoryHighlight = cjVar.isRequireCategoryHighlight();
        this.isItemHighlight = cjVar.isItemHighlight();
        this.isBanner = cjVar.isBanner();
        this.isRequireWifi = cjVar.isRequireWifi();
        this.isSubItem = cjVar.isSubItem();
        this.appInstalled = cjVar.isAppInstalled();
        this.icon = cjVar.getIcon();
        this.coinsIcon = cjVar.getCoinsIcon();
        this.labelIcon = cjVar.getLabelIcon();
        this.gotoAppIcon = cjVar.getGotoAppIcon();
        this.statusIcon = cjVar.getStatusIcon();
        this.bubbleIcon = cjVar.getBubbleIcon();
        this.itemHighlightIcon = cjVar.getItemHighlightIcon();
        this.crossNotifIcon = cjVar.getCrossNotifIcon();
    }

    public static NativeAppwallBanner newBanner(cj cjVar) {
        return new NativeAppwallBanner(cjVar);
    }

    public ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    public String getBubbleId() {
        return this.bubbleId;
    }

    public int getCoins() {
        return this.coins;
    }

    public ImageData getCoinsIcon() {
        return this.coinsIcon;
    }

    public int getCoinsIconBgColor() {
        return this.coinsIconBgColor;
    }

    public int getCoinsIconTextColor() {
        return this.coinsIconTextColor;
    }

    public ImageData getCrossNotifIcon() {
        return this.crossNotifIcon;
    }

    public String getDescription() {
        return this.description;
    }

    public ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
    }

    public ImageData getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public ImageData getItemHighlightIcon() {
        return this.itemHighlightIcon;
    }

    public ImageData getLabelIcon() {
        return this.labelIcon;
    }

    public String getLabelType() {
        return this.labelType;
    }

    public int getMrgsId() {
        return this.mrgsId;
    }

    public String getPaidType() {
        return this.paidType;
    }

    public float getRating() {
        return this.rating;
    }

    public String getStatus() {
        return this.status;
    }

    public ImageData getStatusIcon() {
        return this.statusIcon;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }

    public boolean isAppInstalled() {
        return this.appInstalled;
    }

    public boolean isBanner() {
        return this.isBanner;
    }

    public boolean isHasNotification() {
        return this.hasNotification;
    }

    public boolean isItemHighlight() {
        return this.isItemHighlight;
    }

    public boolean isMain() {
        return this.isMain;
    }

    public boolean isRequireCategoryHighlight() {
        return this.isRequireCategoryHighlight;
    }

    public boolean isRequireWifi() {
        return this.isRequireWifi;
    }

    public boolean isSubItem() {
        return this.isSubItem;
    }

    public void setHasNotification(boolean z) {
        this.hasNotification = z;
    }
}
