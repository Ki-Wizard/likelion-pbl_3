package class3.role;

import class3.policy.AlumniSubmissionPolicy;
import class3.policy.MinimumGenerationPolicy;
import class3.policy.SubmissionPolicy;

public class Alumni extends Member {
    private static final int MINIMUM_SUBMIT_GENERATION = 12;

    private final String activity;
    private final SubmissionPolicy submissionPolicy;

    public Alumni(String name, String major, int generation, String part, String activity) {
        super(name, major, generation, part);
        this.activity = activity;
        this.submissionPolicy = new MinimumGenerationPolicy(
                new AlumniSubmissionPolicy(),
                MINIMUM_SUBMIT_GENERATION
        );
    }

    @Override
    protected SubmissionPolicy getSubmissionPolicy() {
        return submissionPolicy;
    }

    @Override
    protected String getRoleName() {
        return "알럼나이";
    }

    @Override
    protected String getDetail() {
        return "활동 상태: " + activity;
    }
}
