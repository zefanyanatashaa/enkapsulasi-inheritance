package enkapsulasi;

public final class ImmutableStudent {
    private final String name;
    private final int score;

    public ImmutableStudent(String name, int score) {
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

    public ImmutableStudent withAddedScore(int delta) {
        int newScore = Math.min(100, this.score + delta);
        return new ImmutableStudent(this.name, newScore);
    }

    @Override
    public String toString() {
        return name + " memiliki nilai: " + score;
    }
}
