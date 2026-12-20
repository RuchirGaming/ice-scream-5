package com.yodo1.mas.helper.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TestModeUtil {
    public static Yodo1MasInitData dealWithTestModel(Yodo1MasInitData yodo1MasInitData) {
        if (yodo1MasInitData != null && yodo1MasInitData.test_mode != null && yodo1MasInitData.test_mode.intValue() == 1) {
            if (yodo1MasInitData.init_config == null) {
                yodo1MasInitData.init_config = new Yodo1MasInitConfig();
                yodo1MasInitData.init_config.mediation_list = new ArrayList();
                yodo1MasInitData.init_config.ad_network_list = new ArrayList();
            }
            Yodo1MasInitConfig yodo1MasInitConfig = yodo1MasInitData.init_config;
            yodo1MasInitConfig.mediation_list.clear();
            yodo1MasInitConfig.ad_network_list.clear();
            yodo1MasInitConfig.ad_network_list.add(getTestInitNetworkInfo());
            if (yodo1MasInitData.ad_network_config == null) {
                yodo1MasInitData.ad_network_config = new Yodo1MasNetworkConfig();
            }
            Yodo1MasNetworkConfig yodo1MasNetworkConfig = yodo1MasInitData.ad_network_config;
            yodo1MasNetworkConfig.banner = getTestModelNetworkAdvert(yodo1MasNetworkConfig.banner);
            yodo1MasNetworkConfig.interstitial = getTestModelNetworkAdvert(yodo1MasNetworkConfig.interstitial);
            yodo1MasNetworkConfig.reward = getTestModelNetworkAdvert(yodo1MasNetworkConfig.reward);
        }
        return yodo1MasInitData;
    }

    private static Yodo1MasNetworkAdvert getTestModelNetworkAdvert(Yodo1MasNetworkAdvert yodo1MasNetworkAdvert) {
        Yodo1MasNetworkAdvert yodo1MasNetworkAdvert2 = new Yodo1MasNetworkAdvert();
        yodo1MasNetworkAdvert2.name = "";
        yodo1MasNetworkAdvert2.mediation_list = new ArrayList();
        yodo1MasNetworkAdvert2.fallback_waterfall = new ArrayList();
        yodo1MasNetworkAdvert2.fallback_waterfall.add(getTestNetworkWaterfall());
        return yodo1MasNetworkAdvert2;
    }

    private static Yodo1MasNetworkWaterfall getTestNetworkWaterfall() {
        Yodo1MasNetworkWaterfall yodo1MasNetworkWaterfall = new Yodo1MasNetworkWaterfall();
        yodo1MasNetworkWaterfall.network = "yodo1";
        Yodo1MasNetworkPlacement yodo1MasNetworkPlacement = new Yodo1MasNetworkPlacement();
        yodo1MasNetworkPlacement.price_type = "manual";
        yodo1MasNetworkPlacement.price = 0.01d;
        yodo1MasNetworkPlacement.network_code = "";
        yodo1MasNetworkWaterfall.placements = new ArrayList();
        yodo1MasNetworkWaterfall.placements.add(yodo1MasNetworkPlacement);
        return yodo1MasNetworkWaterfall;
    }

    private static Yodo1MasInitNetworkInfo getTestInitNetworkInfo() {
        Yodo1MasInitNetworkInfo yodo1MasInitNetworkInfo = new Yodo1MasInitNetworkInfo();
        yodo1MasInitNetworkInfo.ad_network_name = "yodo1";
        yodo1MasInitNetworkInfo.ad_network_app_id = "";
        yodo1MasInitNetworkInfo.ad_network_app_key = "";
        return yodo1MasInitNetworkInfo;
    }
}
