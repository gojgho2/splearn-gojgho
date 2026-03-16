package gojghospring.splearn.application.required;

import gojghospring.splearn.domain.Member;
import gojghospring.splearn.domain.MemberFixture;
import gojghospring.splearn.domain.MemberRegisterRequest;
import jakarta.persistence.EntityManager;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
class MemberRepositoryTest {

  @Autowired
  MemberRepository memberRepository;

  @Autowired
  EntityManager em;


  @Test
  void createMember() {
    Member member = Member.register(MemberFixture.createRegister(),
        MemberFixture.createPasswordEncoder());

    Assertions.assertThat(member.getId()).isNull();

    memberRepository.save(member);

    Assertions.assertThat(member.getId()).isNotNull();

    em.flush();
  }

  @Test
  void duplicateEmailFail() {
    Member member1 = Member.register(MemberFixture.createRegister(),
        MemberFixture.createPasswordEncoder());

    memberRepository.save(member1);

    Member member2 = Member.register(MemberFixture.createRegister(),
        MemberFixture.createPasswordEncoder());

    Assertions.assertThatThrownBy(() -> memberRepository.save(member2))
        .isInstanceOf(DataIntegrityViolationException.class);


  }

}
