package com.example.is.utils.ui.badge.badgeNew;

import android.content.Context;

public class BadgerManger {
    public static void addBadgerNum(Context context, int i) {
        if (RomUtils.isHuawei()) {
            BadgerUtils.setHuaweiBadge(context, i);
        } else if (RomUtils.isVivo()) {
            BadgerUtils.setVivoBadge(context, i);
        } else if (RomUtils.isXiaomi() || RomUtils.isOppo()) {
            BadgerUtils.setNotificationBadge(context, i);
        } else if (RomUtils.isSamsung()) {
            BadgerUtils.setSamsungBadge(context, i);
        } else if (RomUtils.isLenovo()) {
            BadgerUtils.setZukBadge(context, i);
        } else if (RomUtils.isHtc()) {
            BadgerUtils.setHTCBadge(context, i);
        } else if (RomUtils.isSony()) {
            BadgerUtils.setSonyBadge(context, i);
        }
    }

    public static void badgerRemoveAll(Context context) {
        if (RomUtils.isHuawei()) {
            BadgerUtils.setHuaweiBadge(context, 0);
        } else if (RomUtils.isVivo()) {
            BadgerUtils.setVivoBadge(context, 0);
        } else if (RomUtils.isXiaomi() || RomUtils.isOppo()) {
            BadgerUtils.setNotificationBadge(context, 0);
        } else if (RomUtils.isSamsung()) {
            BadgerUtils.setSamsungBadge(context, 0);
        } else if (RomUtils.isLenovo()) {
            BadgerUtils.setZukBadge(context, 0);
        } else if (RomUtils.isHtc()) {
            BadgerUtils.setHTCBadge(context, 0);
        } else if (RomUtils.isSony()) {
            BadgerUtils.setSonyBadge(context, 0);
        }
    }
}