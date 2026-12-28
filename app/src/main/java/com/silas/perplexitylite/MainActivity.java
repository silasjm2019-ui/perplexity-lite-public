package com.silas.perplexitylite;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int BG = Color.parseColor("#0B1F22");
    private static final int CARD = Color.parseColor("#123136");
    private static final int CARD2 = Color.parseColor("#173E44");
    private static final int TEAL = Color.parseColor("#20B8CD");
    private static final int TEXT = Color.parseColor("#EEF7F8");
    private static final int MUTED = Color.parseColor("#A9C6CA");

    private LinearLayout feed;
    private EditText askBox;
    private ScrollView scroll;
    private SharedPreferences prefs;

    private static class Topic {
        String[] keys; String title; String answer; String[] sources; String[] follow;
        Topic(String[] k, String t, String a, String[] s, String[] f) { keys=k; title=t; answer=a; sources=s; follow=f; }
    }

    private final List<Topic> topics = new ArrayList<>();

    private void add(String[] k, String t, String a, String[] s, String[] f) { topics.add(new Topic(k,t,a,s,f)); }

    private void loadTopics() {
        add(new String[]{"redmi","9a","miui"}, "Redmi 9A",
            "The Redmi 9A is a budget Xiaomi phone with a big 5000 mAh battery, a 6.53 inch screen and a MediaTek Helio G25 chip. Many run Android 10 with MIUI 12, and some regions got MIUI 12.5 with Android 11. If Settings says up to date, that is the newest normal update for that phone.",
            new String[]{"Built-in lite notes: Redmi 9A specs","Settings > About phone on the device"},
            new String[]{"Why is my phone slow?","How do I save battery?"});
        add(new String[]{"android 17","desk mode","lenovo","tablet"}, "Android 17 and Desk mode",
            "Desk mode turns a tablet into a little computer screen with windows you can move and resize. On Silas's Lenovo tablet, turning on One Vision Controller in Developer options brought Desk mode, split screen and the side taskbar back.",
            new String[]{"Built-in lite notes: Desk mode fix","Lenovo tablet settings"},
            new String[]{"What is split screen?","What is Developer options?"});
        add(new String[]{"devcheck","flar2"}, "DevCheck",
            "DevCheck, made by flar2, shows what is inside your phone or tablet: the chip, battery, screen, sensors and more. The free version has no ads. Pro adds a battery monitor, widgets and extra tools, paid through Google Play.",
            new String[]{"Built-in lite notes: DevCheck","Google Play listing by flar2"},
            new String[]{"What chip is in my tablet?","What is a benchmark?"});
        add(new String[]{"geekbench","benchmark","score"}, "Benchmarks",
            "A benchmark is a speed test for a phone or tablet. Geekbench 5 works on Android 7 and newer, so it runs fine on Android 10. A higher score means faster, but how smooth the phone feels matters too.",
            new String[]{"Built-in lite notes: Geekbench","Geekbench minimum Android 7"},
            new String[]{"Why is my phone slow?","What is RAM?"});
        add(new String[]{"battery","charge","charging","percent"}, "Saving battery",
            "To save battery: turn the screen brightness down, close apps you are not using, and plug in before it gets very low. A phone that reboots by itself at low percent often just needs a good charge. If a battery looks swollen or the screen lifts, stop charging and show a grown-up.",
            new String[]{"Built-in lite notes: battery tips"},
            new String[]{"Why did my phone reboot?","How do I save battery?"});
        add(new String[]{"reboot","restart","boot","stuck"}, "Phone rebooting",
            "A phone can reboot by itself if the battery is nearly empty, it got too hot, storage is full, or an app crashed the system. Charge it up, let it cool, free some storage, and see if it happens again. Failing to boot twice then working often points at a flat battery.",
            new String[]{"Built-in lite notes: reboot help"},
            new String[]{"How do I save battery?","Why is my phone slow?"});
        add(new String[]{"slow","lag","laggy","freeze"}, "Why phones feel slow",
            "Phones feel slow when RAM is full, storage is nearly full, or the chip is a budget one. Close heavy apps, delete things you do not need, and restart now and then. Big websites in a browser can lag a lot on a 2 GB RAM phone.",
            new String[]{"Built-in lite notes: speed tips"},
            new String[]{"What is RAM?","What is a benchmark?"});
        add(new String[]{"ram","memory","storage","gb"}, "RAM and storage",
            "RAM is the phone's short-term memory for apps that are open right now. Storage is where apps, photos and videos live. More RAM means more apps stay open without reloading; more storage means more room for your stuff.",
            new String[]{"Built-in lite notes: RAM and storage"},
            new String[]{"Why is my phone slow?","What chip is in my tablet?"});
        add(new String[]{"chip","processor","mediatek","cpu","soc"}, "Phone chips",
            "The chip (SoC) is the brain of the phone. The Redmi 9A has a MediaTek Helio G25. Silas's Lenovo tablet has a much newer MediaTek chip, which is why it feels faster and runs Android 17.",
            new String[]{"Built-in lite notes: chips","DevCheck on the device"},
            new String[]{"What is a benchmark?","What is RAM?"});
        add(new String[]{"linux","debian","ubuntu","terminal"}, "Linux",
            "Linux is a free operating system family. Debian and Ubuntu are kinds of Linux. A pretend terminal in an app is safe to play with, but it is not real Linux replacing Android. Real Linux on a tablet needs the exact right image for that exact model, and flashing the wrong thing can break it.",
            new String[]{"Built-in lite notes: Linux"},
            new String[]{"What is Android?","What is an APK?"});
        add(new String[]{"apk","install","app file"}, "APKs",
            "An APK is the file an Android app comes in. Installing one from outside the Play Store needs a grown-up's yes first. A downloaded zip is not installed yet: you open the zip, then tap the APK inside. Debug APKs from GitHub are real apps, just not Play Store apps.",
            new String[]{"Built-in lite notes: APKs"},
            new String[]{"What is GitHub?","What is Android?"});
        add(new String[]{"github","repo","repository","actions"}, "GitHub",
            "GitHub is where code lives. A repository (repo) holds one project. GitHub Actions can build an APK for you in the cloud, and the finished file appears under the run's Artifacts. A private repo is only for you; a public repo can be seen by anyone.",
            new String[]{"Built-in lite notes: GitHub"},
            new String[]{"What is an APK?","What is Linux?"});
        add(new String[]{"android","version"}, "Android versions",
            "Android is Google's phone and tablet system. Newer numbers are newer: Android 10 is old, Android 11 is a bit newer, and Android 17 is very new. Old phones stop getting updates when the maker ends support, even if the phone still works fine.",
            new String[]{"Built-in lite notes: Android"},
            new String[]{"Can my Redmi update?","What is MIUI?"});
        add(new String[]{"miui","hyperos","xiaomi"}, "MIUI",
            "MIUI is Xiaomi's version of Android, with its own home screen, settings and apps like Mi Browser. The Redmi 9A runs MIUI 12 or 12.5. Newer Xiaomi phones use HyperOS instead.",
            new String[]{"Built-in lite notes: MIUI"},
            new String[]{"Can my Redmi update?","What is Android?"});
        add(new String[]{"update","upgrade"}, "Phone updates",
            "Check for updates in Settings, in About phone, then Software updates. If it says up to date, there is no normal update waiting. Forcing an update by flashing files from the internet can break the phone, so leave that to a grown-up.",
            new String[]{"Built-in lite notes: updates","Settings > About phone"},
            new String[]{"What is Android?","Why did my phone reboot?"});
        add(new String[]{"chess","checkmate","rook"}, "Chess",
            "In chess, checkmate means the king is attacked and cannot escape. A rook moves in straight lines, as far as it wants. Sending a rook all the way up the board is a classic mate pattern when the king is trapped on the back rank.",
            new String[]{"Built-in lite notes: chess"},
            new String[]{"Tell me a joke","What is a benchmark?"});
        add(new String[]{"joke","funny","laugh"}, "A joke",
            "Why did the phone go to the doctor? Because it had a virus, and its battery was feeling drained!",
            new String[]{"Built-in lite joke book"},
            new String[]{"Tell me another joke","What is Linux?"});
        add(new String[]{"space","planet","moon","star","sun"}, "Space",
            "The Sun is a star, and Earth goes around it once every year. The Moon goes around Earth about once a month. There are eight planets in our solar system, and Jupiter is the biggest.",
            new String[]{"Built-in lite notes: space"},
            new String[]{"Why is the sky blue?","Tell me a joke"});
        add(new String[]{"sky blue","blue sky","rainbow"}, "Why the sky is blue",
            "Sunlight looks white but is made of many colours. Air scatters the blue part in all directions, so the sky looks blue. At sunset the light travels through more air, the blue is scattered away, and we see oranges and reds.",
            new String[]{"Built-in lite notes: sky"},
            new String[]{"What is space?","Tell me a joke"});
        add(new String[]{"dinosaur","trex","t-rex"}, "Dinosaurs",
            "Dinosaurs lived millions of years ago. T. rex had huge jaws and tiny arms. Birds are the living relatives of dinosaurs, so a pigeon is a tiny modern dinosaur cousin.",
            new String[]{"Built-in lite notes: dinosaurs"},
            new String[]{"What is space?","Tell me a joke"});
        add(new String[]{"minecraft","game","games","play"}, "Games",
            "Games are more fun when they are exciting but fair: big buttons, saved progress, and a boss you can beat. Sparks, glow and chain booms beat gore every time. Always save your best score so a crash does not lose it.",
            new String[]{"Built-in lite notes: games"},
            new String[]{"Tell me a joke","What is chess?"});
        add(new String[]{"youtube","short","subscriber","video"}, "YouTube Shorts",
            "A Short is a short vertical YouTube video. Likes and new subscribers show up in YT Studio. Uploading needs a grown-up's yes, and a good title plus a clear thumbnail helps people tap.",
            new String[]{"Built-in lite notes: YouTube"},
            new String[]{"Tell me a joke","What is GitHub?"});
        add(new String[]{"who are you","perplexity","lite","hello","hi"}, "About Perplexity Lite",
            "I am Perplexity Lite, a lite ask app made by Silas. I work offline with built-in answers, so I am fast and need no account. I am not the real Perplexity and I do not search the real web. Ask me about phones, Android, Linux, chess, space and more.",
            new String[]{"Built-in lite notes: about"},
            new String[]{"What is Android?","Tell me a joke"});
    }

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    private GradientDrawable rounded(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        prefs = getSharedPreferences("lite", MODE_PRIVATE);
        loadTopics();

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(18), dp(16), dp(18), dp(8));
        TextView logo = text("\u2726", 26, TEAL, true);
        header.addView(logo);
        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(dp(10), 0, 0, 0);
        titles.addView(text("perplexity lite", 22, TEXT, true));
        titles.addView(text("lite answers, offline \u00b7 made by Silas", 13, MUTED, false));
        header.addView(titles);
        root.addView(header);

        scroll = new ScrollView(this);
        feed = new LinearLayout(this);
        feed.setOrientation(LinearLayout.VERTICAL);
        feed.setPadding(dp(16), dp(8), dp(16), dp(16));
        scroll.addView(feed);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        showHome();

        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(12), dp(8), dp(12), dp(14));
        askBox = new EditText(this);
        askBox.setHint("Ask anything\u2026");
        askBox.setHintTextColor(MUTED);
        askBox.setTextColor(TEXT);
        askBox.setTextSize(16);
        askBox.setSingleLine(true);
        askBox.setImeOptions(EditorInfo.IME_ACTION_SEND);
        askBox.setBackground(rounded(CARD, 24));
        askBox.setPadding(dp(18), dp(12), dp(18), dp(12));
        askBox.setOnEditorActionListener((v, actionId, event) -> { ask(askBox.getText().toString()); return true; });
        bar.addView(askBox, new LinearLayout.LayoutParams(0, -2, 1f));
        Button send = new Button(this);
        send.setText("\u2192");
        send.setTextSize(20);
        send.setTextColor(Color.parseColor("#062A2E"));
        send.setBackground(rounded(TEAL, 24));
        send.setOnClickListener(v -> ask(askBox.getText().toString()));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(dp(56), dp(50));
        sp.leftMargin = dp(8);
        bar.addView(send, sp);
        root.addView(bar);

        setContentView(root);
    }

    private void showHome() {
        feed.removeAllViews();
        TextView big = text("Where knowledge begins", 30, TEXT, true);
        big.setPadding(0, dp(18), 0, dp(6));
        feed.addView(big);
        feed.addView(text("Ask a question below, or tap one of these. Answers come from the built-in lite brain, so they work with no internet.", 15, MUTED, false));

        String[] suggestions = {
            "Can my Redmi 9A update?",
            "What is DevCheck?",
            "Why did my phone reboot?",
            "What is Linux?",
            "How do I save battery?",
            "Tell me a joke"
        };
        for (String s : suggestions) feed.addView(chip(s));

        String recent = prefs.getString("recent", "");
        if (recent != null && !recent.isEmpty()) {
            TextView h = text("Recent asks", 16, TEAL, true);
            h.setPadding(0, dp(20), 0, dp(4));
            feed.addView(h);
            for (String r : recent.split("\n")) if (!r.trim().isEmpty()) feed.addView(chip(r.trim()));
        }
    }

    private View chip(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(15);
        b.setTextColor(TEXT);
        b.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        b.setBackground(rounded(CARD, 16));
        b.setPadding(dp(16), dp(10), dp(16), dp(10));
        b.setOnClickListener(v -> ask(label));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(10);
        b.setLayoutParams(p);
        return b;
    }

    private void ask(String raw) {
        String q = raw == null ? "" : raw.trim();
        if (q.isEmpty()) return;
        askBox.setText("");
        saveRecent(q);
        showAnswer(q);
    }

    private void saveRecent(String q) {
        String recent = prefs.getString("recent", "");
        List<String> list = new ArrayList<>();
        list.add(q);
        if (recent != null) for (String r : recent.split("\n")) {
            r = r.trim();
            if (!r.isEmpty() && !r.equalsIgnoreCase(q) && list.size() < 5) list.add(r);
        }
        StringBuilder sb = new StringBuilder();
        for (String r : list) sb.append(r).append("\n");
        prefs.edit().putString("recent", sb.toString()).apply();
    }

    private Topic find(String q) {
        String s = q.toLowerCase(Locale.UK);
        Topic best = null; int bestScore = 0;
        for (Topic t : topics) {
            int score = 0;
            for (String k : t.keys) if (s.contains(k)) score += k.length();
            if (score > bestScore) { bestScore = score; best = t; }
        }
        return best;
    }

    private void showAnswer(String q) {
        feed.removeAllViews();

        Button back = new Button(this);
        back.setText("\u2190 New ask");
        back.setTextColor(TEAL);
        back.setBackgroundColor(Color.TRANSPARENT);
        back.setGravity(Gravity.START);
        back.setOnClickListener(v -> showHome());
        feed.addView(back);

        TextView question = text(q, 24, TEXT, true);
        question.setPadding(0, dp(8), 0, dp(12));
        feed.addView(question);

        Topic t = find(q);
        String title, answer;
        String[] sources, follow;
        if (t != null) {
            title = t.title; answer = t.answer; sources = t.sources; follow = t.follow;
        } else {
            title = "Lite answer";
            answer = "Good question. My lite brain does not have a built-in answer for that yet, because I work offline and I am not the real Perplexity. Try asking about phones, Android, MIUI, Linux, APKs, GitHub, chess, space, dinosaurs or battery tips, and I will answer straight away.";
            sources = new String[]{"Built-in lite brain (offline)"};
            follow = new String[]{"What is Android?", "Tell me a joke"};
        }

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(rounded(CARD, 20));
        card.setPadding(dp(18), dp(16), dp(18), dp(16));
        card.addView(text("\u2726 Answer \u00b7 " + title, 14, TEAL, true));
        TextView body = text(answer, 17, TEXT, false);
        body.setPadding(0, dp(10), 0, 0);
        body.setLineSpacing(0, 1.25f);
        card.addView(body);
        feed.addView(card);

        TextView sh = text("Sources", 16, TEXT, true);
        sh.setPadding(0, dp(20), 0, dp(4));
        feed.addView(sh);
        int i = 1;
        for (String s : sources) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setBackground(rounded(CARD2, 14));
            row.setPadding(dp(14), dp(10), dp(14), dp(10));
            row.addView(text("[" + i + "]  ", 14, TEAL, true));
            row.addView(text(s, 14, MUTED, false));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
            p.topMargin = dp(8);
            row.setLayoutParams(p);
            feed.addView(row);
            i++;
        }
        feed.addView(text("Lite sources are built-in notes, not live web pages.", 12, MUTED, false));

        TextView fh = text("Related", 16, TEXT, true);
        fh.setPadding(0, dp(20), 0, dp(4));
        feed.addView(fh);
        for (String f : follow) feed.addView(chip(f));

        scroll.post(() -> scroll.scrollTo(0, 0));
    }
}
