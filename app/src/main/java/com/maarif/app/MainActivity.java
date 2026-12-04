package com.maarif.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends Activity {

    private static final int PRIMARY = Color.parseColor("#1E5AA8");
    private static final int BG = Color.parseColor("#F3F6FA");

    private static final String[] CATEGORIES = {
            "🔬 العلوم", "🌍 الجغرافيا", "📜 التاريخ", "🚀 الفضاء", "🫀 جسم الإنسان", "🐾 الحيوانات"
    };

    private static final String[][] FACTS = {
            { // العلوم
                    "الماء يغلي عند 100 درجة مئوية عند مستوى سطح البحر.",
                    "سرعة الضوء في الفراغ نحو 300 ألف كيلومتر في الثانية.",
                    "الذهب من أكثر المعادن قابلية للطرق والسحب.",
                    "الألماس والجرافيت يتكونان كلاهما من الكربون.",
                    "الصوت لا ينتقل في الفراغ لأنه يحتاج إلى وسط مادي."
            },
            { // الجغرافيا
                    "نهر النيل من أطول أنهار العالم، ويبلغ طوله نحو 6650 كم.",
                    "المحيط الهادئ هو أكبر محيطات الأرض.",
                    "الصحراء الكبرى أكبر صحراء حارة في العالم.",
                    "جبل إيفرست أعلى قمة على سطح الأرض بارتفاع نحو 8849 م.",
                    "روسيا أكبر دولة في العالم من حيث المساحة."
            },
            { // التاريخ
                    "الأهرامات الكبرى في الجيزة بُنيت قبل أكثر من 4500 عام.",
                    "مدينة شبام في حضرموت تُلقب بـ«مانهاتن الصحراء» لمبانيها الطينية الشاهقة.",
                    "اختُرعت الطباعة بالحروف المتحركة في أوروبا على يد غوتنبرغ نحو 1440م.",
                    "سد مأرب في اليمن من أقدم السدود المعروفة في التاريخ.",
                    "بيت الحكمة في بغداد كان مركزًا كبيرًا للترجمة والعلوم في العصر العباسي."
            },
            { // الفضاء
                    "الشمس نجم، وضوؤها يصل إلى الأرض في نحو 8 دقائق.",
                    "المشتري هو أكبر كواكب المجموعة الشمسية.",
                    "اليوم على كوكب الزهرة أطول من سنته.",
                    "القمر يبعد عن الأرض نحو 384 ألف كيلومتر.",
                    "هبط الإنسان على القمر أول مرة عام 1969."
            },
            { // جسم الإنسان
                    "يحتوي جسم الإنسان البالغ على 206 عظمة.",
                    "القلب ينبض نحو 100 ألف مرة يوميًا.",
                    "الجلد هو أكبر عضو في جسم الإنسان.",
                    "الدماغ يستهلك نحو 20% من طاقة الجسم.",
                    "عظمة الفخذ هي أطول عظمة في الجسم."
            },
            { // الحيوانات
                    "الحوت الأزرق أكبر حيوان عاش على الأرض.",
                    "الفهد أسرع حيوان بري، وقد تتجاوز سرعته 100 كم/س.",
                    "للأخطبوط ثلاثة قلوب.",
                    "الجمل يستطيع البقاء أيامًا طويلة دون ماء.",
                    "النحل يتواصل فيما بينه عبر «رقصات» خاصة."
            }
    };

    private LinearLayout content;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(PRIMARY);
        showHome();
    }

    private LinearLayout baseScreen(String title, boolean withBack) {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setBackgroundColor(PRIMARY);
        bar.setPadding(dp(16), dp(18), dp(16), dp(18));

        if (withBack) {
            TextView back = new TextView(this);
            back.setText("→");
            back.setTextColor(Color.WHITE);
            back.setTextSize(24);
            back.setPadding(0, 0, 0, 0);
            back.setOnClickListener(v -> showHome());
            bar.addView(back);
        }
        TextView t = new TextView(this);
        t.setText(title);
        t.setTextColor(Color.WHITE);
        t.setTextSize(22);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setPadding(dp(withBack ? 14 : 0), 0, 0, 0);
        bar.addView(t);
        root.addView(bar);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(16), dp(16), dp(16), dp(16));
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        setContentView(root);
        return root;
    }

    private void showHome() {
        inCategory = false;
        baseScreen("معارف — معلومات عامة", false);

        TextView intro = new TextView(this);
        intro.setText("اختر قسمًا لتصفح المعلومات، أو اضغط على «معلومة عشوائية».");
        intro.setTextSize(16);
        intro.setTextColor(Color.DKGRAY);
        intro.setPadding(0, 0, 0, dp(12));
        content.addView(intro);

        for (int i = 0; i < CATEGORIES.length; i++) {
            final int idx = i;
            View card = card(CATEGORIES[i], FACTS[i].length + " معلومات", true);
            card.setOnClickListener(v -> showCategory(idx));
            content.addView(card);
        }

        Button randomBtn = new Button(this);
        randomBtn.setText("🎲 معلومة عشوائية");
        randomBtn.setTextSize(18);
        randomBtn.setTextColor(Color.WHITE);
        randomBtn.setBackground(rounded(Color.parseColor("#F08A24")));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(56));
        lp.topMargin = dp(12);
        content.addView(randomBtn, lp);

        TextView randomFact = new TextView(this);
        randomFact.setTextSize(18);
        randomFact.setTextColor(Color.BLACK);
        randomFact.setPadding(dp(4), dp(16), dp(4), 0);
        content.addView(randomFact);

        randomBtn.setOnClickListener(v -> {
            int c = random.nextInt(FACTS.length);
            int f = random.nextInt(FACTS[c].length);
            randomFact.setText(CATEGORIES[c] + "\n\n" + FACTS[c][f]);
        });
    }

    private void showCategory(int idx) {
        inCategory = true;
        baseScreen(CATEGORIES[idx], true);
        List<String> list = new ArrayList<>();
        for (String s : FACTS[idx]) list.add(s);
        for (int i = 0; i < list.size(); i++) {
            content.addView(card((i + 1) + ". " + list.get(i), null, false));
        }
    }

    private View card(String title, String subtitle, boolean big) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(16), dp(16), dp(16));
        box.setBackground(rounded(Color.WHITE));
        box.setElevation(dp(2));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = dp(10);
        box.setLayoutParams(lp);

        TextView t = new TextView(this);
        t.setText(title);
        t.setTextSize(big ? 20 : 17);
        t.setTextColor(Color.BLACK);
        if (big) t.setTypeface(Typeface.DEFAULT_BOLD);
        box.addView(t);

        if (subtitle != null) {
            TextView s = new TextView(this);
            s.setText(subtitle);
            s.setTextSize(14);
            s.setTextColor(Color.GRAY);
            box.addView(s);
        }
        return box;
    }

    private GradientDrawable rounded(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(14));
        return d;
    }

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private boolean inCategory = false;

    @Override
    public void onBackPressed() {
        if (inCategory) {
            showHome();
        } else {
            super.onBackPressed();
        }
    }
}
