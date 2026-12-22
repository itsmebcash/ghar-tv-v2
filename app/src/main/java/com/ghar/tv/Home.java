package com.ghar.tv;

import java.util.Locale;
import java.util.TimeZone;

/**
 * Where the viewer is. In Nepal the app is as it always was (Nepali and Indian channels as "Local",
 * Nepali and Indian favourites leading For You). Anywhere else, "Local" is the viewer's own country
 * and For You starts with it, then the world.
 */
final class Home {

    /** Two-letter country, e.g. "np", "us", "gb" ("" when the phone doesn't say). */
    static final String COUNTRY = detect();

    /** Nepal, or a phone that doesn't say where it is: the Nepali way. */
    static final boolean NEPAL = COUNTRY.isEmpty() || "np".equals(COUNTRY);

    private Home() {
    }

    private static String detect() {
        String tz = TimeZone.getDefault().getID();
        if (tz.contains("Kathmandu") || tz.contains("Katmandu")) return "np";
        String cc = Locale.getDefault().getCountry().toLowerCase(Locale.ROOT);
        return cc.length() == 2 ? cc : "";
    }

    /** A channel of the viewer's own place: Nepal and India in Nepal, the own country elsewhere. */
    static boolean local(Channel c) {
        if (NEPAL) return "np".equals(c.country) || "in".equals(c.country);
        return COUNTRY.equals(c.country);
    }
}
