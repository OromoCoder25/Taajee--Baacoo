package com.taajeebaacoo.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends Activity {

    private final String[] jokes = {
        "Hiriyaan koo gym deeme. Guyyaa tokko booda suuraa gym keessa kaasee profile godhate. Shaakalli isaa suuraa qofa ture!",
        "Abbaan: Maaliif ganama hin kaatu? Ilmi: Hirriibni koo na jaallata; ani isa dhiisuu hin danda'u!",
        "Hiriyaan koo bilbila isaa bade jedhe. Bilbilli isaa harkuma isaa keessa ture; flashlight barbaadaa ture!",
        "Barsiisaan: Maaliif barumsa hin dubbisne? Barataan: Kitaabni koo naaf hin bilbille!",
        "Hiriyaan koo millionaire ta'uu barbaada. Garuu qarshii 10 argannaan nyaata bitata!",
        "Isheen: Ati naaf urgaa gaarii qabdaa? Inni: Eeyyee, soap koo qaalii dha!",
        "Abbaan: Bilbila kee kaa'i! Ilmi: Bilbilli koo silent irra jira; na hin dhagahu!",
        "Hiriyaan koo hojii barbaadaa jira. CV isaa keessatti muuxannoo hirriibaa waggaa 20 barreesse!",
        "Barsiisaan: 2+2 meeqa? Barataan: Wi-Fi yoo jiraate 4; yoo hin jirre hin beeku!",
        "Hiriyaan koo nyaata qopheesse. Nyaanni hin bilchaanne; inni garuu suuraa isaa Facebook irratti maxxanse!",
        "Isheen: Ati nama romantikii dha? Inni: Eeyyee, data koo siif share nan godha!",
        "Abbaan: Maaliif bilbila kee hin deebifne? Ilmi: Battery koo du'e; anis abdii kutadhe!",
        "Hiriyaan koo hojii online hojjetaa jira. Garuu internetiin isaa yeroo hunda boqonnaa irra jira!",
        "Barsiisaan: Maaliif yeroo hunda duubatti teessa? Barataan: Fuulduratti kufuun sodaadha!",
        "Hiriyaan koo qormaataaf qophaa'e. Gaaffii jalqabaa argee, qormaanni isa qopheesse!",
        "Isheen: Ati maaliif calliste? Inni: Yaada koo update gochaa jira!",
        "Abbaan: Maaliif nyaata hin nyaanne? Ilmi: Nyaanni sun na ilaalaa jira; ani isa sodaadhe!",
        "Hiriyaan koo konkolaataa bituu barbaada. Amma suuraa konkolaataa wallpaper godhateera!",
        "Barsiisaan: Maaliif hojii manaa hin fidne? Barataan: Mana koo keessatti dhiise!",
        "Hiriyaan koo yeroo hunda busy jedha. Garuu hojii isaa Facebook irratti online ta'uu qofa!",
        "Isheen: Ati na yaadattaa? Inni: Eeyyee, password koo keessatti maqaa kee qaba!",
        "Abbaan: Maaliif bilbila kee charge hin goone? Ilmi: Charger koo hojii irraa boqote!",
        "Hiriyaan koo diet jalqabe. Fridge banachuun isaa qofa shaakala ta'e!",
        "Barsiisaan: Maaliif barumsa hin hubanne? Barataan: Barumsi Afaan biraa natti dubbate!",
        "Hiriyaan koo suuraa bareedaa kaase. Suuraan isaa bareeda; inni garuu camera duuba dhokate!",
        "Isheen: Ati nama amanamaa dha? Inni: Eeyyee, alarm koo nan amana; garuu hin ka'u!",
        "Hiriyaan koo qarshii qusachuu jalqabe. Guyyaa jalqabaa qarshii hunda sanduuqa bituuf baase!",
        "Barsiisaan: Maaliif deebii hin kennine? Barataan: Deebiin koo network barbaada!",
        "Hiriyaan koo singer ta'uu barbaada. Yeroo sirbu ollaan isaa volume gadi buusa!",
        "Abbaan: Maaliif uffata kee hin dhiqne? Ilmi: Uffanni koo halluu isaa jaallata!",
        "Maaliif hin deebiftu? ... internetiin na dhiise! 🤣"
    };

    private final ArrayList<Integer> shown = new ArrayList<Integer>();
    private final Set<String> favorites = new HashSet<String>();

    private SharedPreferences prefs;
    private TextView jokeText, countText;
    private Button favoriteButton;
    private int index = 0;
    private boolean favoritesOnly = false;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        prefs = getSharedPreferences("taajee_baaco", MODE_PRIVATE);
        favorites.addAll(prefs.getStringSet(
            "favorites", new HashSet<String>()
        ));

        showAllJokes();
        buildScreen();
    }

    private void buildScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 24, 20, 20);
        root.setBackgroundColor(Color.rgb(25, 24, 45));

        TextView title = new TextView(this);
        title.setText("😂 TAAJEE BAACOO 😂");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Qoosaa Afaan Oromoo • Dargaggootaaf");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        countText = new TextView(this);
        countText.setTextColor(Color.rgb(220, 205, 255));
        countText.setGravity(Gravity.CENTER);
        countText.setTextSize(15);

        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1, -2);
        cp.setMargins(0, 18, 0, 8);
        root.addView(countText, cp);

        ScrollView scroll = new ScrollView(this);

        jokeText = new TextView(this);
        jokeText.setTextColor(Color.WHITE);
        jokeText.setTextSize(22);
        jokeText.setGravity(Gravity.CENTER);
        jokeText.setPadding(20, 30, 20, 30);
        jokeText.setBackground(makeShape(
            Color.rgb(48, 42, 72), 18
        ));

        scroll.addView(jokeText);
        root.addView(scroll,
            new LinearLayout.LayoutParams(-1, 0, 1));

        favoriteButton = makeButton("♡ Jaallatamaa godhi");
        root.addView(favoriteButton);

        favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleFavorite();
            }
        });

        LinearLayout nav = new LinearLayout(this);

        Button previous = makeButton("← Duraa");
        Button next = makeButton("Itti aanu →");

        nav.addView(previous,
            new LinearLayout.LayoutParams(0, -2, 1));
        nav.addView(next,
            new LinearLayout.LayoutParams(0, -2, 1));

        root.addView(nav);

        previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                move(-1);
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                move(1);
            }
        });

        LinearLayout bottom = new LinearLayout(this);

        Button favs = makeButton("♥ Jaallatamoo");
        Button all = makeButton("Qoosaa hunda");
        Button share = makeButton("Qoodi ↗");

        bottom.addView(favs,
            new LinearLayout.LayoutParams(0, -2, 1));
        bottom.addView(all,
            new LinearLayout.LayoutParams(0, -2, 1));
        bottom.addView(share,
            new LinearLayout.LayoutParams(0, -2, 1));

        root.addView(bottom);

        favs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites();
            }
        });

        all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAllJokes();
            }
        });

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareJoke();
            }
        });

        setContentView(root);
        refresh();
    }

    private GradientDrawable makeShape(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        return shape;
    }

    private Button makeButton(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setBackground(makeShape(
            Color.rgb(90, 55, 150), 25
        ));
        return b;
    }

    private void showAllJokes() {
        shown.clear();

        for (int i = 0; i < jokes.length; i++) {
            shown.add(i);
        }

        favoritesOnly = false;
        index = 0;

        if (jokeText != null) {
            refresh();
        }
    }

    private void showFavorites() {
        shown.clear();

        for (int i = 0; i < jokes.length; i++) {
            if (favorites.contains(String.valueOf(i))) {
                shown.add(i);
            }
        }

        favoritesOnly = true;
        index = 0;
        refresh();

        if (shown.size() == 0) {
            Toast.makeText(this,
                "Amma qoosaan jaallatamoo hin jiru.",
                Toast.LENGTH_SHORT).show();
        }
    }

    private void refresh() {
        if (jokeText == null ||
            countText == null ||
            favoriteButton == null) {
            return;
        }

        if (shown.size() == 0) {
            jokeText.setText(
                "Qoosaan asitti hin jiru. Qoosaa jaallatamaa tokko kuusi ykn qoosaa hunda bani."
            );
            countText.setText("0 / 0");
            favoriteButton.setText("♡ Jaallatamaa godhi");
            return;
        }

        if (index < 0) {
            index = shown.size() - 1;
        }

        if (index >= shown.size()) {
            index = 0;
        }

        int jokeId = shown.get(index);

        jokeText.setText(jokes[jokeId]);
        countText.setText(
            (index + 1) + " / " + shown.size()
        );

        favoriteButton.setText(
            favorites.contains(String.valueOf(jokeId))
            ? "♥ Jaallatamoo keessaa baasi"
            : "♡ Jaallatamaa godhi"
        );
    }

    private void move(int amount) {
        if (shown.size() == 0) {
            return;
        }

        index += amount;

        if (index < 0) {
            index = shown.size() - 1;
        }

        if (index >= shown.size()) {
            index = 0;
        }

        refresh();
    }

    private void toggleFavorite() {
        if (shown.size() == 0) {
            return;
        }

        int id = shown.get(index);
        String key = String.valueOf(id);

        if (favorites.contains(key)) {
            favorites.remove(key);

            Toast.makeText(this,
                "Jaallatamoo keessaa ba'e",
                Toast.LENGTH_SHORT).show();

            if (favoritesOnly) {
                shown.remove(index);

                if (index >= shown.size()) {
                    index = shown.size() - 1;
                }
            }

        } else {
            favorites.add(key);

            Toast.makeText(this,
                "Jaallatamoo keessatti kuufame",
                Toast.LENGTH_SHORT).show();
        }

        prefs.edit()
            .putStringSet("favorites",
                new HashSet<String>(favorites))
            .apply();

        refresh();
    }

    private void shareJoke() {
        if (shown.size() == 0) {
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");

        intent.putExtra(
            Intent.EXTRA_TEXT,
            jokes[shown.get(index)] +
            "\n\n— Taajee Baacoo 😂"
        );

        startActivity(
            Intent.createChooser(intent, "Qoosaa qoodi")
        );
    }
    }
