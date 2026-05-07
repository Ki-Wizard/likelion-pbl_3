package class3.role;

import class3.policy.LionSubmissionPolicy;
import class3.policy.SubmissionPolicy;

public class Lion extends Member {
    private final String studentNumber;
    private final SubmissionPolicy submissionPolicy;

    public Lion(String name, String major, int generation, String part, String studentNumber) {
        super(name, major, generation, part);
        this.studentNumber = studentNumber;
        this.submissionPolicy = new LionSubmissionPolicy();
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return submissionPolicy;
    }

    @Override
    protected String getRoleName() {
        return "아기사자";
    }

    @Override
    protected String getDetail() {
        return "학번: " + studentNumber;
    }
}
