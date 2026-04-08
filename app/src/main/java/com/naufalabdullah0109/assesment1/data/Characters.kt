package com.naufalabdullah0109.assesment1.data

import com.naufalabdullah0109.assesment1.R

class Characters{
    val Zodiaks = listOf(
        Zodiak("aquarius", R.drawable.ic_aquarius, "unik, independen, visioner", "kreatif, pintar, inovatif", "dingin secara emosional, keras kepala"),
        Zodiak("aries", R.drawable.ic_aries, "berani, cepat bertindak, kompetitif", "pemimpin alami, energik, tegas", "impulsif, mudah marah, kurang sabar"),
        Zodiak("cancer", R.drawable.ic_cancer, "emosional, sensitif, penyayang", "perhatian, loyal, intuitif", "moody, terlalu sensitif, gampang tersinggung"),
        Zodiak("capricorn", R.drawable.ic_capricorn, "ambisius, disiplin, serius", "bertanggung jawab, pekerja keras, realistis", "kaku, terlalu fokus kerja, sulit santai"),
        Zodiak("gemini", R.drawable.ic_gemini, "komunikatif, cepat berpikir, mudah bosan", "pintar ngobrol, adaptif, kreatif", "tidak konsisten, gampang berubah pikiran"),
        Zodiak("leo", R.drawable.ic_leo, "percaya diri, dominan, suka perhatian", "karismatik, berani, murah hati", "ego tinggi, suka dipuji, keras kepala"),
        Zodiak("libra", R.drawable.ic_libra, "seimbang, sosial, suka keadilan", "diplomatis, ramah, adil", "ragu-ragu, sulit ambil keputusan"),
        Zodiak("pisces", R.drawable.ic_pisces, "imajinatif, lembut, emosional", "empati tinggi, kreatif, penyayang", "mudah terbawa perasaan, lari dari realita"),
        Zodiak("sagittarius", R.drawable.ic_sagittarius, "bebas, optimis, suka petualangan", "jujur, humoris, open-minded", "blak-blakan, tidak sabaran, kurang fokus"),
        Zodiak("scorpio", R.drawable.ic_scorpio, "intens, misterius, penuh emosi dalam", "loyal, kuat, fokus", "pendendam, posesif, susah percaya orang"),
        Zodiak("taurus", R.drawable.ic_taurus, "stabil, tenang, suka kenyamanan", "setia, pekerja keras, konsisten", "keras kepala, susah berubah, posesif"),
        Zodiak("virgo", R.drawable.ic_virgo, "detail, perfeksionis, analitis", "teliti, logis, pekerja keras", "overthinking, terlalu kritis, sulit santai"),
    )
}

fun getZodiak(date: Int, month: String): Zodiak{
    if((date >= 20 && date <= 31 && month == "januari") || (date >= 1 && date <= 18 && month == "februari")) return Characters().Zodiaks[0]
    if((date >= 21 && date <= 31 && month == "maret") || (date >= 1 && date <= 19 && month == "april")) return Characters().Zodiaks[1]
    if((date >= 21 && date <= 30 && month == "juni") || (date >= 1 && date <= 22 && month == "juli")) return Characters().Zodiaks[2]
    if((date >= 22 && date <= 31 && month == "desember") || (date >= 1 && date <= 19 && month == "januari")) return Characters().Zodiaks[3]
    if((date >= 21 && date <= 31 && month == "mei") || (date >= 1 && date <= 20 && month == "juni")) return Characters().Zodiaks[4]
    if((date >= 23 && date <= 31 && month == "juli") || (date >= 1 && date <= 22 && month == "agustus")) return Characters().Zodiaks[5]
    if((date >= 23 && date <= 30 && month == "september") || (date >= 1 && date <= 22 && month == "oktober")) return Characters().Zodiaks[6]
    if((date >= 19 && date <= 28 && month == "februari") || (date >= 1 && date <= 20 && month == "maret")) return Characters().Zodiaks[7]
    if((date >= 22 && date <= 30 && month == "november") || (date >= 1 && date <= 21 && month == "desember")) return Characters().Zodiaks[8]
    if((date >= 23 && date <= 31 && month == "oktober") || (date >= 1 && date <= 21 && month == "november")) return Characters().Zodiaks[9]
    if((date >= 20 && date <= 31 && month == "april") || (date >= 1 && date <= 20 && month == "mei")) return Characters().Zodiaks[10]
    return Characters().Zodiaks[11]
}