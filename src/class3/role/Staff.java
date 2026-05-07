package class3.role;

import class3.policy.StaffSubmissionPolicy;
import class3.policy.SubmissionPolicy;

public class Staff extends Member {
    private final String position;
    private final SubmissionPolicy submissionPolicy;

    public Staff(String name, String major, int generation, String part, String position) {
        super(name, major, generation, part);
        this.position = position;
        this.submissionPolicy = new StaffSubmissionPolicy();
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return submissionPolicy;
    }

    @Override
    protected String getRoleName() {
        return "운영진";
    }

    @Override
    protected String getDetail() {
        return "직책: " + position;
    }
}
