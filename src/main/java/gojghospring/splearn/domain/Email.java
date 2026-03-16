package gojghospring.splearn.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public record Email(String address) {

  public Email {
    if(address.isEmpty()) {
      throw new IllegalArgumentException("Email address cannot be empty");
    }
  }
}
