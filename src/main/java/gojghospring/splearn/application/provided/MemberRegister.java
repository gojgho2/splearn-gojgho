package gojghospring.splearn.application.provided;

import gojghospring.splearn.domain.Member;
import gojghospring.splearn.domain.MemberRegisterRequest;

/**
 * 회원의 등록과 관련된 기능을 제공 한다.
 */
public interface MemberRegister {
  Member register(MemberRegisterRequest request);

}
