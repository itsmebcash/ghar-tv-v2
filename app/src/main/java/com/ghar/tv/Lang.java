package com.ghar.tv;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;

import java.util.Locale;

/**
 * Ghar TV ("Home TV" in English) speaks Nepali in Nepal (made for the family, grandparents included),
 * whatever language the TV itself is set to, and English elsewhere. Settings › भाषा / Language switches to English and back.
 */
final class Lang {

    static final String NEPALI = "ne", ENGLISH = "en";
    private static final String PREFS = "ghar_lang";
    private static final String KEY = "ui_lang";

    private Lang() {
    }

    static String current(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, deviceDefault());
    }

    /** Before anyone chooses: Nepali in Nepal (or on a Nepali-language device), English everywhere else. */
    static String deviceDefault() {
        Locale l = Locale.getDefault();
        String tz = java.util.TimeZone.getDefault().getID();
        boolean nepal = "ne".equals(l.getLanguage()) || "NP".equalsIgnoreCase(l.getCountry()) || tz.contains("Kathmandu") || tz.contains("Katmandu");
        return nepal ? "ne" : "en";
    }


    static void set(Context c, String lang) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, lang).commit();
    }

    static boolean isNepali(Context c) {
        return NEPALI.equals(current(c));
    }

    /** Every screen's base context, in the chosen language. */
    static Context wrap(Context base) {
        Channel.nepali = isNepali(base);
        Locale locale = new Locale(current(base));
        Configuration config = new Configuration(base.getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= 24) config.setLocales(new android.os.LocaleList(locale));
        else config.setLocale(locale);
        TvFit.apply(base, config); // on a TV: the same 960 × 540 layout and normal text size on every set
        return base.createConfigurationContext(config);
    }
}
