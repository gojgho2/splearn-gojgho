package gojghospring.splearn.adapter.integration;

import gojghospring.splearn.application.required.EmailSender;
import gojghospring.splearn.domain.Email;

public class DummyEmailSender implements EmailSender {

  @Override
  public void send(Email email, String subject, String body) {
    System.out.println("DummyEmailSender.send email: " + email);
  }
}
