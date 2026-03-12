package gojghospring.splearn.domain;

import static org.springframework.util.Assert.state;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Getter
public class Member {

  @Column(nullable = false)
  private String email;

  private String nickname;

  private String passwordHash;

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
}
