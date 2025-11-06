package enkapsulasi;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Student2> members = new ArrayList<>();

    public void addMember(Student2 s) {
        members.add(s);
    }

    public List<Student2> getMembers() {
        return new ArrayList<>(members);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Anggota tim:\n");
        for (Student2 s : members) {
            sb.append(" - ").append(s).append("\n");
        }
        return sb.toString();
    }
}
