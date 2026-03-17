import java.io.*;
import java.util.*;

interface GameMode { void startMode(); }

class Question implements Serializable {
    String q, a, b, c, d, correct, cat, mood;
    int diff;
    Question(String q, String a, String b, String c, String d, String correct, String cat, String mood, int diff) {
        this.q = q; this.a = a; this.b = b; this.c = c; this.d = d;
        this.correct = correct; this.cat = cat; this.mood = mood; this.diff = diff;
    }
}

class User implements Serializable {
    String name; int xp = 0, level = 1; List<Question> wrong = new ArrayList<>();
    User(String name) { this.name = name; }
    void addXP(int p) { xp += p; if (xp >= level * 100) System.out.println("🎉 Level Up! Level " + ++level); }
    void badge() {
        if (xp >= 300) System.out.println("🏅 Quiz Master");
        else if (xp >= 150) System.out.println("🥈 Quick Learner");
        else if (xp >= 50) System.out.println("🥉 Beginner Star");
    }
}

class QuizSystem implements GameMode {
    Scanner sc = new Scanner(System.in); Random r = new Random();
    User u; List<Question> ql = new ArrayList<>();
    QuizSystem(User u) { this.u = u; load(); }

    void load() {
        ql.add(new Question("Capital of Japan?", "Beijing", "Tokyo", "Seoul", "Bangkok", "B", "general", "relaxed", 1));
        ql.add(new Question("Keyword for inheritance?", "extends", "inherits", "super", "include", "A", "coding", "neutral", 1));
        ql.add(new Question("Output of System.out.println(2+3+\"2\");", "52", "232", "Error", "25", "A", "coding", "focused", 2));
        ql.add(new Question("Stress hormone?", "Adrenaline", "Serotonin", "Dopamine", "Insulin", "A", "general", "stressed", 1));
    }

    public void startMode() { run(ql, true); }

    int run(List<Question> list, boolean track) {
        int score = 0;
        for (Question q : list) {
            System.out.println("\n" + q.q + "\nA. " + q.a + "  B. " + q.b + "  C. " + q.c + "  D. " + q.d);
            System.out.print("Your Answer: ");
            String ans = sc.next().toUpperCase();
            if (ans.equals(q.correct)) {
                System.out.println("✅ Correct!");
                score += 10 * q.diff; u.addXP(10 * q.diff);
            } else {
                System.out.println("❌ Correct: " + q.correct);
                if (track) u.wrong.add(q);
            }
        }
        System.out.println("Score: " + score); u.badge();
        return score;
    }

    void emotionQuiz() {
        System.out.print("Mood (relaxed/stressed/focused): ");
        String mood = sc.next().toLowerCase();
        List<Question> list = new ArrayList<>();
        for (Question q : ql) if (q.mood.equals(mood)) list.add(q);
        if (list.isEmpty()) list.addAll(ql);
        run(list, true);
    }

    void memoryBooster() {
        if (u.wrong.isEmpty()) System.out.println("🎯 No mistakes!");
        else { System.out.println("🔁 Revising mistakes..."); run(u.wrong, false); }
    }

    void codeChallenge() {
        List<Question> list = new ArrayList<>();
        for (Question q : ql) if (q.cat.equals("coding")) list.add(q);
        run(list, true);
    }

    void multiplayer() {
        System.out.println("\n⚔ Battle Mode!");
        List<Question> set = ql.subList(0, Math.min(3, ql.size()));
        int userScore = run(set, false), aiScore = r.nextInt(40) + 20;
        System.out.println("\nYou: " + userScore + " | AI: " + aiScore);
        if (userScore > aiScore) { System.out.println("🏆 You win!"); u.addXP(50); }
        else System.out.println("😅 You lost!");
    }

    void save() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("progress.dat"))) {
            o.writeObject(u); System.out.println("💾 Saved.");
        } catch (Exception e) { System.out.println("⚠ Save failed."); }
    }
}

public class NeuroQuestPro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        User u = new User(sc.nextLine());
        QuizSystem s = new QuizSystem(u);
        System.out.println("=== Welcome to NeuroQuest Pro ===");
        int ch = 0;
        do {
            System.out.println("\n1.Emotion Quiz\n2.Memory Booster\n3.Code Challenge\n4.Multiplayer\n5.Save\n6.Exit");
            System.out.print("Choice: ");
            try {
                ch = sc.nextInt();
                switch (ch) {
                    case 1 -> s.emotionQuiz();
                    case 2 -> s.memoryBooster();
                    case 3 -> s.codeChallenge();
                    case 4 -> s.multiplayer();
                    case 5 -> s.save();
                    case 6 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid!");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠ Invalid input!");
                sc.nextLine();
            }
        } while (ch != 6);
    }
}
