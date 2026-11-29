package com.soundbox.qris;

import java.util.HashMap;

final class Apps {
    static final HashMap<String, String> NAMES = new HashMap<>();

    private static void a(String pkg, String nama) { NAMES.put(pkg, nama); }

    static {
        // ---- Dompet digital ----
        a("id.dana", "Dana");
        a("id.dana.business", "Dana Bisnis");
        a("com.gojek.app", "Go Pay");
        a("com.gojek.gopay", "Go Pay");
        a("com.gojek.resto", "Go Biz");
        a("com.gojek.gopaymerchant", "Go Biz");
        a("ovo.id", "O V O");
        a("com.shopee.id", "Shopee Pay");
        a("com.telkom.mwallet", "Link Aja");
        a("com.indosat.isaku", "I Saku");
        a("com.bca.sakuku", "Saku Ku");
        a("com.tokopedia.tkpd", "Tokopedia");
        a("com.tokopedia.sellerapp", "Tokopedia Seller");
        a("com.bukalapak.mitra", "Bukalapak");
        a("com.grab.passenger", "Grab");
        a("com.grabtaxi.passenger", "Grab");
        a("com.doku.wallet", "Doku");
        a("id.co.nobubank.nobu", "Nobu");
        a("com.paypro.paypro", "Pay Pro");
        a("com.finnet.linkaja", "Link Aja");
        a("com.sinarmas.simobiplus", "Sinarmas");
        a("com.kredivo.id", "Kredivo");
        a("id.ottopay.app", "Otto Pay");
        a("com.ottopay.android", "Otto Pay");
        a("id.co.bankmandiri.mandirisakuku", "Mandiri Sakuku");
        a("com.ipaymu.app", "I Pay Mu");
        a("id.co.pos.posaja", "Pos Aja");
        a("com.xendit.app", "Xendit");
        a("id.linkaja.mitra", "Link Aja Mitra");
        a("com.payfazz.android", "Payfazz");
        a("com.bukukas.app", "Buku Kas");
        a("com.bukuwarung", "Buku Warung");
        a("com.qris.moka", "Moka");
        a("com.kasir.pintar", "Kasir Pintar");

        // ---- Bank BUMN ----
        a("id.bmri.livin", "Mandiri Livin");
        a("id.bmri.livinmerchant", "Livin Merchant");
        a("com.bankmandiri.livinmerchant", "Livin Merchant");
        a("com.bankmandiri.mandirionline", "Mandiri Online");
        a("id.co.bri.brimo", "B R I Mo");
        a("id.co.bri.qrisbri", "B R I Merchant");
        a("id.co.bri.brimerchant", "B R I Merchant");
        a("src.com.bni", "B N I");
        a("id.bni.wondr", "Wondr B N I");
        a("id.co.btn.mobilebanking.android", "B T N");
        a("id.co.bankbsi.superapp", "B S I");
        a("co.id.bankbsi.superapp", "B S I");
        a("com.bsm.activity2", "B S I");

        // ---- Bank swasta nasional ----
        a("com.bca", "B C A");
        a("com.bca.mybca.omni.android", "My B C A");
        a("com.bcadigital.blu", "Blu B C A");
        a("id.co.cimbniaga.mobile.android", "C I M B Octo");
        a("id.co.cimb.cimbniaga", "C I M B");
        a("net.myinfosys.PermataMobileX", "Permata");
        a("com.permatabank.permatamobile", "Permata");
        a("id.co.danamon.dbank", "Danamon");
        a("com.danamon.dbank", "Danamon");
        a("id.co.ocbcnisp.onemobile", "O C B C");
        a("com.ocbc.nisp", "O C B C");
        a("id.co.maybank.mobile", "Maybank");
        a("com.maybank2u.id", "Maybank");
        a("com.panin.mobile", "Panin");
        a("id.co.panin.pdm", "Panin");
        a("com.megabank.mmobile", "Bank Mega");
        a("id.co.bankmega.mbanking", "Bank Mega");
        a("com.btpn.dc", "Jenius");
        a("id.co.btpn.btpnwow", "B T P N Wow");
        a("com.bankbtpn.jenius", "Jenius");
        a("com.uob.tmrw.id", "U O B Tomorrow");
        a("id.co.uob.mighty", "U O B");
        a("com.sinarmasbank.simobi", "Sinarmas");
        a("com.bankmuamalat.muamalat", "Muamalat");
        a("id.co.bankmuamalat.mmobile", "Muamalat");
        a("com.bukopin.mobile", "K B Bukopin");
        a("id.co.kbbukopin.kbmobile", "K B Bukopin");
        a("com.bankvictoria.mobile", "Victoria");
        a("com.mnc.bank", "M N C Bank");
        a("com.bankcapital.mobile", "Capital");
        a("com.commonwealthbank.id", "Commonwealth");
        a("com.hsbc.hsbcindonesia", "H S B C");
        a("com.citibank.mobile.citimobileid", "Citi");
        a("com.dbs.id.digibank", "D B S");
        a("com.dbs.id.dbsdigibank", "D B S");
        a("com.sc.mobile.id", "Standard Chartered");
        a("com.anz.id", "A N Z");
        a("com.bankdki.mobile", "Bank D K I");

        // ---- Bank digital ----
        a("com.jago.digitalBanking", "Bank Jago");
        a("id.seabank.seabank", "Sea Bank");
        a("com.seabank.seabank", "Sea Bank");
        a("com.bnc.finance", "Neo Commerce");
        a("com.alloapp.yump", "Allo Bank");
        a("id.aladin.syariah", "Aladin");
        a("com.aladinbank.app", "Aladin");
        a("com.linebank.id", "Line Bank");
        a("id.co.superbank.app", "Super Bank");
        a("com.superbank.id", "Super Bank");
        a("id.co.krom.app", "Krom");
        a("com.krom.bank", "Krom");
        a("com.motionbank.app", "Motion");
        a("id.co.amarbank.app", "Amar Bank");
        a("com.amar.bank", "Amar Bank");
        a("com.digibank.permata", "Permata Me");
        a("com.bankraya.app", "Raya");
        a("com.rayabank.id", "Raya");
        a("com.bankjago.syariah", "Jago Syariah");

        // ---- Bank daerah ----
        a("id.co.bankjatim.mobile", "Bank Jatim");
        a("com.bankjatim.jconnect", "Bank Jatim");
        a("id.co.bankjateng.mobile", "Bank Jateng");
        a("com.bjb.digi", "B J B");
        a("id.co.bankbjb.digi", "B J B");
        a("com.bankdki.jakone", "Jak One");
        a("com.jakone.mobile", "Jak One");
        a("id.co.banksumut.mobile", "Bank Sumut");
        a("com.nagari.mobile", "Bank Nagari");
        a("id.co.banknagari.mobile", "Bank Nagari");
        a("com.bpdbali.mobile", "Bank B P D Bali");
        a("id.co.bpdbali.mobile", "Bank B P D Bali");
        a("com.banksulselbar.mobile", "Bank Sulselbar");
        a("id.co.bankkaltimtara.mobile", "Bank Kaltimtara");
        a("com.bankkalsel.mobile", "Bank Kalsel");
        a("com.bankriaukepri.mobile", "Bank Riau Kepri");
        a("id.co.banklampung.mobile", "Bank Lampung");
        a("com.bankntt.mobile", "Bank N T T");
        a("com.bankpapua.mobile", "Bank Papua");
        a("id.co.bankaceh.mobile", "Bank Aceh");
        a("com.bankdiy.mobile", "Bank B P D D I Y");
        a("com.bankjambi.mobile", "Bank Jambi");
        a("com.banksumselbabel.mobile", "Bank Sumsel Babel");
        a("com.bankbengkulu.mobile", "Bank Bengkulu");
        a("com.bankmaluku.mobile", "Bank Maluku");
        a("com.banksulteng.mobile", "Bank Sulteng");
        a("com.banksultra.mobile", "Bank Sultra");
        a("com.bankkalbar.mobile", "Bank Kalbar");
        a("com.bankkalteng.mobile", "Bank Kalteng");
        a("com.bankbanten.mobile", "Bank Banten");
    }
}
