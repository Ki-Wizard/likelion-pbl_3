package class3.policy;

import class3.role.Member;

public class StaffSubmissionPolicy implements SubmissionPolicy {
    @Override
    public boolean canSubmit(Member member) {
        return false;
    }
}
