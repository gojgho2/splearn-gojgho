package gojghospring.splearn.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class EmailTest {


  @Test
  void equality() {
    var email1 = new Email("gojgho@naver.com");

    var email2 = new Email("gojgho@naver.com");


    Assertions.assertThat(email1).isEqualTo(email2);
  }
}
