package class3.policy;

import class3.role.Member;

public class MinimumGenerationPolicy implements SubmissionPolicy {
    private final SubmissionPolicy basePolicy;
    private final int minimumGeneration;

    public MinimumGenerationPolicy(SubmissionPolicy basePolicy, int minimumGeneration) {
        this.basePolicy = basePolicy;
        this.minimumGeneration = minimumGeneration;
    }

    @Override
    public boolean canSubmit(Member member) {
        return basePolicy.canSubmit(member) && member.getGeneration() >= minimumGeneration;
    }
}
