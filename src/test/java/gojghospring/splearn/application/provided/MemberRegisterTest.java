package gojghospring.splearn.application.provided;

import gojghospring.splearn.SplearnTestConfiguration;
import gojghospring.splearn.domain.DuplicateEmailException;
import gojghospring.splearn.domain.Member;
import gojghospring.splearn.domain.MemberFixture;
import gojghospring.splearn.domain.MemberStatus;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestConstructor;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Import(SplearnTestConfiguration.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public record MemberRegisterTest(MemberRegister memberRegister) {



  @Test
  void register() {
    Member member = memberRegister.register(MemberFixture.createRegister());

    Assertions.assertThat(member.getId()).isNotNull();
    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);
  }


  @Test
  void duplicateEmailFail() {
    Member member = memberRegister.register(MemberFixture.createRegister());

    Assertions.assertThatThrownBy(() -> memberRegister.register(MemberFixture.createRegister()))
        .isInstanceOf(DuplicateEmailException.class);
  }

}
