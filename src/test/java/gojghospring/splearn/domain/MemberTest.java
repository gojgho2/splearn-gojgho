package gojghospring.splearn.domain;

import static gojghospring.splearn.domain.MemberFixture.createPasswordEncoder;
import static gojghospring.splearn.domain.MemberFixture.createRegister;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MemberTest {

  Member member;
  PasswordEncoder passwordEncoder;


  @BeforeEach
  void setUp() {
    passwordEncoder = createPasswordEncoder();

    member = Member.register(createRegister(), passwordEncoder);
  }


  @Test
  @DisplayName(value = "멤버 생성 상태 테스트")
  void registerMember() {
    var member = Member.builder()
        .email(new Email("gojgho@naver.com"))
        .nickname("gojgho")
        .passwordHash("secret")
        .build();

    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);

  }

  @Test
  void memberInitStatusCheck() {
    Member member = Member.builder().nickname("gojgho").build();
    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.PENDING);
  }

  @Test
  void activate(){
    var member = Member.builder()
        .build();

    member.activate();

    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.ACTIVATED);
  }

  @Test
  @DisplayName("ACTIVE 상태에서만 비활성화 가능")
  void activateFail(){
    var member = Member.builder().build();

    member.activate();

    Assertions.assertThatThrownBy(member::activate).isInstanceOf(IllegalStateException.class);
  }

  @Test
  void deactivate(){
    var member = Member.builder().build();
    member.activate();
    System.out.println("member status: " + member.getStatus());

    member.deactivate();

    Assertions.assertThat(member.getStatus()).isEqualTo(MemberStatus.DEACTIVATED);
  }

  @Test
  void deactivateFail(){
    var member = Member.builder().build();

    Assertions.assertThatThrownBy(member::deactivate)
        .isInstanceOf(IllegalStateException.class);
  }


  @Test
  void changeNickname () {

    Assertions.assertThat(member.getNickname()).isEqualTo("gojgho");

    member.changeNickname("gojgho1");

    Assertions.assertThat(member.getNickname()).isEqualTo("gojgho1");
  }


  @Test
  void changePassword() {
    member.changePassword("123", passwordEncoder);

    Assertions.assertThat(passwordEncoder.matches("123", member.getPasswordHash())).isTrue();
  }

  @Test
  void shouldBeActive() {
    Assertions.assertThat(member.isActive()).isFalse();

    member.activate();

    Assertions.assertThat(member.isActive()).isTrue();

    member.deactivate();

    Assertions.assertThat(member.isActive()).isFalse();

  }




}
