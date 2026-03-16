package gojghospring.splearn.domain;

import static org.springframework.util.Assert.state;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.NaturalIdCache;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
@NaturalIdCache
public class Member {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Embedded
  @NaturalId
  private Email email;

  private String nickname;

  private String passwordHash;

  @Enumerated(EnumType.STRING)
  @Builder.Default
  private MemberStatus status = MemberStatus.PENDING;


  public void activate() {
    if(status != MemberStatus.PENDING) throw new IllegalStateException("PENDING 상태가 아닙니다.");
    this.status = MemberStatus.ACTIVATED;
  }

  public void deactivate() {
    state(status == MemberStatus.ACTIVATED, "ACTIVE 상태가 아닙니다.");
    this.status = MemberStatus.DEACTIVATED;
  }

  public static Member register(MemberRegisterRequest request, PasswordEncoder passwordEncoder) {
    return Member.builder()
        .email(new Email(request.email()))
        .nickname(request.nickname())
        .passwordHash(passwordEncoder.encode(request.password()))
        .build();

  }

  public void changeNickname(String nickname) {
    this.nickname = Objects.requireNonNull(nickname);
  }

  public void changePassword(String password, PasswordEncoder passwordEncoder) {
    this.passwordHash = passwordEncoder.encode(Objects.requireNonNull(password));
  }

  public boolean isActive() {
    return this.getStatus() == MemberStatus.ACTIVATED;
  }

}
