package gojghospring.splearn.application;

import gojghospring.splearn.application.provided.MemberRegister;
import gojghospring.splearn.application.required.EmailSender;
import gojghospring.splearn.application.required.MemberRepository;
import gojghospring.splearn.domain.DuplicateEmailException;
import gojghospring.splearn.domain.Email;
import gojghospring.splearn.domain.Member;
import gojghospring.splearn.domain.MemberRegisterRequest;
import gojghospring.splearn.domain.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService implements MemberRegister {

  private final MemberRepository memberRepository;
  private final EmailSender emailSender;
  private final PasswordEncoder passwordEncoder;


  @Override
  public Member register(MemberRegisterRequest request) {
    checkDuplicatedEmail(request);
    Member member = Member.register(request, passwordEncoder);
    memberRepository.save(member);
    sendWelcomEmail(member);
    return member;
  }


  private void sendWelcomEmail(Member member) {
    emailSender.send(member.getEmail(), "등록 완료해주세요.", "아래 링크를 클릭 해서 등록을 완료해주세요.");
  }

  private void checkDuplicatedEmail(MemberRegisterRequest request) {
    if (memberRepository.findByEmail(new Email(request.email())).isPresent()){
      throw new DuplicateEmailException("이미 존재하는 이메일 입니다.");
    }
  }
}
