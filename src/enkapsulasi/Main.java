package enkapsulasi;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Student Versi 1 (pakai setter) ===");
        Student s1 = new Student("Andi", 85);
        System.out.println(s1);
        s1.setScore(95);
        System.out.println("Setelah diubah: " + s1.getScore());

        System.out.println("\n=== Student Versi 2 (tanpa setter) ===");
        Student2 s2 = new Student2("Budi", 90);
        System.out.println(s2);
        s2.addScore(15);
        s2.reduceScore(50);
        System.out.println("Nilai akhir: " + s2.getScore());

        System.out.println("\n=== Team ===");
        Team team = new Team();
        team.addMember(new Student2("Citra", 80));
        team.addMember(new Student2("Dina", 95));
        System.out.println(team);

        System.out.println("=== Immutable Student ===");
        ImmutableStudent i1 = new ImmutableStudent("Eka", 70);
        System.out.println("Awal: " + i1);
        ImmutableStudent i2 = i1.withAddedScore(25);
        System.out.println("Setelah ditambah: " + i2);
    }
}
