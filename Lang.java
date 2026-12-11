package com.example.ttdpilgrimcompanion;
// ⚠️ LINE 1 = YOUR package!

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

public class Lang {

    private static String current = "en";
    private static final Map<String, Map<String, String>> DICT = new HashMap<>();

    public static void init(Context ctx) {
        SharedPreferences p = ctx.getSharedPreferences("TTD_PREFS", Context.MODE_PRIVATE);
        current = p.getString("app_language", "en");
        buildDict();
    }

    public static String get() { return current; }

    public static String t(String key) {
        Map<String, String> langMap = DICT.get(current);
        if (langMap != null && langMap.containsKey(key)) return langMap.get(key);
        Map<String, String> en = DICT.get("en");
        return en != null && en.containsKey(key) ? en.get(key) : key;
    }

    private static void add(String lang, String key, String val) {
        DICT.computeIfAbsent(lang, k -> new HashMap<>()).put(key, val);
    }

    private static void buildDict() {
        // ============ ENGLISH ============
        add("en","queue_start","📍 NEW DEVOTEES JOIN AT:");
        add("en","your_wait","⏱️ YOUR WAIT IF YOU JOIN NOW:");
        add("en","ticket_waits","⏱️ WAIT BY TICKET TYPE");
        add("en","free","🔴 Free Darshan");
        add("en","ssd","🟡 SSD Token");
        add("en","rs300","🟢 ₹300 Ticket");
        add("en","stats","📊 LIVE STATS");
        add("en","outdoor","🌿 OUTDOOR QUEUE SEGMENTS");
        add("en","route","🚶 YOUR JOURNEY ROUTE");
        add("en","guide","🆕 FIRST TIME? LOCATION GUIDE");
        add("en","best","💡 BEST TIME TO VISIT TODAY");
        add("en","in_queue","🚶 I'M ALREADY IN THE QUEUE");
        add("en","refresh","🔄 REFRESH LIVE DATA");
        add("en","loading","🟡 Loading real data...");
        add("en","live","🟢 LIVE");
        add("en","offline","🔴 API OFFLINE - start server!");

        // ============ HINDI ============
        add("hi","queue_start","📍 नए भक्त यहाँ जुड़ें:");
        add("hi","your_wait","⏱️ अभी जुड़ने पर आपकी प्रतीक्षा:");
        add("hi","ticket_waits","⏱️ टिकट अनुसार प्रतीक्षा समय");
        add("hi","free","🔴 मुफ्त दर्शन");
        add("hi","ssd","🟡 SSD टोकन");
        add("hi","rs300","🟢 ₹300 टिकट");
        add("hi","stats","📊 लाइव आंकड़े");
        add("hi","outdoor","🌿 बाहरी कतार स्थिति");
        add("hi","route","🚶 आपका यात्रा मार्ग");
        add("hi","guide","🆕 पहली बार? स्थान गाइड");
        add("hi","best","💡 आज आने का सबसे अच्छा समय");
        add("hi","in_queue","🚶 मैं पहले से कतार में हूँ");
        add("hi","refresh","🔄 लाइव डेटा रीफ्रेश करें");
        add("hi","loading","🟡 डेटा लोड हो रहा है...");
        add("hi","live","🟢 लाइव");
        add("hi","offline","🔴 सर्वर बंद है!");

        // ============ TELUGU ============
        add("te","queue_start","📍 కొత్త భక్తులు ఇక్కడ చేరతారు:");
        add("te","your_wait","⏱️ ఇప్పుడు చేరితే మీ నిరీక్షణ:");
        add("te","ticket_waits","⏱️ టిక్కెట్ వారీగా నిరీక్షణ సమయం");
        add("te","free","🔴 ఉచిత దర్శనం");
        add("te","ssd","🟡 SSD టోకెన్");
        add("te","rs300","🟢 ₹300 టిక్కెట్");
        add("te","stats","📊 ప్రత్యక్ష గణాంకాలు");
        add("te","outdoor","🌿 బయటి వరుస స్థితి");
        add("te","route","🚶 మీ ప్రయాణ మార్గం");
        add("te","guide","🆕 మొదటిసారా? ప్రదేశ గైడ్");
        add("te","best","💡 ఈరోజు రావడానికి ఉత్తమ సమయం");
        add("te","in_queue","🚶 నేను ఇప్పటికే వరుసలో ఉన్నాను");
        add("te","refresh","🔄 డేటా రిఫ్రెష్ చేయండి");
        add("te","loading","🟡 డేటా లోడ్ అవుతోంది...");
        add("te","live","🟢 ప్రత్యక్షం");
        add("te","offline","🔴 సర్వర్ ఆఫ్‌లైన్!");

        // Tamil, Kannada, Malayalam, Gujarati, Marathi,
        // Bengali, Punjabi → selectable + saved,
        // fall back to English (architecture ready!)
    }
}