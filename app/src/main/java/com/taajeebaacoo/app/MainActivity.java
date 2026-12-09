package com.taajeebaacoo.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.Intent;
import android.content.SharedPreferences;
import android.app.AlertDialog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends Activity {

    int purple = Color.rgb(35, 25, 65);
    int yellow = Color.rgb(255, 205, 50);

    LinearLayout root;
    TextView jokeView, countView;
    Button favButton;

    int current = 0;

    SharedPreferences prefs;

    String[] jokes = {

        "Hiriyaan koo gym deeme. Guyyaa tokko qofa booda body builder ta'uu barbaade. 😂",
        "Abbaan: Mana barumsaa maal baratte? Ilmi: Bilbila koo charge gochuu baradhe.",
        "Isheen: Ati naaf urgaa gaarii qabdaa? Inni: Eeyyee, perfume koo maqaan isaa qarshii 5 dha.",
        "Hiriyaan koo password isaa dagate. Bilbilli isaa illee isa hin beekne.",
        "Ani hojii barbaada. Hojii barbaaduunis hojii natti ta'e.",
        "Abbaan: Maaliif hin dubbifne? Ilmi: Kitaabni koo na hin dubbifne.",
        "Isheen: Ati maaliif single? Inni: WiFi koo password qaba.",
        "Hiriyaan koo millionaire ta'uu barbaada. Amma garuu qarshii 10 liqeeffata.",
        "Ani nyaata qopheesse. Namni hundi mana keessaa bahe.",
        "Abbaan: Bilbila kee kaa'i! Ilmi: Bilbilli koo na hin dhageenye.",
        "Hiriyaan koo gym deeme. Guyyaa itti aanu siree irraa ka'uu dadhabe.",
        "Isheen: Na jaallattaa? Inni: Battery koo 1% irra jira.",
        "Ani ganama ka'uuf alarm shan kaa'e. Hundi isaanii na caalaa rafan.",
        "Hiriyaan koo chef dha. Garuu bishaan bilcheessuun isa rakkisa.",
        "Abbaan: Maaliif yeroo hunda bilbila ilaalla? Ilmi: Sa'aatii koo keessa jira.",
        "Ani qarshii qusachuuf murteesse. Amma nyaata illee hin nyaadhu.",
        "Hiriyaan koo singer dha. Garuu sareen mana isaa keessa baqatti.",
        "Isheen: Ati nama romantic dha? Inni: Eeyyee, WiFi siif banuu danda'a.",
        "Namni tokko gym deeme. Trainer: Maal barbaadda? Inni: Suuraa koo jijjiiruu.",
        "Ani bilbila koo silent godhe. Amma namni hundi na waama.",
        "Abbaan: Mana qulqulleessi! Ilmi: Google irratti barbaadaa?",
        "Hiriyaan koo hojii online jalqabe. Amma online jira, hojii garuu hin qabu.",
        "Isheen: Maaliif na hin bilbilne? Inni: Bilbilli koo na bira hin jiru.",
        "Ani coffee dhuguuf deemee. Kaffaltiin isaa na dammaqse.",
        "Hiriyaan koo football taphata. Garuu kubbaa isaa hin qabu.",
        "Abbaan: Maaliif barumsa hin deemne? Ilmi: Barumsi na hin waamne.",
        "Ani millionaire ta'uuf yaade. Hiriyyaan koo yaada koo liqeeffate.",
        "Isheen: Ati maal nyaatta? Inni: Nyaata bilisaa.",
        "Hiriyaan koo nama cimaa dha. Garuu mosquito isa sodaachisa.",
        "Ani suuraa bareedaa kaase. Camera koo na galateeffate.",
        "Abbaan: Maaliif hirriba dheeraa rafte? Ilmi: Abjuu koo xumuraa ture.",
        "Hiriyaan koo konkolaataa qaba. Garuu boba'aan hin qabu.",
        "Ani hojii barbaada. Hojii koo jalqabaa hirriba dha.",
        "Isheen: Maaliif calliste? Inni: Data koo dhume.",
        "Hiriyaan koo doctor ta'uu barbaada. Amma mataa isaa qofa qorata.",
        "Abbaan: Mana keessaa maal hojjette? Ilmi: WiFi barbaade.",
        "Ani nyaata bilisaa dhaga'e. Garuu teessoo hin arganne.",
        "Hiriyaan koo millionaire dha. Qarshii isaa abjuu keessa qaba.",
        "Isheen: Ati nama amanamaa dha? Inni: Password koo siif hin kennu.",
        "Ani yeroo hunda gym nan deema. Garuu karaa isaa qofan beeka.",
        "Abbaan: Maaliif bilbila kee hin deebifne? Ilmi: Bilbilli koo boqonnaa irra ture.",
        "Hiriyaan koo barataa cimaa dha. Garuu exam isa sodaachisa.",
        "Ani internet barbaade. Internetis na barbaade.",
        "Isheen: Ati na yaadattaa? Inni: Battery koo 2% dha.",
        "Hiriyaan koo nyaata jaallata. Nyaannis isa hin jaallatu.",
        "Ani hirriba koo sirreessuuf sa'aatii kaa'e. Sa'aatiin na caalaa rafe.",
        "Abbaan: Qarshiin kee eessa jira? Ilmi: Bankii keessa. Bankiin garuu na hin beekne.",
        "Hiriyaan koo fitness nan jedha. Bilbilli isaa 1% irra jira.",
        "Ani barumsa dubbisuuf taa'e. Kitaabni na ilaalee rafee.",
        "Isheen: Ati maaliif na hin argine? Inni: Glass koo mana ture.",
        "Hiriyaan koo hojii online hojjechuu barbaada. Amma hojii malee online jira.",
        "Ani ganama ka'uuf waadaa gale. Ganamni garuu na hin amanne.",
        "Abbaan: Maaliif qarshii hin qusanne? Ilmi: Suuqiin na waame.",
        "Hiriyaan koo chef dha. Bishaan qofa bilcheessa.",
        "Isheen: Ati maaliif na hin dhageenye? Inni: Earphone koo dhaga'aa ture.",
        "Ani nyaata qopheesse. Sareen koo nyaata koo qopheeffate.",
        "Hiriyaan koo billionaire ta'uu barbaada. Amma garuu zero dha.",
        "Abbaan: Maaliif yeroo hunda kolfita? Ilmi: Fuula kee arge.",
        "Ani password koo jijjiire. Amma ofii koo illee seenuu hin danda'u.",
        "Hiriyaan koo singer dha. Sareen ollaa isaa fan isaa ti.",
        "Isheen: Naaf maal fidde? Inni: Jaallala fi qarshii hin qabu.",
        "Ani bilbila koo haaromse. Garuu jireenyi koo hin haaromfanne.",
        "Abbaan: Maaliif hojii hin hojjanne? Ilmi: Hojii na hin filanne.",
        "Hiriyaan koo qarshii qusata. Garuu suuqii arginaan qusannaan dhuma.",
        "Ani nama cimaa ta'uu barbaada. Garuu sireen koo na hidhe.",
        "Isheen: Ati nama gaarii dha? Inni: Maatii koo gaafadhu.",
        "Hiriyaan koo konkolaataa bituuf jira. Amma miila isaa irratti imala.",
        "Ani film ilaaluuf taa'e. Filmichi na ilaalee dhume.",
        "Abbaan: Maaliif nyaata hin nyaanne? Ilmi: Suuraa isaa qofan ilaale.",
        "Hiriyaan koo barataa cimaa dha. Exam garuu isa hin beekne.",
        "Ani hojii barbaaduuf CV qopheesse. CV koo hojii argate, ani hin arganne.",
        "Isheen: Ati na jaallattaa? Inni: WiFi koo siif kennuu danda'a.",
        "Hiriyaan koo gym deeme. Amma daandii gym qofaan beekama.",
        "Ani qarshii argadhe. Guyyaa itti aanu qarshiin na dhiise.",
        "Abbaan: Bilbila kee cufi! Ilmi: Ani bilbila hin qabu, smartphone qaba.",
        "Hiriyaan koo millionaire ta'uuf ka'e. Amma siree irraa ka'uu hin dandeenye.",
        "Ani nyaata bituuf bahe. Qarshiin koo karaa irratti bade.",
        "Isheen: Ati maal hojjetta? Inni: Hojii barbaada.",
        "Hiriyaan koo nama beekamaa ta'uu barbaada. Amma sareen isaa isa beeka.",
        "Abbaan: Maaliif yeroo hunda rafte? Ilmi: Hirribni koo na jaallata.",
        "Ani gym deeme. Dumbbell na argee ofii isaatii ol ka'e.",
        "Hiriyaan koo hojii qaba. Hojii isaa hirriba eeguu dha.",
        "Isheen: Ati maaliif hin dhufne? Inni: Map koo na dogoggorse.",
        "Ani bilbila koo silent godhe. Amma haati koo sirna alarm taate.",
        "Abbaan: Qarshii meeqa qabda? Ilmi: Lakkoofsa isaa hin beeku, zero hedduu qaba.",
        "Hiriyaan koo chef ta'uu barbaada. Garuu hanqaaquu cabsuu sodaata.",
        "Ani barumsa dubbise. Garuu barumsi ana hin dubbifne.",
        "Isheen: Maaliif yeroo hunda kolfita? Inni: Rakkoon koo na kolfisiisa.",
        "Hiriyaan koo nama romantic dha. Rose bituuf bahee onion fide.",
        "Ani hojii jalqabuuf murteesse. Hojii koo boru nan jalqaba.",
        "Abbaan: Maaliif bilbila kee hin deebifne? Ilmi: Call koo dhume.",
        "Hiriyaan koo football taphata. Kubbaa garuu yeroo hunda bade.",
        "Ani millionaire ta'uu barbaada. Qarshiin koo garuu na hin deeggaru.",
        "Isheen: Ati nama sportii jaallattu dha? Inni: TV irratti qofa.",
        "Hiriyaan koo barumsa jaallata. Garuu exam isa hin jaallatu.",
        "Ani nyaata qopheessuuf ka'e. Garuu nyaanni na qopheesse.",
        "Abbaan: Maaliif mana hin qulqulleessine? Ilmi: Dustbin koo vacation irra jira.",
        "Hiriyaan koo password isaa dagate. Amma bilbilli isaa nama biraa fakkaata.",
        "Ani ganama ka'uuf waadaa gale. Amma galgala ta'e.",
        "Isheen: Ati naaf maal kennita? Inni: Advice bilisaa.",
        "Hiriyaan koo billionaire ta'uuf jira. Garuu qarshii busii hin qabu.",
        "Ani hojii online jalqabe. Internet na dhiise.",
        "Abbaan: Maaliif hirriba keessa kolfita? Ilmi: Abjuu koo keessatti qarshii qaba.",
        "Hiriyaan koo nama cimaa dha. Garuu mosquito xiqqaan isa injifate.",
        "Ani bilbila koo haaromse. Amma rakkoon isaa haaraa ta'e."

    };

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        prefs = getSharedPreferences("taajee", MODE_PRIVATE);

        showHome();
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(25);
        return d;
    }

    TextView makeText(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setPadding(15, 15, 15, 15);
        return t;
    }

    Button makeButton(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackground(shape(Color.rgb(90, 55, 150)));
        return b;
    }

    void addButton(LinearLayout row, Button b) {
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0, 55, 1);
        p.setMargins(5, 5, 5, 5);
        row.addView(b, p);
    }

    void showHome() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(15, 20,
