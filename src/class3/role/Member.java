package class3.role;

import class3.policy.SubmissionPolicy;

public abstract class Member {
    private final String name;
    private final String major;
    private final int generation;
    private final String part;

    protected Member(String name, String major, int generation, String part) {
        this.name = name;
        this.major = major;
        this.generation = generation;
        this.part = part;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    public int getGeneration() {
        return generation;
    }

    public String getPart() {
        return part;
    }

    public boolean canSubmitAssignment() {
        return getSubmissionPolicy().canSubmit(this);
    }

    public String getInformation() {
        return String.format(
                "[%s] 이름: %s, 전공: %s, 기수: %d, 파트: %s, %s",
                getRoleName(),
                name,
                major,
                generation,
                part,
                getDetail()
        );
    }

    protected abstract SubmissionPolicy getSubmissionPolicy();

    protected abstract String getRoleName();

    protected abstract String getDetail();
}
