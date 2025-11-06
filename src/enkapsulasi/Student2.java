package enkapsulasi;

public class Student2 {
    private String name;
    private int score;

    public Student2(String name, int score) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        if (score < 0 || score > 100)
            throw new IllegalArgumentException("Score harus antara 0–100.");
        this.name = name;
        this.score = score;
    }
    
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int delta) {
        score = Math.min(100, score + delta);
    }

    public void reduceScore(int delta) {
        score = Math.max(0, score - delta);
    }

    @Override
    public String toString() {
        return name + " memiliki nilai: " + score;
    }
}

