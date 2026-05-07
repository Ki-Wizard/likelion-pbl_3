package class3.policy;

import class3.role.Member;

public interface SubmissionPolicy {
    boolean canSubmit(Member member);
}
