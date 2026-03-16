package gojghospring.splearn.application.provided;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import gojghospring.splearn.application.MemberService;
import gojghospring.splearn.application.required.EmailSender;
import gojghospring.splearn.application.required.MemberRepository;
import gojghospring.splearn.domain.Email;
import gojghospring.splearn.domain.Member;
import gojghospring.splearn.domain.MemberFixture;
import gojghospring.splearn.domain.MemberStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.util.ReflectionTestUtils;

class MemberRegisterManualTest {

  @Test
  void registerTestStub() {
    MemberService register = new MemberService(
        new MemberRepositoryStub(),
        new EmailSenderStub(),
        MemberFixture.createPasswordEncoder()
    );

    Member member = register.register(MemberFixture.createRegister());

    Assertions.assertThat(member.getId()).isNotNull();
    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);
  }


  @Test
  void registerTestMock() {
    EmailSenderMock emailMock = new EmailSenderMock();

    MemberService register = new MemberService(
        new MemberRepositoryStub(),
        emailMock,
        MemberFixture.createPasswordEncoder()
    );

    Member member = register.register(MemberFixture.createRegister());

    Assertions.assertThat(member.getId()).isNotNull();
    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);

    List<Email> tos = emailMock.tos;
    Assertions.assertThat(tos.size()).isEqualTo(1);
    Assertions.assertThat(tos.getFirst()).isEqualTo(member.getEmail());
  }

  @Test
  void registerTestMockito() {
    EmailSender emailMock = Mockito.mock(EmailSender.class);

    MemberService register = new MemberService(
        new MemberRepositoryStub(),
        emailMock,
        MemberFixture.createPasswordEncoder()
    );

    Member member = register.register(MemberFixture.createRegister());

    Assertions.assertThat(member.getId()).isNotNull();
    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);

    Mockito.verify(emailMock).send(eq(member.getEmail()), any(), any());

  }


  static class MemberRepositoryStub implements MemberRepository {

    @Override
    public Member save(Member member) {
      ReflectionTestUtils.setField(member, "id", 1L);
      return member;
    }

    @Override
    public Optional<Member> findByEmail(Email email) {
      return Optional.empty();
    }
  }

  static class EmailSenderStub implements EmailSender {

    @Override
    public void send(Email email, String subject, String body) {

    }
  }

  static class EmailSenderMock implements EmailSender {
    public List<Email> tos = new ArrayList<Email>();

    @Override
    public void send(Email email, String subject, String body) {
      tos.add(email);
    }
  }
}
