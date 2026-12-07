package com.taajeebaacoo.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.*;
import java.util.*;

public class MainActivity extends Activity {
    final int purple=Color.rgb(29,24,55), yellow=Color.rgb(255,193,7);
    LinearLayout root; TextView jokeView,countView; ArrayList<String> jokes=new ArrayList<>();
    ArrayList<Integer> visible=new ArrayList<>(); int index=0; boolean favoritesOnly=false;
    android.content.SharedPreferences prefs;

    @Override public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("taajee",MODE_PRIVATE); getWindow().setStatusBarColor(purple); getWindow().setNavigationBarColor(purple); loadJokes(); showHome();}
    void loadJokes(){
        String[] data={
          "Hiriyaan koo gym deeme. Guyyaa tokko booda dhufe; maaliif? Uffata ispoortii bitatee ture! 😂",
          "Bilbilli koo na caalaa jaalallee qaba. Ani garuu password isaa qofa beeka! 🤣",
          "Hiriyaan koo dureessa ta'uu barbaada; garuu qarshii 10 liqeeffachuuf na barbaada! 😅",
          "Isheen: ‘Na jaallattaa?’ Inni: ‘Eeyyee.’ Isheen: ‘Hangam?’ Inni: ‘Hanga dataan dhumutti!’ 😂",
          "Barsiisaan: ‘Maaliif barumsa hin dubbifne?’ Barataan: ‘Kitaabni koo boqonnaa keessa jira!’ 🤣",
          "Hiriyaan: ‘Ani ganama ka'ee fiiguu jalqabe.’ Ani: ‘Eessa ga'e?’ Inni: ‘Siree irraa gara fridge!’ 😆",
          "Abbaan: ‘Maaliif bilbila kee yeroo hunda ila alta?’ Ilmi: ‘Carraan koo online ta'uu danda'a!’ 😂",
          "Isheen: ‘Ati nama tasgabbaa'aa dha.’ Inni: ‘Eeyyee, hanga Wi-Fi citeetti!’ 😜",
          "Hiriyaan koo hojii barbaada. Garuu hojii isa barbaadu hin barbaadu! 🤣",
          "Ani nyaata hir'isuuf murteesse. Har'a nyaata lama qofa nyaadhe: ganama fi galgala… yeroo sadii sadii! 😅",
          "Namni tokko: ‘Maallaqni gammachuu hin fidu.’ Ani: ‘Mee naaf kenni, ani qorachuun barbaada!’ 😂",
          "Hiriyaan koo sa'aatii bitate. Amma yeroo hunda ‘yeroon koo dhufe’ jedha; garuu hin dhufu! 🤣",
          "Jaalalleen koo ‘naaf bilbili’ naan jette. Bilbile; amma bilbila koo ishee harkaa deebisuuf eeggachaan jira! 😂",
          "Hiriyyaan koo ‘ani silent mode keessa jira’ jedhe. Bilbilli isaa qofa osoo hin taane inni mataan isaa callise! 😆",
          "‘Maaliif yeroo hunda kolfita?’ naan jedhan. ‘Baankii koo ilaalee boo'uun hin danda'u!’ jedhe. 🤣",
          "Isheen: ‘Ati naaf urgaa gaarii qabdaa?’ Inni: ‘Eeyyee, perfume koo maqaan isaa “budget” dha!’ 😜",
          "Hiriyaan koo password isaa ‘incorrect’ godhate. Yeroo dagatu bilbilli ‘password incorrect’ jedhee isa yaadachiisa! 😂",
          "Ani hojii jalqabuuf kaka'umsa barbaada. Kaka'umsi immoo hojii jalqabuuf na eeggata! 😅",
          "Hiriyyaan koo suuraa 100 kaase; isa tokko illee hin jaallanne. Bilbilli isaa garuu ‘storage full’ jedhee gammade! 🤣",
          "‘Ati maaliif single?’ naan jedhan. ‘Wi-Fi koo illee yeroo hunda nama biraa waliin walitti hin hidhamu!’ 😂",
          "Hiriyaan koo yeroo hunda ‘boru nan jalqaba’ jedha. Boruun isaa waggaa lama guute! 😆",
          "Isheen: ‘Na yaadattaa?’ Inni: ‘Eeyyee, yeroo dataan koo dhumu si yaadadha!’ 😂",
          "Ani sa'aatii 5f baradhe. Garuu sa'aatii 5 keessaa daqiiqaa 4 qofa kitaaba ilaale! 🤣",
          "Hiriyaan koo ‘qarshii hin qabu’ jedhee nyaata na gaafate. Nyaata booda ‘ani nyaata qofa hin qabu’ jedhe! 😅",
          "Abbaan: ‘Bilbila kee kaa'i!’ Ilmi: ‘Tole abbaa, garuu eenyu naaf deebisa?’ 😂",
          "Namni tokko gara gym deeme, trainer ‘goal kee maali?’ jedhe. ‘Mana keessaa gara fridge deemuu salphisuudha!’ jedhe. 🤣",
          "Jaalalli ija hin qabu jedhama; garuu baasiin isaa baay'ee ifa! 😜",
          "Hiriyaan koo ‘ani millionaire ta'a’ jedhe. Amma million yaada qaba; qarshii tokko hin qabu! 😂",
          "Ani bilbila koo charge godhe. Amma anatu humna hin qabu! 😅",
          "‘Maaliif hin deebiftu?’ naan jedhan. ‘Deebii koo barbaadaa jira; internetiin na dhiise!’ 🤣"
          "Hiriyaan koo ‘ani yeroo hin qabu’ jedha. Garuu status WhatsApp sa'aatii guutuu ilaala! 😂",
          "Isheen: ‘Ati nama amanamaa dha?’ Inni: ‘Eeyyee, password koo illee ofii koo dagadha!’ 🤣",
          "Barsiisaan: ‘Deebiin kee eessa?’ Barataan: ‘Yaada koo keessa jira, garuu karaa ba'uu dide!’ 😅",
          "Ani hojii barbaacha CV qopheesse. Muuxannoo koo keessatti ‘hirriba cimaa’ barreesse! 😂",
          "Hiriyaan koo ‘fitness nan jalqaba’ jedhe. Jalqaba nyaata isaa xumuree boqote! 🤣",
          "Bilbilli koo 1% irra ga'e. Ani immoo 1% humna qaba! 😭😂",
          "Isheen: ‘Maaliif yeroo hunda online?’ Inni: ‘Offline ta'uun koo nama hin hawwatu!’ 😜",
          "Hiriyaan koo ‘ani nama cimaa dha’ jedha. Garuu alarm ganamaa injifachuu hin dandeenye! 😂",
          "Abbaan: ‘Barumsi akkam?’ Ilmi: ‘Gaarii, garuu barsiisaan koo gaaffii baay'ee qaba!’ 🤣",
          "Ani qarshii qusachuuf murteesse. Amma wanti ani bitadhu yaada qofa! 😅",
          "Hiriyaan koo bilbila haaraa bite. Wanti duraa inni godhe bilbila duraanii irratti suuraa isaa kaasuudha! 😂",
          "Isheen: ‘Ati nama romantikii dha?’ Inni: ‘Eeyyee, yeroo data naaf ergitu sirba siif nan erga!’ ❤️🤣",
          "Namni tokko ‘jireenyi gabaabaa dha’ jedhe. Ani immoo vacation dheeraa barbaada! 😆",
          "Ani ganama ka'uuf alarm shan kaa'e. Hundi isaanii waliin naaf boo'anii dhaabbatan! 😂",
          "Hiriyaan koo ‘ani chef dha’ jedha. Nyaata isaa nyaachuun garuu qorannoo obsaati! 🤣",
          "Isheen: ‘Naaf dhugaa dubbadhu.’ Inni: ‘Dhugaan bilbila kee charge hin qabu!’ 😅",
          "Ani kitaaba dubbisuuf taa'e. Fuula jalqabaa irratti hirribni na simate! 😂",
          "Hiriyaan koo ‘boru gym nan deema’ jedha. Boruun isaa guyyaa ayyaanaa ta'e! 🤣",
          "Abbaan: ‘Maaliif qarshii kee fixxe?’ Ilmi: ‘Ani hin fixne, qarshiin na dhiisee deeme!’ 😂",
          "Jaalalleen koo ‘naaf kennaa bitii’ jette. Ani sticker heart erge; gammachuu ishee hin tilmaamu! 😜",
          "Hiriyaan koo bilbila isaa dhabe. Bilbila biraa irraa bilbilee, bilbilli dhabe sun busy ture! 🤣",
          "Ani nyaata qopheesse. Namni hundi bishaan dhuguu filate! 😂",
          "Barsiisaan: ‘Ati maaliif duubatti taafta?’ Barataan: ‘Fuuldurri koo hin qophoofne!’ 😅",
          "Hiriyaan koo ‘ani millionaire dha’ jedhe. Million yaada qaba, qarshii immoo zero! 😂",
          "Isheen: ‘Ati naaf yeroo qabdaa?’ Inni: ‘Eeyyee, yeroo bilbilli koo charge keessa jiru!’ 🤣",
          "Ani suuraa bareedaa kaasuuf yaale. Cameraan koo dhugaa koo qofa agarsiise! 😭😂",
          "Hiriyaan koo yeroo hunda gorsa kenna. Garuu jireenya isaa irratti update hin godhu! 🤣",
          "Namni tokko ‘jabaadhu’ naan jedhe. Ani jabaadhee siree irratti ciise! 😆",
          "Ani qarshii liqeeffadhe. Amma nama na liqeessise waliin wal arguuf karaa biraa deema! 😂",
          "Isheen: ‘Ati maal yaadaa jirta?’ Inni: ‘Nyaata guyyaa boruu!’ 🤣",
          "Hiriyaan koo ‘ani singer dha’ jedha. Ollaan garuu mana irraa baqatee deema! 🎤😂",
          "Ani yeroo baradhu bilbilli na waama. Yeroo bilbila ilaalu kitaabni na waama! 😅",
          "Abbaan: ‘Mana qulqulleessi.’ Ilmi: ‘Tole, mana keessaa nan ba'a!’ 🤣",
          "Hiriyaan koo ‘ani nama callisaa’ jedha. Voice note isaa daqiiqaa 8 dha! 😂",
          "Isheen: ‘Ati naaf miss gootaa?’ Inni: ‘Eeyyee, yeroo Wi-Fi hin jirre!’ 😜",
          "Ani diet jalqabe. Fridge na argee ‘maal si godhe?’ naan jedhe! 😂",
          "Hiriyaan koo hojii online barbaada. Garuu online ta'ee hojii irraa fagaata! 🤣",
          "Barsiisaan: ‘Gaaffii qabdaa?’ Barataan: ‘Eeyyee, yeroo boqonnaa yoom?’ 😆",
          "Bilbilli koo storage full jedhe. Ani immoo yaada koo delete gochuu hin danda'u! 😂",
          "Hiriyaan koo ‘ani nama punctual’ jedha. Garuu yeroo isaa yeroo biraa irraa fudhata! 🤣",
          "Ani kophee fiigichaa bite. Amma kopheen qofa fiiga, ani mana keessa jira! 😅",
          "Isheen: ‘Ati naaf maal fidda?’ Inni: ‘Jaalala.’ Isheen: ‘Data hin qabduu?’ 😂",
          "Hiriyaan koo ‘qarshii naaf ergi’ jedhe. Ani emoji 🙏 erge; inni ‘bankii kee eessa?’ naan jedhe! 🤣",
          "Ani bilbila koo silent godhe. Amma rakkoon koo illee silent ta'uu qaba! 😜",
          "Namni tokko ‘carraan siif dhufa’ jedhe. Ani balbala banaa taa'ee eeggachaan jira! 😂",
          "Hiriyaan koo ‘ani chef YouTube’ dha. Recipe ilaalee nyaata ajaja! 🤣",
          "Isheen: ‘Ati nama bareedaa dha.’ Inni: ‘Filter malee moo?’ 😅",
          "Ani hojii koo jalqabuuf coffee dhughe. Amma hojii irra caalaa coffee barbaada! 😂",
          "Abbaan: ‘Maaliif bilbila irratti kolfita?’ Ilmi: ‘Bankiin koo balance erge!’ 🤣",
          "Hiriyaan koo ‘ani nama sportii’ jedha. Kubbaa TV irratti hordofa! ⚽😂",
          "Ani hirriba koo sirreessuuf sa'aatii kaa'e. Hirribni garuu schedule koo hin kabajne! 😴",
          "Isheen: ‘Ati naaf sirba barreessitaa?’ Inni: ‘Eeyyee, garuu data naaf bitii!’ 🎶😂",
          "Hiriyaan koo ‘ani millionaire ta'uuf jira’ jedha. Amma gara mana nyaataa deemee menu qofa ilaala! 🤣",
          "Ani yeroo hojii barbaadu, hojii na barbaadu hin arganne. Wal barbaadaa jirra! 😅",
          "Barsiisaan: ‘Maaliif assignment hin fidne?’ Barataan: ‘Printer koo na waliin walii galuu dide!’ 😂",
          "Hiriyaan koo ‘ani nama serious’ jedha. Filter puppy itti godhi, seriousummaan bade! 🤣",
          "Ani bilbila koo haaromsuuf update godhe. Rakkoon koo garuu version durii dha! 😆",
          "Isheen: ‘Ati naaf yeroo meeqa yaadda?’ Inni: ‘Yeroo hundaa, keessumaa yeroo nyaata!’ 😂",
          "Hiriyaan koo ‘ani chef’ jedha. Boba'aa bobaasee bishaan qofa danfisa! 🤣",
          "Ani hojii guyyaa har'aa boru nan hojjedha. Boruun immoo guyyaa biraatti dabarsa! 😅",
          "Abbaan: ‘Maaliif yeroo dheeraa hirribda?’ Ilmi: ‘Abjuu koo keessatti hojii qaba!’ 😂",
          "Hiriyaan koo password isaa cimaa godhe. Amma inni mataan isaa seenuu hin dandeenye! 🤣",
          "Ani suuraa profile jijjiire. Hiriyoonni koo ‘eenyu kana?’ naan jedhan! 😜",
          "Isheen: ‘Ati nama qajeelaa dha?’ Inni: ‘Eeyyee, garuu karaa nyaataatti qaxxaamura!’ 😂",
          "Hiriyaan koo ‘ani hojii jalqabe’ jedhe. Guyyaa jalqabaa irratti boqonnaa fudhate! 🤣",
          "Ani qarshii qusachuuf wallet koo dhokse. Amma ani mataan koo eessa akka jiru hin beeku! 😅",
          "Barsiisaan: ‘Barataan cimaa eenyu?’ Hundi isaanii bilbila isaanii cimsanii qabatan! 😂",
          "Hiriyaan koo ‘ani nama beekkamaa ta'a’ jedhe. Amma maatiin isaa qofa isa beeka! 🤣",
          "Ani nyaata qoodachuuf hiriyyaa waame. Inni dhufe, nyaata koo qofa fudhatee deeme! 😂",
          "Isheen: ‘Ati naaf dhugaa dubbadhu, bareedduu dha?’ Inni: ‘Dhugaa moo nageenya koo?’ 😅",
          "Hiriyaan koo yeroo hunda ‘coming’ jedha. Amma waggaa lamaaf karaa irra jira! 🤣",
          "Ani alarm koo dhaabe. Amma alarm naaf bilbilee ‘maal taate?’ jedha! 😂",
          "Namni tokko ‘ofitti amanamummaa qabaadhu’ naan jedhe. Ani bankii koo ilaalee amantaa dhabe! 😭",
          "Hiriyaan koo ‘ani chef dha’ jedhe. Nyaanni isaa nama gara restaurantitti ari'a! 🤣",
          "Ani barumsa online irratti hirmaadhe. Camera cufee hirriba banadhe! 😴😂",
          "Isheen: ‘Ati naaf maal taata?’ Inni: ‘Customer yeroo data bitu!’ 😜",
          "Hiriyaan koo ‘ani nama sportii’ jedha. Step counter isaa siree irraa gara fridge qofa lakkaa'a! 😂",
          "Ani bilbila koo qulqulleesse. Appii hin fayyadamne 40 keessaa 39 haqame; tokko calculator! 🤣",
          "Abbaan: ‘Maaliif hojii hin hojjenne?’ Ilmi: ‘Ani yaada hojii hojjechuu irratti hojjechaa ture!’ 😂",
          "Hiriyaan koo ‘ani nama romantic’ jedha. Jaalallee isaaf ‘good night’ ergee, ganama ‘seen’ ilaala! 🤣",
          "Ani yeroo hunda ‘amma nan dhufa’ jedha. Garuu qaamni koo ammallee mana keessa jira! 😅",
          "Isheen: ‘Ati naaf bilbila?’ Inni: ‘Eeyyee, garuu bilbilli koo naaf hin deebisu!’ 😂",
          "Hiriyaan koo qarshii liqeeffate. Amma maqaa koo yeroo argu network dhaba! 🤣",
          "Ani nyaata qopheessuuf YouTube bane. Video xumure, nyaanni garuu hin jalqabne! 😂",
          "Barsiisaan: ‘Ati maal baratte?’ Barataan: ‘Yeroo boqonnaa itti fayyadamuu!’ 😆",
          "Hiriyaan koo ‘ani nama millionaire’ jedha. Wallet isaa keessatti receipt qofa jira! 🤣",
          "Ani yeroo hojii jalqabu, hirribni ‘mee daqiiqaa shan’ naan jedha. Daqiiqaan shan sun sa'aatii ta'a! 😂",
          "Isheen: ‘Ati naaf kennaa maal bitte?’ Inni: ‘Battery 100% siif guute!’ 🔋🤣",
          "Hiriyaan koo ‘ani nama cimaa’ jedha. Mosquito tokko garuu halkan guutuu isa moo'e! 😂",
          "Ani yeroo selfie kaasu, cameraan ‘please try again’ naan jedha! 😅",
          "Abbaan: ‘Maaliif mana barumsaa irraa duubatti hafte?’ Ilmi: ‘Karaan koo loading ture!’ 🤣",
          "Hiriyaan koo ‘ani hojii barbaada’ jedha. Garuu hojii argate yeroo hojii jalqabu hin argamu! 😂",
          "Ani coffee dhugnaan dammaqa jedheen yaade. Amma coffee fi ani waliin hirriba eegna! 😴",
          "Isheen: ‘Ati naaf yeroo qabdaa?’ Inni: ‘Calendar koo guutuu dha, garuu siif blank nan godha!’ ❤️😂",
          "Hiriyaan koo ‘ani nama qabeenya qabu’ jedha. Qabeenyi isaa followers 2k dha! 🤣",
          "Ani bilbila koo dhokse. Bilbilli koo alarm dhaabee bakka isaa natti hima! 😂",
          "Namni tokko ‘carraa kee barbaadi’ naan jedhe. Ani pillow jala ilaale; achi keessa hin jiru! 😆",
          "Hiriyaan koo ‘ani nama beekumsa qabu’ jedha. Google illee yeroo tokko isa gaafata! 🤣",
          "Ani yeroo nyaata nyaadhu, diet koo na ilaalee unfollow na godhe! 😂",
          "Isheen: ‘Ati naaf jaalala qabdaa?’ Inni: ‘Eeyyee, garuu Wi-Fi caalaa si hin jaalladhu!’ 😜",
          "Hiriyaan koo ‘ani ganama 5 ka'a’ jedha. Garuu galgala 5tti ka'ee dogoggora hubate! 🤣",
          "Ani hojii xumuruuf laptop bane. Laptopiin update jalqabe; hojii koo boqonnaa argate! 😂",
          "Abbaan: ‘Maaliif qarshii hin qusanne?’ Ilmi: ‘Qarshiin yeroo na argu baqataa jira!’ 😅",
          "Hiriyaan koo ‘ani nama qajeelaa’ jedha. GPS isaa illee karaa isaatti amanuu dide! 🤣",
          "Ani suuraa bareedaa barbaade. Cameraan koo ragaa jireenyaa qofa naaf kenne! 😂",
          "Isheen: ‘Ati na yaadatta?’ Inni: ‘Eeyyee, notification kee yeroo dhufu!’ ❤️🤣",
          "Hiriyaan koo ‘ani chef’ jedha. Nyaata isaa nyaachuun nama gara manaatti deebisa! 😆",
          "Ani qarshii qusachuuf shopping hin deemne. Online shopping na argate! 😂",
          "Barsiisaan: ‘Maaliif hin dubbifne?’ Barataan: ‘Kitaabni koo naaf hin dubbifne!’ 🤣",
          "Hiriyaan koo ‘ani nama nama hawwatu’ jedha. Garuu Wi-Fi isaa qofa nama hawwata! 😂",
          "Ani hojii barbaacha email erge. Inbox koo deebii osoo hin taane spam naaf erge! 😅",
          "Isheen: ‘Ati nama ariifataa dha?’ Inni: ‘Eeyyee, nyaanni yeroo dhufu!’ 🤣",
          "Hiriyaan koo ‘ani millionaire ta'a’ jedha. Amma gara ATM deemee balance isaa kadhata! 😂",
          "Ani bilbila koo airplane mode keessa kaa'e. Amma jireenyi koo flight jalqabe jedheen yaada! ✈️🤣",
          "Abbaan: ‘Maaliif hin nyaanne?’ Ilmi: ‘Diet keessa jira.’ Abbaan: ‘Nyaanni diet kee hin beeku!’ 😂",
          "Hiriyaan koo ‘ani nama hojii cimaa’ jedha. Hojii isaa keessaa hojii biraa yaaduu dha! 🤣",
          "Ani yeroo hunda yeroo sirrii barbaada. Sa'aatiin koo garuu yeroo biraa agarsiisa! 😅",
          "Isheen: ‘Ati naaf maal kenna?’ Inni: ‘Promise.’ Isheen: ‘Receipt isaa eessa?’ 😂",
          "Hiriyaan koo ‘ani nama beekkamaa’ jedha. Maqaa isaa Google irratti barreesse; spelling sirreesse! 🤣",
          "Ani hojii jalqabuuf playlist bane. Sirba 20 dhaggeeffadhe; hojii hin jalqabne! 😂",
          "Hiriyaan koo ‘ani nama callisaa’ jedha. Group chat keessatti message 50 erga! 🤣",
          "Ani nyaata qopheessuuf onion mure. Onion qofatu boo'e, ani nyaata ajaje! 😂",
          "Isheen: ‘Ati naaf yeroo meeqa bilbilta?’ Inni: ‘Yeroo network naaf eeyyame!’ 😜",
          "Hiriyaan koo ‘ani nama qabeenya qabu’ jedha. Qabeenyi isaa charger lama! 🔌😂",
          "Ani ganama ka'ee hojii jalqabuuf yaade. Ganamni na argee galgala ta'e! 🤣",
          "Barsiisaan: ‘Ati maaliif yeroo hunda kolfita?’ Barataan: ‘Yoo boo'e grade koo hin dabalu!’ 😂",
          "Hiriyaan koo ‘ani nama sportii’ jedha. Kubbaa harkaan qabatee game irratti taphata! ⚽🤣",
          "Ani password koo jijjiire. Amma bilbilli koo nama biraa ta'e fakkaata! 😅",
          "Isheen: ‘Ati naaf nama addaa dha?’ Inni: ‘Eeyyee, contact list koo keessatti emoji sitti kenneera!’ ❤️😂",
          "Hiriyaan koo ‘boru hojii nan hojjedha’ jedha. Boruun isaa yeroo hunda holiday dha! 🤣",
          "Ani yeroo qusachuu barbaadu, bilbila koo irratti reels ilaaluun na jalaa sa'aatii fudhata! 😂",
          "Namni tokko ‘guyyaa kee gaarii godhi’ naan jedhe. Ani guyyaa koo gara weekenditti jijjiire! 😆",
        };
        jokes.addAll(Arrays.asList(data)); refreshVisible();
    }
    void refreshVisible(){visible.clear(); for(int i=0;i<jokes.size();i++) if(!favoritesOnly||prefs.getBoolean("fav_"+i,false)) visible.add(i); if(index>=visible.size()) index=0;}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER);t.setPadding(16,12,16,12);return t;}
    Button button(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(91,67,160)));return b;}
    void base(String title){root=new LinearLayout(this);root.setOrientation(1);root.setPadding(18,18,18,24);root.setBackgroundColor(purple);ScrollView sc=new ScrollView(this);sc.addView(root);setContentView(sc);TextView h=text(title,27,yellow);h.setTypeface(null,1);root.addView(h);}
    void showHome(){
      base("😂 TAAJEE BAACOO 😂"); root.addView(text("Qoosaa gabaabaa dargaggootaaf",17,Color.WHITE));
      ImageView photo=new ImageView(this);try{photo.setImageDrawable(android.graphics.drawable.Drawable.createFromStream(getAssets().open("profile.png"),null));}catch(Exception e){} photo.setScaleType(ImageView.ScaleType.CENTER_CROP);LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(190,190);ip.gravity=Gravity.CENTER;ip.setMargins(0,10,0,12);photo.setLayoutParams(ip);root.addView(photo);
      jokeView=text("",21,Color.WHITE);jokeView.setBackgroundColor(Color.rgb(48,41,78));root.addView(jokeView);
      countView=text("",14,Color.LTGRAY);root.addView(countView);
      Button next=button("Qoosaa biraa 😂");root.addView(next);next.setOnClickListener(v->{if(visible.size()>1){int old=index;while(index==old)index=new Random().nextInt(visible.size());}renderJoke();});
      Button favorite=button("♡ Kuusi / Jaallatamaa ❤️");root.addView(favorite);favorite.setOnClickListener(v->{if(!visible.isEmpty()){int id=visible.get(index);boolean val=!prefs.getBoolean("fav_"+id,false);prefs.edit().putBoolean("fav_"+id,val).apply();favorite.setText(val?"♥ Kuufameera":"♡ Kuusi / Jaallatamaa ❤️");}});
      Button share=button("Hiriyootaaf qoodi 📲");root.addView(share);share.setOnClickListener(v->{if(!visible.isEmpty()){Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,jokes.get(visible.get(index))+"\n— Taajee Baacoo");startActivity(Intent.createChooser(i,"Qoodi"));}});
      Button favs=button("Qoosaa kuufaman ilaali ⭐");root.addView(favs);favs.setOnClickListener(v->{favoritesOnly=!favoritesOnly;index=0;refreshVisible();renderJoke();favs.setText(favoritesOnly?"Qoosaa hunda ilaali":"Qoosaa kuufaman ilaali ⭐");});
      renderJoke();root.addView(text("Qoosaan hundi bilisaan, internet malee ni hojjetu. 😄",13,Color.LTGRAY));
    }
    void renderJoke(){if(visible.isEmpty()){jokeView.setText("Ammaaf qoosaan kuufame hin jiru. Qoosaa jaallatte kuusi! ❤️");countView.setText("0 qoosaa");return;}int id=visible.get(index);jokeView.setText(jokes.get(id));countView.setText("Qoosaa "+(index+1)+" / "+visible.size()+(prefs.getBoolean("fav_"+id,false)?"   ♥":""));}
}
